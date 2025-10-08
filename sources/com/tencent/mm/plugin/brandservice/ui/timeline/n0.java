package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes6.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88784d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(BizTestUI bizTestUI) {
        super(0);
        this.f88784d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.a.a();
        tw4.e1.S(this.f88784d, "clear all cached data");
        return oh5.f0.f319900a;
    }
}
