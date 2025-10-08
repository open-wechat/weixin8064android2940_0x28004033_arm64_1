package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes.dex */
public final class pj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI) {
        super(0);
        this.f121929d = finderWxProfileJumpDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f121929d.getIntent().getIntExtra("InteractionRequestScene", 0));
    }
}
