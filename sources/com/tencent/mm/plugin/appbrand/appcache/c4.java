package com.tencent.mm.plugin.appbrand.appcache;

import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@cv4.b
/* loaded from: classes8.dex */
public final class c4 extends bv4.w implements lb {

    /* renamed from: d, reason: collision with root package name */
    public static final c4 f71097d = new c4();

    public final String Ba() {
        String strH = rg0.j1.u().h();
        kotlin.jvm.internal.o.d(strH);
        if (!wk5.i0.l(strH, "/", false)) {
            strH = strH.concat("/");
        }
        String str = strH + "appbrand/pagesidx/";
        com.tencent.mm.vfs.w6.v(str);
        return str;
    }

    public void Ca(String appId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (!rg0.j1.b().m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaVersionPagePathIndexStorage.IndexStorageMM", "removeIndexByAppId(" + appId + "), account().hasInitialized()==FALSE", null);
            return;
        }
        if (ma()) {
            ArrayList<com.tencent.mm.vfs.r6> arrayList = new ArrayList();
            c4 c4Var = f71097d;
            com.tencent.mm.vfs.r6[] r6VarArrE = new com.tencent.mm.vfs.r6(c4Var.Ba()).E();
            if (r6VarArrE == null) {
                r6VarArrE = new com.tencent.mm.vfs.r6[0];
            }
            ph5.h0.v(arrayList, r6VarArrE);
            com.tencent.mm.vfs.r6[] r6VarArrE2 = new com.tencent.mm.vfs.r6(c4Var.ya()).E();
            if (r6VarArrE2 == null) {
                r6VarArrE2 = new com.tencent.mm.vfs.r6[0];
            }
            ph5.h0.v(arrayList, r6VarArrE2);
            for (com.tencent.mm.vfs.r6 r6Var : arrayList) {
                String name = r6Var != null ? r6Var.getName() : null;
                if (!(name == null || name.length() == 0)) {
                    kotlin.jvm.internal.o.d(r6Var);
                    String name2 = r6Var.getName();
                    kotlin.jvm.internal.o.f(name2, "getName(...)");
                    oh5.l lVarDa = c4Var.da(name2);
                    if (kotlin.jvm.internal.o.b(appId, lVarDa != null ? (String) lVarDa.f319907d : null)) {
                        r6Var.l();
                    }
                }
            }
        }
    }

    public void Fa(String appId, int i16, String pagesJson) {
        String str;
        String string;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(pagesJson, "pagesJson");
        if (!rg0.j1.b().m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaVersionPagePathIndexStorage.IndexStorageMM", "updatePageIndex(appId:" + appId + ", appVersion:" + i16 + "), account().hasInitialized()==FALSE", null);
            return;
        }
        try {
            String str2 = "updatePageIndex(appId:" + appId + ", appVersion:" + i16 + ", pagesJson.length=" + pagesJson.length() + ')';
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String strAa = f71097d.aa(appId, i16);
            byte[] bytes = pagesJson.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            Object objValueOf = Integer.valueOf(com.tencent.mm.vfs.w6.T(strAa, bytes, 0, bytes.length));
            if (objValueOf instanceof je.f) {
                string = ((je.f) objValueOf).R();
            } else {
                string = objValueOf.toString();
                if (string == null) {
                    string = "";
                }
            }
            boolean zA = com.tencent.mm.plugin.appbrand.utils.s4.a();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            str = "MicroMsg.WxaVersionPagePathIndexStorage.IndexStorageMM";
            try {
                if (jElapsedRealtime2 <= 32 || !zA) {
                    com.tencent.mm.sdk.platformtools.m2.j("Luggage.Utils.Profile", "runProfiled:log:" + str2 + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("Luggage.Utils.Profile", "block main thread and skip " + ((int) (jElapsedRealtime2 / 16)) + " frames! runProfiled:log:" + str2 + " cost " + jElapsedRealtime2 + " ms result:" + string + " isMainThread: " + zA + ' ', null);
                }
            } catch (IOException e16) {
                e = e16;
                com.tencent.mm.sdk.platformtools.m2.e(str, "updatePageIndex(appId:" + appId + ", appVersion:" + i16 + "), writeFile failed by " + e, null);
            }
        } catch (IOException e17) {
            e = e17;
            str = "MicroMsg.WxaVersionPagePathIndexStorage.IndexStorageMM";
        }
    }

    public final String aa(String str, int i16) {
        String strO = new com.tencent.mm.vfs.r6(Ba(), str + '_' + i16 + ".idx").o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        String strO2 = new com.tencent.mm.vfs.r6(ya(), str + '_' + i16 + ".idx").o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        return (!com.tencent.mm.vfs.w6.k(strO) || com.tencent.mm.vfs.w6.w(strO, strO2)) ? strO2 : strO;
    }

    public final oh5.l da(String str) {
        List listA0 = wk5.n0.a0(wk5.n0.W(str, ".idx"), new char[]{'_'}, false, 0, 6, null);
        try {
            return new oh5.l((String) listA0.get(0), Integer.valueOf(Integer.parseInt((String) listA0.get(1))));
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean fa(String appId, int i16) {
        kotlin.jvm.internal.o.g(appId, "appId");
        if (rg0.j1.b().m()) {
            return com.tencent.mm.vfs.w6.k(aa(appId, i16));
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaVersionPagePathIndexStorage.IndexStorageMM", "checkIsPageIndexExisted(appId:" + appId + ", appVersion:" + i16 + "), account().hasInitialized()==FALSE", null);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7 A[Catch: Exception -> 0x0159, TryCatch #0 {Exception -> 0x0159, blocks: (B:26:0x0082, B:28:0x00a3, B:35:0x00bf, B:37:0x00c7, B:42:0x00d7, B:38:0x00cf, B:31:0x00ac, B:33:0x00b0), top: B:56:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf A[Catch: Exception -> 0x0159, TryCatch #0 {Exception -> 0x0159, blocks: (B:26:0x0082, B:28:0x00a3, B:35:0x00bf, B:37:0x00c7, B:42:0x00d7, B:38:0x00cf, B:31:0x00ac, B:33:0x00b0), top: B:56:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012b A[Catch: Exception -> 0x0157, TryCatch #1 {Exception -> 0x0157, blocks: (B:46:0x00f5, B:48:0x0152, B:47:0x012b), top: B:58:0x00f1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean ga(java.lang.String r22, int r23, java.lang.String r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.c4.ga(java.lang.String, int, java.lang.String):boolean");
    }

    public final boolean ma() {
        int i16;
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(Ba());
        com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(ya());
        if (r6Var.m() && r6Var.w()) {
            i16 = 0;
        } else {
            try {
                r6Var.l();
                i16 = 1;
            } catch (Exception unused) {
            }
        }
        if (!r6Var2.m() || !r6Var2.w()) {
            try {
                r6Var2.l();
                i16 |= 2;
            } catch (Exception unused2) {
            }
        }
        return i16 != 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void sa() {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.c4.sa():void");
    }

    public final String ya() {
        String strE = vj0.b.e();
        kotlin.jvm.internal.o.d(strE);
        if (!wk5.i0.l(strE, "/", false)) {
            strE = strE.concat("/");
        }
        String str = strE + "appbrand/pagesidx/";
        com.tencent.mm.vfs.w6.v(str);
        return str;
    }
}
