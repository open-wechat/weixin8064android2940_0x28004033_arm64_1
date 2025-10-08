package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.util.Log;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appcache.l3;
import com.tencent.mm.plugin.appbrand.appcache.z9;
import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.plugin.appbrand.service.g5;
import com.tencent.mm.plugin.appbrand.service.h5;
import com.tencent.mm.sdk.platformtools.m2;
import h21.k2;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes6.dex */
public final class m0 extends bv4.w implements h5 {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f71422d;

    static {
        new f0(null);
        f71422d = new e0();
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h5
    public boolean E5(String str, int i16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        m2.j("MicroMsg.WxaPkgDownloaderExportServiceImpl", "deletePkgsForAppId(appId:" + str + ", versionType:" + i16 + "), stack:" + Log.getStackTraceString(new Throwable()), null);
        z9 z9VarGa = h9.ga();
        if (z9VarGa == null) {
            return false;
        }
        int iD = z9VarGa.d(str, i16);
        m2.j("MicroMsg.WxaPkgDownloaderExportServiceImpl", "deletePkgsForAppId(appId:" + str + ", versionType:" + i16 + "), count:" + iD, null);
        if (iD <= 0) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.task.s0.f83978h.a().t(str, i16, true);
        l3.f71249a.m();
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h5
    public void R6(String str, int i16, g5 g5Var, f5 f5Var) {
        if (!(str == null || str.length() == 0)) {
            ma5.h.a().i(new h0(i16, str, f5Var)).i(new k0(str, i16, g5Var, f5Var)).b(l0.f71421a);
        } else if (f5Var != null) {
            f5Var.a(-1, "invalid appId");
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h5
    public void xa(String str, String str2, int i16) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        k2.f258230a.a(str, str2, i16);
    }
}
