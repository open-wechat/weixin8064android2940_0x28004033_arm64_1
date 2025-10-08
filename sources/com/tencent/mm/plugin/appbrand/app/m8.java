package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes3.dex */
public final class m8 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f70844a;

    public m8(com.tencent.mm.ipcinvoker.r rVar) {
        this.f70844a = rVar;
    }

    @Override // e65.e
    public final void a(Object obj) {
        String errMsg;
        com.tencent.mm.ipcinvoker.r rVar = this.f70844a;
        if (rVar != null) {
            Throwable th6 = obj instanceof Throwable ? (Throwable) obj : null;
            if (th6 == null || (errMsg = th6.getMessage()) == null) {
                errMsg = obj.toString();
            }
            kotlin.jvm.internal.o.g(errMsg, "errMsg");
            rVar.a(new ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult(0, false, errMsg));
        }
    }
}
