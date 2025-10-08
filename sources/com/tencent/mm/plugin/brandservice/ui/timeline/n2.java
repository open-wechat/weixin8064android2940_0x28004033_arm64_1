package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes.dex */
public final class n2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(BizTestUI bizTestUI) {
        super(0);
        this.f88786d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        this.f88786d.f.C("forbidDeleteCanvasFromJS", false);
        return oh5.f0.f319900a;
    }
}
