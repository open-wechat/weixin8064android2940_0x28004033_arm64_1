package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes8.dex */
public final class e1 implements s44.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f76028a;

    public e1(f1 f1Var) {
        this.f76028a = f1Var;
    }

    @Override // s44.g1
    public void onFinishAction(int i16, String str, e64.r0 r0Var) {
        PublishTextStatusResult publishTextStatusResult = new PublishTextStatusResult();
        publishTextStatusResult.f74241d = i16;
        publishTextStatusResult.f74242e = str;
        publishTextStatusResult.f74243f = r0Var != null ? r0Var.toByteArray() : null;
        this.f76028a.finishProcess(publishTextStatusResult);
    }
}
