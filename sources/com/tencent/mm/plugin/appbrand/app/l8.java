package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes3.dex */
public final class l8 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f70830a;

    public l8(com.tencent.mm.ipcinvoker.r rVar) {
        this.f70830a = rVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        Integer num = (Integer) obj;
        com.tencent.mm.ipcinvoker.r rVar = this.f70830a;
        if (rVar != null) {
            kotlin.jvm.internal.o.d(num);
            rVar.a(new ServiceForWebViewAnyProcess$IPCReportMiniProgramPageDataResult(num.intValue(), true, null));
        }
    }
}
