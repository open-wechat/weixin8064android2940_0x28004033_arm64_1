package com.tencent.mm.modelstat;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r6;
import com.tencent.mm.sdk.platformtools.s6;
import com.tencent.mm.sdk.platformtools.t6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.HashSet;
import rg0.j1;

/* loaded from: classes10.dex */
public class d0 extends ht4.q0 implements s6 {

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f67350h = {"CREATE TABLE IF NOT EXISTS netstat ( id INTEGER PRIMARY KEY, peroid INT, textCountIn INT, textBytesIn INT, imageCountIn INT, imageBytesIn INT, voiceCountIn INT, voiceBytesIn INT, videoCountIn INT, videoBytesIn INT, mobileBytesIn INT, wifiBytesIn INT, sysMobileBytesIn INT, sysWifiBytesIn INT, textCountOut INT, textBytesOut INT, imageCountOut INT, imageBytesOut INT, voiceCountOut INT, voiceBytesOut INT, videoCountOut INT, videoBytesOut INT, mobileBytesOut INT, wifiBytesOut INT, sysMobileBytesOut INT, sysWifiBytesOut INT, reserved1 INT, reserved2 INT, reserved3 TEXT, realMobileBytesIn INT, realWifiBytesIn INT, realMobileBytesOut INT, realWifiBytesOut INT) ", "CREATE INDEX IF NOT EXISTS  statInfoIndex ON netstat ( peroid ) "};

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f67351i = {"realMobileBytesIn", "realWifiBytesIn", "realMobileBytesOut", "realWifiBytesOut"};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f67352d;

    /* renamed from: e, reason: collision with root package name */
    public long f67353e;

    /* renamed from: f, reason: collision with root package name */
    public final t6 f67354f = new t6(this, j1.e().a(), 30, 2, 300000, 1000);

    /* renamed from: g, reason: collision with root package name */
    public long f67355g;

