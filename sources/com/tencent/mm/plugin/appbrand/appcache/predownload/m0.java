package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.service.k5;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import java.util.List;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class m0 extends bv4.w implements m5 {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f71471d = new m0();

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void M7(String str, String str2, int i16) {
        df0.a.c(new PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams(str, i16, str2, null, null, 24, null), h0.f71451d, null, 4, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void Nb(List list) {
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void Z4(List list, r5 r5Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void l4(String str, String str2, String str3, int i16) {
        df0.a.c(new PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams(str, i16, str2, str3, null, 16, null), i0.f71454d, null, 4, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void m4() {
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void t7(String str, int i16) {
        if (str == null || str.length() == 0) {
            return;
        }
        df0.a.c(new PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams(str, i16, null, null, null, 28, null), g0.f71447d, null, 4, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void u3(k5 request) {
        kotlin.jvm.internal.o.g(request, "request");
        df0.a.b(new PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams(request.f83527a, request.f83529c, request.f83528b, request.f83530d, request.f83531e), k0.f71461d, new l0(request));
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void u4(List list) {
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void z3(String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void z8(String str, String str2, int i16) {
        df0.a.c(new PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams(str, i16, str2, null, null, 24, null), f0.f71445d, null, 4, null);
    }
}
