package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class u<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final u f71434d = new u();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        m0 m0Var;
        WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs = (WxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs) obj;
        String str = wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs.f71370d;
        String str2 = wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs.f71371e;
        int i16 = wxaPkgDownloaderExportServiceIPC$RegisterPkgSpecs.f71372f;
        try {
            m0Var = (m0) m0.f71422d.b();
        } catch (Exception e16) {
            m2.e("MicroMsg.WxaPkgDownloaderExportServiceIPC", "registerPkgSpecs(username:" + str + ", appId:" + str2 + ", scene:" + i16 + ") get exception:" + e16, null);
        }
        if (m0Var == null) {
            if (!j1.b().f345558p) {
                throw new nt0.c();
            }
            throw null;
        }
        m0Var.xa(str, str2, i16);
        if (rVar != null) {
            df0.a.a(rVar);
        }
    }
}
