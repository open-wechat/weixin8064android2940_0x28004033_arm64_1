package com.tencent.mm.storage;

import android.database.Cursor;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
public class n1 extends ht4.l0 {

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f183625i = {ht4.l0.getCreateSQLs(y0.J1, "BizTimeLineSingleMsgInfo")};

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f183626m = {"CREATE  INDEX IF NOT EXISTS msg_svr_id_index ON BizTimeLineSingleMsgInfo ( msgSvrId ) ", "CREATE  INDEX IF NOT EXISTS talker_index ON BizTimeLineSingleMsgInfo ( talker ) ", "CREATE  INDEX IF NOT EXISTS  create_time_index ON BizTimeLineSingleMsgInfo ( createTime ) ", "CREATE  INDEX IF NOT EXISTS  status_talker_index ON BizTimeLineSingleMsgInfo ( status,talker ) ", "CREATE  INDEX IF NOT EXISTS  status_talker_id_index ON BizTimeLineSingleMsgInfo ( status,talkerId ) ", "CREATE  INDEX IF NOT EXISTS  status_create_time_index ON BizTimeLineSingleMsgInfo ( status,createTime ) ", "CREATE  INDEX IF NOT EXISTS  type_order_flag_index ON BizTimeLineSingleMsgInfo ( type,orderFlag ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f183627d;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.t0 f183628e;

    /* renamed from: f, reason: collision with root package name */
    public int f183629f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f183630g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicLong f183631h;

    public n1(xu4.a0 a0Var) {
        super(a0Var, y0.J1, "BizTimeLineSingleMsgInfo", f183626m);
        this.f183628e = new o1(this);
        this.f183629f = 100;
        this.f183630g = false;
        this.f183631h = new AtomicLong(-50000000L);
        this.f183627d = a0Var;
    }

    public boolean G0(long j16, boolean z16, boolean z17) {
        y0 y0Var = new y0();
        y0Var.field_msgId = j16;
        boolean zDelete = super.delete(y0Var, z16, "msgId");
        if (z17) {
            d1 d1Var = new d1();
            d1Var.f183308a = e1.DELETE;
            x0(d1Var);
        }
        return zDelete;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G1, reason: merged with bridge method [inline-methods] */
    public boolean insert(y0 y0Var) {
        boolean zInsertNotify = super.insertNotify(y0Var, false);
        d1 d1Var = new d1();
        String str = y0Var.field_talker;
        d1Var.f183309b = y0Var;
        d1Var.f183308a = e1.INSERT;
        x0(d1Var);
        if (!this.f183630g) {
            this.f183630g = true;
            ((rd5.t0) rd5.t0.f344539d).k(new q1(this), 1000L, "BizTimeLineInfoStorageThread");
        }
        return zInsertNotify;
    }

    public boolean J1(y0 y0Var) {
        boolean zUpdateNotify = super.updateNotify(y0Var, false, "msgSvrId");
        d1 d1Var = new d1();
        String str = y0Var.field_talker;
        d1Var.f183309b = y0Var;
        d1Var.f183308a = e1.UPDATE;
        x0(d1Var);
        return zUpdateNotify;
    }

    public boolean O0(String str) {
        y0 y0Var = new y0();
        y0Var.field_talker = str;
        boolean zDelete = super.delete((ht4.f0) y0Var, false, "talker");
        d1 d1Var = new d1();
        d1Var.f183309b = y0Var;
        d1Var.f183308a = e1.DELETE;
        x0(d1Var);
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

    public y0 S0(long j16, String str) {
        y0 y0Var = new y0();
        Cursor cursorK = this.f183627d.k("BizTimeLineSingleMsgInfo", null, str + "=?", new String[]{"" + j16}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            return null;
        }
        y0Var.convertFrom(cursorK);
        cursorK.close();
        return y0Var;
    }

    public List d1(int i16) {
        return R0(this.f183627d.l("BizTimeLineSingleMsgInfo", null, null, null, null, null, "createTime DESC limit " + i16));
    }

    public y0 e1(String str) {
        y0 y0Var = null;
        if (str != null && !str.isEmpty()) {
            Cursor cursorA = this.f183627d.a("SELECT * FROM BizTimeLineSingleMsgInfo WHERE status != 4 AND notifyMsgId = ? ORDER BY createTime DESC LIMIT 1", new String[]{str}, 0);
            if (cursorA.moveToFirst()) {
                y0Var = new y0();
                y0Var.convertFrom(cursorA);
            }
            cursorA.close();
        }
        return y0Var;
    }

    public List g1(int i16, long j16) {
        return R0(this.f183627d.l("BizTimeLineSingleMsgInfo", null, "createTime<?", new String[]{"" + j16}, null, null, "createTime DESC limit " + i16));
    }

    public int m1() {
        Cursor cursorA = this.f183627d.a("SELECT count(*) FROM BizTimeLineSingleMsgInfo where status != 4", null, 0);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public int r1(long j16) {
        Cursor cursorA = this.f183627d.a("SELECT count(*) FROM BizTimeLineSingleMsgInfo where status != 4 and talkerId = " + j16 + " ", null, 0);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        return i16;
    }

    public synchronized long v1() {
        if (this.f183631h.longValue() == -50000000) {
            y0 y0Var = null;
            Cursor cursorA = this.f183627d.a("SELECT * FROM BizTimeLineSingleMsgInfo where type=10100 or type=318767153 order by createTime DESC limit 1", null, 0);
            if (cursorA.moveToFirst()) {
                y0Var = new y0();
                y0Var.convertFrom(cursorA);
            }
            cursorA.close();
            if (y0Var != null) {
                this.f183631h.set(y0Var.field_msgId);
            }
        }
        return this.f183631h.incrementAndGet();
    }

    public void x0(d1 d1Var) {
        ht4.t0 t0Var = this.f183628e;
        if (t0Var.d(d1Var)) {
            t0Var.c();
        }
    }
}