    public d0(xu4.a0 a0Var) {
        this.f67352d = a0Var;
        HashSet hashSet = new HashSet();
        String[] strArr = f67351i;
        for (int i16 = 0; i16 < 4; i16++) {
            hashSet.add(strArr[i16]);
        }
        xu4.a0 a0Var2 = this.f67352d;
        Cursor cursorA = a0Var2.a("PRAGMA table_info(netstat);", null, 2);
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        while (cursorA.moveToNext()) {
            hashSet.remove(cursorA.getString(columnIndex));
        }
        cursorA.close();
        for (int i17 = 0; i17 < 4; i17++) {
            String str = strArr[i17];
            if (hashSet.contains(str)) {
                a0Var2.i("netstat", "ALTER TABLE netstat ADD COLUMN " + str + " INT;");
            }
        }
        this.f67355g = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.sdk.platformtools.s6
    public void U(t6 t6Var, r6 r6Var) {
        int i16 = r6Var.f182474a;
        v vVar = (v) r6Var.f182476c;
        if (vVar == null || i16 != 1) {
            return;
        }
        int i17 = vVar.f67436c;
        int i18 = vVar.f67435b;
        if (i17 > 0) {
            ContentValues contentValues = new ContentValues();
            if ((vVar.f67434a & 2) != 0) {
                contentValues.put("peroid", Integer.valueOf(vVar.f67436c));
            }
            if ((vVar.f67434a & 4) != 0) {
                contentValues.put("textCountIn", Integer.valueOf(vVar.f67437d));
            }
            if ((vVar.f67434a & 8) != 0) {
                contentValues.put("textBytesIn", Long.valueOf(vVar.f67438e));
            }
            if ((vVar.f67434a & 16) != 0) {
                contentValues.put("imageCountIn", Integer.valueOf(vVar.f67439f));
            }
            if ((vVar.f67434a & 32) != 0) {
                contentValues.put("imageBytesIn", Long.valueOf(vVar.f67440g));
            }
            if ((vVar.f67434a & 64) != 0) {
                contentValues.put("voiceCountIn", Integer.valueOf(vVar.f67441h));
            }
            if ((vVar.f67434a & 128) != 0) {
                contentValues.put("voiceBytesIn", Long.valueOf(vVar.f67442i));
            }
            if ((vVar.f67434a & 256) != 0) {
                contentValues.put("videoCountIn", Integer.valueOf(vVar.f67443j));
            }
            if ((vVar.f67434a & 512) != 0) {
                contentValues.put("videoBytesIn", Long.valueOf(vVar.f67444k));
            }
            if ((vVar.f67434a & 1024) != 0) {
                contentValues.put("mobileBytesIn", Long.valueOf(vVar.f67445l));
            }
            if ((vVar.f67434a & 2048) != 0) {
                contentValues.put("wifiBytesIn", Long.valueOf(vVar.f67446m));
            }
            if ((vVar.f67434a & 4096) != 0) {
                contentValues.put("sysMobileBytesIn", Long.valueOf(vVar.f67447n));
            }
            if ((vVar.f67434a & 8192) != 0) {
                contentValues.put("sysWifiBytesIn", Long.valueOf(vVar.f67448o));
            }
            if ((vVar.f67434a & 16384) != 0) {
                contentValues.put("textCountOut", Integer.valueOf(vVar.f67449p));
            }
            if ((vVar.f67434a & 32768) != 0) {
                contentValues.put("textBytesOut", Long.valueOf(vVar.f67450q));
            }
            if ((vVar.f67434a & 65536) != 0) {
                contentValues.put("imageCountOut", Integer.valueOf(vVar.f67451r));
            }
            if ((vVar.f67434a & 131072) != 0) {
                contentValues.put("imageBytesOut", Long.valueOf(vVar.f67452s));
            }
            if ((vVar.f67434a & 262144) != 0) {
                contentValues.put("voiceCountOut", Integer.valueOf(vVar.f67453t));
            }
            if ((vVar.f67434a & 524288) != 0) {
                contentValues.put("voiceBytesOut", Long.valueOf(vVar.f67454u));
            }
            if ((vVar.f67434a & 1048576) != 0) {
                contentValues.put("videoCountOut", Integer.valueOf(vVar.f67455v));
            }
            if ((vVar.f67434a & 2097152) != 0) {
                contentValues.put("videoBytesOut", Long.valueOf(vVar.f67456w));
            }
            if ((vVar.f67434a & 4194304) != 0) {
                contentValues.put("mobileBytesOut", Long.valueOf(vVar.f67457x));
            }
            if ((vVar.f67434a & 8388608) != 0) {
                contentValues.put("wifiBytesOut", Long.valueOf(vVar.f67458y));
            }
            if ((vVar.f67434a & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0) {
                contentValues.put("sysMobileBytesOut", Long.valueOf(vVar.f67459z));
            }
            if ((vVar.f67434a & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0) {
                contentValues.put("sysWifiBytesOut", Long.valueOf(vVar.A));
            }
            if ((vVar.f67434a & 67108864) != 0) {
                contentValues.put("realMobileBytesIn", Long.valueOf(vVar.B));
            }
            if ((vVar.f67434a & 134217728) != 0) {
                contentValues.put("realWifiBytesIn", Long.valueOf(vVar.C));
            }
            if ((vVar.f67434a & 268435456) != 0) {
                contentValues.put("realMobileBytesOut", Long.valueOf(vVar.D));
            }
            if ((vVar.f67434a & 536870912) != 0) {
                contentValues.put("realWifiBytesOut", Long.valueOf(vVar.E));
            }
            xu4.a0 a0Var = this.f67352d;
            if (i18 < 0) {
                vVar.f67435b = (int) a0Var.y("netstat", d4.COL_ID, contentValues, false);
                return;
            }
            a0Var.e("netstat", contentValues, "peroid=" + i17, null);
        }
    }

    public void e0(v vVar) {
        nh5.a.d(null, vVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (vVar.f67436c <= 0) {
            vVar.f67436c = (int) (jCurrentTimeMillis / 86400000);
        }
        int i16 = vVar.f67436c;
        if (i16 <= 0) {
            return;
        }
        v vVarQ0 = q0(i16);
        if (vVarQ0 == null || vVar.f67436c != vVarQ0.f67436c) {
            vVar.f67434a |= 2;
            vVar.f67435b = -1;
            if (vVarQ0 != null) {
                m2.j("MicroMsg.NetStat", vVarQ0.toString(), null);
            } else {
                m2.j("MicroMsg.NetStat", "NetStat started.", null);
            }
            this.f67355g = jCurrentTimeMillis;
        } else {
            int i17 = vVarQ0.f67434a | 1;
            vVar.f67434a = i17;
            long j16 = vVar.f67437d;
            long j17 = vVarQ0.f67438e;
            vVar.f67437d = (int) (j16 + j17);
            vVar.f67438e += j17;
            long j18 = vVar.f67439f;
            long j19 = vVarQ0.f67440g;
            vVar.f67439f = (int) (j18 + j19);
            vVar.f67440g += j19;
            vVar.f67441h += vVarQ0.f67441h;
            vVar.f67442i += vVarQ0.f67442i;
            vVar.f67443j += vVarQ0.f67443j;
            vVar.f67444k += vVarQ0.f67444k;
            long j26 = vVar.f67445l + vVarQ0.f67445l;
            vVar.f67445l = j26;
            long j27 = vVar.f67446m + vVarQ0.f67446m;
            vVar.f67446m = j27;
            vVar.f67447n += vVarQ0.f67447n;
            vVar.f67448o += vVarQ0.f67448o;
            long j28 = vVar.f67449p;
            long j29 = vVarQ0.f67450q;
            vVar.f67449p = (int) (j28 + j29);
            vVar.f67450q += j29;
            long j36 = vVar.f67451r;
            long j37 = vVarQ0.f67452s;
            vVar.f67451r = (int) (j36 + j37);
            vVar.f67452s += j37;
            vVar.f67453t += vVarQ0.f67453t;
            vVar.f67454u += vVarQ0.f67454u;
            vVar.f67455v += vVarQ0.f67455v;
            vVar.f67456w += vVarQ0.f67456w;
            long j38 = vVar.f67457x + vVarQ0.f67457x;
            vVar.f67457x = j38;
            long j39 = vVar.f67458y + vVarQ0.f67458y;
            vVar.f67458y = j39;
            vVar.f67459z += vVarQ0.f67459z;
            vVar.A += vVarQ0.A;
            vVar.B += vVarQ0.B;
            vVar.C += vVarQ0.C;
            vVar.D += vVarQ0.D;
            vVar.E += vVarQ0.E;
            if (j26 <= 4096 && j27 <= 4096 && j38 <= 4096) {
                int i18 = (j39 > 4096L ? 1 : (j39 == 4096L ? 0 : -1));
            }
            vVar.f67435b = vVarQ0.f67435b;
            vVar.f67434a = i17 | 2;
            if (jCurrentTimeMillis - this.f67355g > 300000) {
                m2.j("MicroMsg.NetStat", vVar.toString(), null);
                this.f67355g = jCurrentTimeMillis;
            }
        }
        t0(vVar);
    }

    @Override // com.tencent.mm.sdk.platformtools.s6
    public void q() {
        long j16 = this.f67353e;
        if (j16 > 0) {
            this.f67352d.h(j16);
        }
    }

    public v q0(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        t6 t6Var = this.f67354f;
        v vVar = (v) t6Var.b(numValueOf);
        if (vVar != null) {
            if (vVar.f67436c != i16) {
                return null;
            }
            return vVar;
        }
        Cursor cursorK = this.f67352d.k("netstat", null, "peroid = " + i16, null, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            vVar = new v();
            vVar.a(cursorK);
        }
        cursorK.close();
        if (vVar != null) {
            t6Var.c(Integer.valueOf(i16), vVar);
            return vVar;
        }
        Integer numValueOf2 = Integer.valueOf(i16);
        v vVar2 = new v();
        vVar2.f67434a = 0;
        vVar2.f67435b = 0;
        vVar2.f67436c = 0;
        vVar2.f67437d = 0;
        vVar2.f67438e = 0L;
        vVar2.f67439f = 0;
        vVar2.f67440g = 0L;
        vVar2.f67441h = 0;
        vVar2.f67442i = 0L;
        vVar2.f67443j = 0;
        vVar2.f67444k = 0L;
        vVar2.f67445l = 0L;
        vVar2.f67446m = 0L;
        vVar2.f67447n = 0L;
        vVar2.f67448o = 0L;
        vVar2.f67449p = 0;
        vVar2.f67450q = 0L;
        vVar2.f67451r = 0;
        vVar2.f67452s = 0L;
        vVar2.f67453t = 0;
        vVar2.f67454u = 0L;
        vVar2.f67455v = 0;
        vVar2.f67456w = 0L;
        vVar2.f67457x = 0L;
        vVar2.f67458y = 0L;
        vVar2.f67459z = 0L;
        vVar2.A = 0L;
        vVar2.B = 0L;
        vVar2.C = 0L;
        vVar2.D = 0L;
        vVar2.E = 0L;
        t6Var.c(numValueOf2, vVar2);
        return vVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.s6
    public boolean s() {
        xu4.a0 a0Var = this.f67352d;
        if (a0Var.v()) {
            m2.j("MicroMsg.NetStat", "summer preAppend inTransaction return false", null);
            return false;
        }
        long jB = a0Var.b(Thread.currentThread().getId());
        this.f67353e = jB;
        if (jB > 0) {
            return true;
        }
        m2.j("MicroMsg.NetStat", "summer preAppend ticket: " + this.f67353e + " return false", null);
        return false;
    }

    public long s0() {
        this.f67354f.a(true);
        boolean z16 = x8.f182599a;
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - 1296000000) / 86400000);
        int iCurrentTimeMillis2 = (int) (((System.currentTimeMillis() / 86400000) * 86400000) / 86400000);
        Cursor cursorA = this.f67352d.a("SELECT peroid FROM netstat  WHERE peroid > " + iCurrentTimeMillis + " order by peroid limit 1", null, 2);
        if (cursorA.moveToFirst()) {
            iCurrentTimeMillis2 = cursorA.getInt(cursorA.getColumnIndex("peroid"));
        }
        cursorA.close();
        return iCurrentTimeMillis2 * 86400000;
    }

    public final boolean t0(v vVar) {
        nh5.a.d(null, vVar);
        nh5.a.g(null, vVar.f67436c > 0);
        return this.f67354f.c(Integer.valueOf(vVar.f67436c), vVar);
    }
}
