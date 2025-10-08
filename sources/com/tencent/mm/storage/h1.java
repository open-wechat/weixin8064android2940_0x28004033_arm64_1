package com.tencent.mm.storage;

import android.database.Cursor;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
public class h1 extends ht4.l0 {

    /* renamed from: i */
    public static final String[] f183419i = {ht4.l0.getCreateSQLs(y0.J1, "BizTimeLineInfo")};

    /* renamed from: m */
    public static final String[] f183420m = {"CREATE  INDEX IF NOT EXISTS msg_id_index ON BizTimeLineInfo ( msgId ) ", "CREATE  INDEX IF NOT EXISTS  has_show_talker_index ON BizTimeLineInfo ( hasShow,talker ) ", "CREATE  INDEX IF NOT EXISTS  order_flag_place_top_index ON BizTimeLineInfo ( orderFlag,placeTop ) ", "CREATE  INDEX IF NOT EXISTS  talker_id_order_flag_index ON BizTimeLineInfo ( talkerId,orderFlag ) "};

    /* renamed from: n */
    public static final rj.j f183421n = new mn0.i(30);

    /* renamed from: d */
    public final xu4.a0 f183422d;

    /* renamed from: e */
    public final ht4.t0 f183423e;

    /* renamed from: f */
    public int f183424f;

    /* renamed from: g */
    public final AtomicLong f183425g;

    /* renamed from: h */
    public long f183426h;

    public h1(xu4.a0 a0Var) {
        super(a0Var, y0.J1, "BizTimeLineInfo", f183420m);
        this.f183423e = new z0(this);
        this.f183424f = 100;
        this.f183425g = new AtomicLong(10L);
        this.f183426h = 10L;
        this.f183422d = a0Var;
        J1();
    }

    public void G0(long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorage", "deleteById: %d", Long.valueOf(j16));
        y0 y0Var = new y0();
        y0Var.field_msgId = j16;
        super.delete((ht4.f0) y0Var, false, "msgId");
        d1 d1Var = new d1();
        d1Var.f183308a = e1.DELETE;
        x0(d1Var);
        synchronized (this) {
            y0 y0VarG1 = g1();
            if (y0VarG1 != null) {
                this.f183426h = Math.min((y0VarG1.field_orderFlag & (-4294967296L)) >> 32, this.f183426h);
            }
        }
    }

    public int G1(long j16) {
        rj.j jVar = f183421n;
        Boolean bool = (Boolean) ((on0.f) jVar).get(Long.valueOf(j16));
        if (bool != null && bool.booleanValue()) {
            return 0;
        }
        System.currentTimeMillis();
        xu4.a0 a0Var = this.f183422d;
        Cursor cursorA = a0Var.a("SELECT count(*) FROM BizTimeLineInfo where orderFlag >= " + j16 + " and status > 4", null, 0);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        Cursor cursorA2 = a0Var.a("SELECT count(*) FROM BizTimeLineInfo where orderFlag >= " + j16 + " and status < 4", null, 0);
        if (cursorA2.moveToFirst()) {
            i16 += cursorA2.getInt(0);
        }
        cursorA2.close();
        if (i16 == 0) {
            ((on0.f) jVar).j(Long.valueOf(j16), Boolean.TRUE);
        }
        System.currentTimeMillis();
        return i16;
    }

    public synchronized void J1() {
        long j16;
        synchronized (this) {
            Cursor cursorA = this.f183422d.a("select max(orderFlag) from BizTimeLineInfo", null, 2);
            if (cursorA.moveToFirst()) {
                j16 = cursorA.getLong(0);
                cursorA.close();
            } else {
                j16 = 0;
            }
        }
        long j17 = j16 >> 32;
        this.f183426h = j17;
        if (j17 < 10) {
            this.f183426h = 10L;
        }
        y0 y0VarG1 = g1();
        if (y0VarG1 == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizTimeLineInfoStorage", "initGroupId is null, id %d", Long.valueOf(this.f183426h));
            return;
        }
        if (y0VarG1.field_status == 4) {
            this.f183425g.set(this.f183426h + 1);
        } else {
            this.f183425g.set(this.f183426h);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorage", "initGroupId id %d/%d, status %d", Long.valueOf(this.f183425g.longValue()), Long.valueOf(this.f183426h), Integer.valueOf(y0VarG1.field_status));
    }

    public boolean K1(y0 y0Var, boolean z16) {
        boolean zUpdateNotify = super.updateNotify(y0Var, false, "msgId");
        if (z16) {
            d1 d1Var = new d1();
            String str = y0Var.field_talker;
            d1Var.f183309b = y0Var;
            d1Var.f183308a = e1.UPDATE;
            x0(d1Var);
        }
        return zUpdateNotify;
    }

    public void M1(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        boolean zZ2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).z2();
        String str2 = "update BizTimeLineInfo set placeTop = " + (zZ2 ? 1 : 0) + " where status > 4 and talker = '" + str + "'";
        xu4.a0 a0Var = this.f183422d;
        a0Var.i("BizTimeLineInfo", str2);
        a0Var.i("BizTimeLineInfo", "update BizTimeLineInfo set placeTop = " + (zZ2 ? 1 : 0) + " where status < 4 and talker = '" + str + "'");
        y0 y0VarG1 = g1();
        if (y0VarG1 != null && str.equals(y0VarG1.field_talker)) {
            y0VarG1.field_placeTop = zZ2 ? 1 : 0;
            super.updateNotify(y0VarG1, false, "msgSvrId");
        }
        d1 d1Var = new d1();
        d1Var.f183308a = e1.UPDATE;
        x0(d1Var);
    }

