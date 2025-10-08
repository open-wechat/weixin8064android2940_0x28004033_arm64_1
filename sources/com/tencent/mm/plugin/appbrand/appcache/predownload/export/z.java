package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.service.f5;
import com.tencent.mm.plugin.appbrand.service.g5;
import com.tencent.mm.plugin.appbrand.service.h5;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes6.dex */
public final class z extends bv4.w implements h5 {

    /* renamed from: d, reason: collision with root package name */
    public static final z f71443d = new z();

    @Override // com.tencent.mm.plugin.appbrand.service.h5
    public boolean E5(String str, int i16) {
        IPCBoolean iPCBoolean;
        if ((str == null || str.length() == 0) || (iPCBoolean = (IPCBoolean) df0.a.d(new WxaPkgDownloaderExportServiceIPC$DownloadPkgParam(str, i16), t.f71433a)) == null) {
            return false;
        }
        return iPCBoolean.f64400d;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.h5
    public void R6(String str, int i16, g5 g5Var, f5 f5Var) {
        if (!(str == null || str.length() == 0)) {
            df0.a.b(new WxaPkgDownloaderExportServiceIPC$DownloadPkgParam(str, i16), x.f71439d, new y(g5Var, f5Var));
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
        df0.a.c(new WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs(str, str2, i16), u.f71434d, null, 4, null);
    }
}
