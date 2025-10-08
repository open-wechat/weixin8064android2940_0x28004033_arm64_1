package com.tencent.mm.plugin.appbrand.appusage;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import wq4.h06;
import wq4.i06;
import wq4.l07;

/* loaded from: classes8.dex */
public final class w2 extends ht4.q0 {

    /* renamed from: f */
    public static final String[] f72210f = {ht4.l0.getCreateSQLs(t2.f72162w, "AppBrandStarApp")};

    /* renamed from: g */
    public static final u2 f72211g = new r2();

    /* renamed from: h */
    public static final u2 f72212h = new s2();

    /* renamed from: d */
    public final ht4.i0 f72213d;

    /* renamed from: e */
    public final v2 f72214e;

    public w2(ht4.i0 i0Var) {
        this.f72213d = i0Var;
        this.f72214e = new v2(i0Var);
    }

    public boolean G0(String str, int i16) {
        Cursor cursorL = x8.K0(str) ? null : this.f72213d.l("AppBrandStarApp", null, String.format(Locale.US, "%s=? and %s=?", gl.d4.COL_USERNAME, "versionType"), new String[]{str, String.valueOf(i16)}, null, null, null);
        if (cursorL == null) {
            return false;
        }
        boolean zMoveToFirst = cursorL.moveToFirst();
        cursorL.close();
        return zMoveToFirst;
    }

    public boolean O0(String str, int i16, boolean z16) {
        boolean z17;
        if (x8.K0(str)) {
            return false;
        }
        t2 t2Var = new t2();
        t2Var.field_username = str;
        t2Var.field_versionType = i16;
        String[] strArr = {"versionType", gl.d4.COL_USERNAME};
        v2 v2Var = this.f72214e;
        if (v2Var.get(t2Var, strArr)) {
            v2Var.delete((ht4.f0) t2Var, false, t2.f72161v);
            if (G0(str, i16)) {
                z17 = false;
            } else {
                doNotify("single", 5, t2Var);
                z17 = true;
            }
        } else {
            z17 = true;
        }
        if (z17 && z16) {
            h06 h06Var = new h06();
            h06Var.f400448d = str;
            h06Var.f400449e = i16;
            l lVar = (l) bv4.n0.c(l.class);
            i06 i06Var = new i06();
            i06Var.f401223d = h06Var;
            i06Var.f401227h = 2;
            i06Var.f401224e = null;
            i06Var.f401225f = null;
            lVar.fa(i06Var, l3.f72100i);
        }
        h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(str);
        if (b5VarDa == null || x8.K0(b5VarDa.field_appId) || Boolean.valueOf(h9.ya().G0(h21.d1.a(b5VarDa.field_appId), "true")).booleanValue()) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(b5VarDa == null);
            objArr[1] = b5VarDa != null ? b5VarDa.field_appId : null;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandStarAppStorage", "restore receive status fail, attributes is null: %b, appId: %s", objArr);
        } else {
            h9.ya().e(h21.d1.a(b5VarDa.field_appId));
        }
        return z17;
    }

    @Override // ht4.q0, ht4.j0
    public void add(ht4.o0 o0Var) {
        add("MicroMsg.AppBrandStarAppStorage.WORKER", o0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00a0 A[Catch: Exception -> 0x00a3, TRY_LEAVE, TryCatch #6 {Exception -> 0x00a3, blocks: (B:136:0x0075, B:144:0x008c, B:155:0x00a0, B:153:0x009d, B:152:0x009a, B:138:0x007b, B:141:0x0082, B:143:0x0088, B:148:0x0094), top: B:227:0x0075, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int e0(java.lang.String r20, int r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appusage.w2.e0(java.lang.String, int, boolean):int");
    }

    public void q0(Class cls, List list, Long l16) {
        u2 u2Var;
        if (cls == l07.class) {
            u2Var = f72211g;
        } else {
            if (cls != LocalUsageInfo.class) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                return;
            }
            u2Var = f72212h;
        }
        long id6 = Thread.currentThread().getId();
        ht4.i0 i0Var = this.f72213d;
        long jB = i0Var.b(id6);
        i0Var.delete("AppBrandStarApp", "", null);
        if (!x8.L0(list)) {
            List listV0 = list != null ? ph5.n0.v0(list) : null;
            t2 t2Var = new t2();
            int i16 = 0;
            for (Object obj : listV0) {
                if (!x8.K0(u2Var.d(obj))) {
                    t2Var.field_username = u2Var.d(obj);
                    t2Var.field_versionType = u2Var.c(obj);
                    t2Var.field_updateTime = u2Var.a(obj);
                    i16++;
                    t2Var.field_orderSequence = i16 * x2.h() * 2;
                    String strB = u2Var.b(obj);
                    t2Var.field_appPath = strB;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandStarAppStorage", "record.field_username:%s, field_appPath:%s", t2Var.field_username, strB);
                    i0Var.c("AppBrandStarApp", null, t2Var.convertTo());
                }
            }
        }
        i0Var.h(jB);
        doNotify("batch", 3, l16);
    }

    public int s0() {
        Cursor cursorJ = this.f72213d.j("select count(*) from AppBrandStarApp", null);
        if (cursorJ != null && !cursorJ.isClosed()) {
            i = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
            cursorJ.close();
        }
        return i;
    }

    public ArrayList t0(int i16, x5 x5Var) {
        return x0(i16, x5Var, Integer.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0130 A[Catch: Exception -> 0x0138, SQLiteException -> 0x0141, all -> 0x016c, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x0141, Exception -> 0x0138, blocks: (B:125:0x0105, B:127:0x0130), top: B:154:0x0105, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x014b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList x0(int r23, com.tencent.mm.plugin.appbrand.appusage.x5 r24, int r25) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appusage.w2.x0(int, com.tencent.mm.plugin.appbrand.appusage.x5, int):java.util.ArrayList");
    }
}
