package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

/* loaded from: classes6.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f88947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f88948e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String str, di5.l lVar) {
        super(1);
        this.f88947d = str;
        this.f88948e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.appbrand.jsruntime.r jsContext = (com.tencent.mm.plugin.appbrand.jsruntime.r) obj;
        kotlin.jvm.internal.o.g(jsContext, "jsContext");
        ((com.tencent.mm.plugin.appbrand.jsruntime.n) jsContext).evaluateJavascript(this.f88947d, new h0(this.f88948e));
        return oh5.f0.f319900a;
    }
}
