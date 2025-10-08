package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes3.dex */
public final class v8 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e65.b f70962d;

    public v8(e65.b bVar) {
        this.f70962d = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult = (ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult) obj;
        int i16 = serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult.f70651d;
        boolean z16 = serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult.f70652e;
        e65.b bVar = this.f70962d;
        if (z16) {
            bVar.c(Integer.valueOf(i16));
        } else {
            bVar.a(serviceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult.f70653f);
        }
    }
}
