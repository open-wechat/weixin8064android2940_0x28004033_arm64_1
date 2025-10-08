package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes8.dex */
public class d1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f79672d;

    public d1(r1 r1Var) {
        this.f79672d = r1Var;
        r1Var.f80221d = this;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        try {
            r1.a(this.f79672d, (AppBrandPrepareTask$PrepareResult) obj);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.x3.h(new c1(this, th6));
        }
    }
}