    public boolean O0(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineInfoStorage", "deleteByTalker: %s", str);
        y0 y0Var = new y0();
        y0Var.field_talker = str;
        boolean zDelete = super.delete((ht4.f0) y0Var, false, "talker");
        d1 d1Var = new d1();
        d1Var.f183309b = y0Var;
        d1Var.f183308a = e1.DELETE;
        x0(d1Var);
        synchronized (this) {
            y0 y0VarG1 = g1();
            if (y0VarG1 != null) {
                this.f183426h = Math.min((y0VarG1.field_orderFlag & (-4294967296L)) >> 32, this.f183426h);
            }
        }
        return zDelete;
    }

    public final List R0(Cursor cursor) {
        LinkedList linkedList = new LinkedList();
        while (cursor.moveToNext()) {
            y0 y0Var = new y0();
            y0Var.convertFrom(cursor);
            linkedList.add(y0Var);
        }
        cursor.close();
        return linkedList;
    }

    public y0 S0(long j16) {
        y0 y0Var = new y0();
        Cursor cursorK = this.f183422d.k("BizTimeLineInfo", null, "msgId=?", new String[]{"" + j16}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            return null;
        }
        y0Var.convertFrom(cursorK);
        cursorK.close();
        return y0Var;
    }

    public List d1(int i16, int i17) {
        return R0(this.f183422d.l("BizTimeLineInfo", null, "type=? ", new String[]{"" + i17}, null, null, "orderFlag DESC limit " + i16));
    }

    public List e1(long j16, int i16) {
        return R0(this.f183422d.l("BizTimeLineInfo", null, "type=? and orderFlag>=?", new String[]{"" + i16, "" + j16}, null, null, "orderFlag DESC"));
    }

    public y0 g1() {
        y0 y0Var = null;
        Cursor cursorA = this.f183422d.a("SELECT * FROM BizTimeLineInfo order by orderFlag DESC limit 1", null, 2);
        if (cursorA.moveToFirst()) {
            y0Var = new y0();
            y0Var.convertFrom(cursorA);
        }
        cursorA.close();
        return y0Var;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        y0 y0Var = (y0) f0Var;
        boolean zInsertNotify = super.insertNotify(y0Var, false);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        long j16 = (y0Var.field_orderFlag & (-4294967296L)) >> 32;
        synchronized (this) {
            this.f183426h = Math.max(j16, this.f183426h);
        }
        d1 d1Var = new d1();
        d1Var.f183309b = y0Var;
        d1Var.f183308a = e1.INSERT;
        x0(d1Var);
        return zInsertNotify;
    }

    public List m1(int i16, int i17) {
        return R0(this.f183422d.l("BizTimeLineInfo", null, "type=?", new String[]{"" + i16}, null, null, "orderFlag DESC limit " + i17));
    }

    public List r1(int i16, long j16, int i17) {
        return R0(this.f183422d.l("BizTimeLineInfo", null, "type=? and orderFlag<? ", new String[]{"" + i17, "" + j16}, null, null, "orderFlag DESC limit " + i16));
    }

    public int v1(long j16) {
        System.currentTimeMillis();
        Cursor cursorA = this.f183422d.a("SELECT count(*) FROM BizTimeLineInfo where orderFlag >= " + (j16 & (-4294967296L)) + " and hasShow < 1 ", null, 0);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        System.currentTimeMillis();
        cursorA.close();
        return i16;
    }

    public void x0(d1 d1Var) {
        ht4.t0 t0Var = this.f183423e;
        if (t0Var.d(d1Var)) {
            t0Var.c();
        }
    }
}
