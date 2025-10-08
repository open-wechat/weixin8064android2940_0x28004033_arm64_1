package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88793d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(BizTestUI bizTestUI) {
        super(0);
        this.f88793d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f88793d.f.C("forbidDeleteCanvasFromJS", true);
        return oh5.f0.f319900a;
    }
}
