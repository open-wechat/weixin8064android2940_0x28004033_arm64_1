package com.tencent.mm.plugin.appbrand.config;

import android.util.Pair;
import com.tencent.mm.modelbase.n3;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.stubs.logger.Log;
import e65.q;
import h21.b5;
import h21.f4;
import h21.g4;
import h21.i4;
import h21.j4;
import h21.m4;
import h21.n4;
import h21.p3;
import h21.s3;
import h21.v3;
import h21.w0;
import h21.x0;
import h21.x3;
import h21.z3;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import rd5.t0;
import rg0.j1;
import wq4.u07;
import wq4.v07;

/* loaded from: classes8.dex */
public abstract class p extends n4 {
    /* JADX WARN: Removed duplicated region for block: B:170:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0054 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static e65.q c(java.util.List r17, h21.w0 r18, h21.k4 r19) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.config.p.c(java.util.List, h21.w0, h21.k4):e65.q");
    }

    public static q d(List list, w0 w0Var) {
        if (x8.L0(list)) {
            return ma5.h.c(Collections.emptyList());
        }
        x0 x0Var = new x0(list, w0Var);
        int iHashCode = x0Var.hashCode();
        m2.j("MicroMsg.WxaAttrSyncHelper", "BatchWxaAttrSync(%d) commit", Integer.valueOf(iHashCode));
        return x0Var.j().l(new f4(iHashCode, w0Var, list));
    }

    public static boolean e(String str) {
        if (x8.K0(str) || vt0.m.a(str)) {
            return false;
        }
        m2.e("MicroMsg.WxaAttrSyncHelper", "checkLogIfInvalidUsername %s, %s", str, c4.c(new Throwable()));
        g0.INSTANCE.y(a71.b.CTRL_INDEX, 1);
        return true;
    }

    public static com.tencent.mm.protobuf.g f(String str) {
        b5 b5VarV1 = h9.Pa().v1(str, "syncVersion");
        return b5VarV1 == null ? new com.tencent.mm.protobuf.g(new byte[0], 0, 0) : p3.r1(b5VarV1);
    }

    public static long g(boolean z16, boolean z17) {
        if (!z16) {
            return z17 ? AppBrandGlobalSystemConfig.b().L : AppBrandGlobalSystemConfig.b().K;
        }
        long j16 = AppBrandGlobalSystemConfig.b().M.f72847i;
        m2.j("MicroMsg.WxaAttrSyncHelper", "getSyncFreq forInvalidContact, return %d", Long.valueOf(j16));
        return j16;
    }

    public static Pair h(String str, boolean z16, m4 m4Var, j4 j4Var) {
        return e(str) ? new Pair(null, null) : i(str, z16, m4Var, new x3(str, j4Var), null);
    }

    public static Pair i(String str, boolean z16, m4 m4Var, g4 g4Var, PBool pBool) {
        Object objD;
        String username;
        com.tencent.mm.modelbase.f fVar = null;
        if (x8.K0(str) || !j1.b().f345558p) {
            return Pair.create(null, null);
        }
        if (!z16) {
            objD = g4Var.d(str);
            if (objD != null && !g4Var.a(objD)) {
                m2.j("MicroMsg.WxaAttrSyncHelper", "loadOrSync, ignoreLocal %b, no need cgi sync, key:%s", Boolean.valueOf(z16), str);
                m(objD);
            }
            return Pair.create(objD, fVar);
        }
        objD = null;
        if (m4Var != null) {
            m4Var.a();
        }
        com.tencent.mm.modelbase.f fVarQ = g4Var.b(str).q();
        if (fVarQ == null || (fVarQ instanceof n3) || fVarQ.f66520a != 0 || fVarQ.f66521b != 0) {
            Object[] objArr = new Object[4];
            objArr[0] = Boolean.valueOf(z16);
            objArr[1] = Integer.valueOf(fVarQ == null ? -1 : fVarQ.f66520a);
            objArr[2] = Integer.valueOf(fVarQ != null ? fVarQ.f66521b : -1);
            objArr[3] = fVarQ == null ? "null resp" : fVarQ.f66522c;
            m2.e("MicroMsg.WxaAttrSyncHelper", "loadOrSync, ignoreLocal %b, errType = %d, errCode = %d, errMsg = %s", objArr);
            return (objD == null && (objD = g4Var.d(str)) == null) ? Pair.create(null, fVarQ) : Pair.create(objD, fVarQ);
        }
        Iterator it = ((v07) fVarQ.f66523d).f412145e.iterator();
        while (true) {
            if (!it.hasNext()) {
                username = null;
                break;
            }
            u07 u07Var = (u07) it.next();
            if ("UserName".equalsIgnoreCase(u07Var.f411212d)) {
                username = u07Var.f411213e;
                if (!username.endsWith("@app")) {
                    username = username.concat("@app");
                }
            }
        }
        if (x8.K0(username)) {
            username = g4Var.getUsername();
            if (x8.K0(username)) {
                m2.e("MicroMsg.WxaAttrSyncHelper", "loadOrSync, ignoreLocal %b, key %s, cgi sync fail username invalid", Boolean.valueOf(z16), str);
                return Pair.create(null, null);
            }
        }
        m2.j("MicroMsg.WxaAttrSyncHelper", "loadOrSync key(%s), username(%s), flushAttrs", str, username);
        s3 s3VarPa = h9.Pa();
        com.tencent.mm.protobuf.f fVar2 = fVarQ.f66523d;
        if (s3VarPa.e1(username, ((v07) fVar2).f412144d, ((v07) fVar2).f412145e, true) && pBool != null) {
            pBool.value = true;
        }
        objD = g4Var.d(str);
        m2.j("MicroMsg.WxaAttrSyncHelper", "loadOrSync, ignoreLocal %b, cgi sync result, key:%s", Boolean.valueOf(z16), str);
        m(objD);
        fVar = fVarQ;
        return Pair.create(objD, fVar);
    }

    public static void j(String str, boolean z16, i4 i4Var, j4 j4Var) {
        if (e(str)) {
            return;
        }
        ((t0) t0.f344539d).g(new z3(str, z16, j4Var, i4Var));
    }

    public static boolean k(String str) {
        b5 b5VarG1 = h9.Pa().G1(str, "syncTimeSecond");
        return l(str, false, false, b5VarG1 == null ? 0L : b5VarG1.field_syncTimeSecond);
    }

    public static boolean l(String str, boolean z16, boolean z17, long j16) {
        if (h9.Pa() == null) {
            m2.s("MicroMsg.WxaAttrSyncHelper", "needUpdateAttr(%s), storage NULL", str);
            return false;
        }
        long jI1 = x8.i1();
        long jG = g(z16, z17);
        m2.g();
        return jI1 - j16 >= jG || j16 > jI1 + jG;
    }

    public static void m(Object obj) {
        if (!(obj instanceof b5)) {
            m2.j("MicroMsg.WxaAttrSyncHelper", "printContact %s", obj);
            return;
        }
        b5 b5Var = (b5) obj;
        b5Var.getClass();
        Locale locale = Locale.ENGLISH;
        String[] strArr = {String.format(locale, ">>>>>> WxaAttributes(%s|%s|%s)START >>>>>>", b5Var.field_username, b5Var.field_appId, b5Var.field_nickname), ">>> field_appInfo=" + b5Var.field_appInfo, ">>> field_versionInfo=" + b5Var.field_versionInfo, ">>> field_dynamicInfo=" + b5Var.field_dynamicInfo, String.format(locale, ">>>>>> WxaAttributes(%s|%s|%s) END >>>>>>", b5Var.field_username, b5Var.field_appId, b5Var.field_nickname)};
        for (int i16 = 0; i16 < 5; i16++) {
            Log.println(4, "MicroMsg.AppBrand.WxaAttributes", strArr[i16]);
        }
    }

    public static void n(String str) {
        if (!e(str) && k(str)) {
            h(str, true, null, null);
        }
    }

    public static void o(String str) {
        if (e(str)) {
            return;
        }
        ((t0) t0.f344539d).g(new v3(str));
    }
}
