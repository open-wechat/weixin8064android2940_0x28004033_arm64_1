package com.tencent.mm.plugin.appbrand;

/* loaded from: classes6.dex */
public class k7 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.performance.a f79209d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f79210e;

    public k7(k6 k6Var, com.tencent.mm.plugin.appbrand.performance.a aVar) {
        this.f79210e = k6Var;
        this.f79209d = aVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        com.tencent.mm.plugin.appbrand.performance.h.b(this.f79210e, this.f79209d);
        return true;
    }
}
