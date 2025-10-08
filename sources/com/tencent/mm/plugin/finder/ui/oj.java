package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes.dex */
public final class oj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121893d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj(FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI) {
        super(0);
        this.f121893d = finderWxProfileJumpDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f121893d.getIntent().getStringExtra("InteractionUsername");
        return stringExtra == null ? "" : stringExtra;
    }
}
