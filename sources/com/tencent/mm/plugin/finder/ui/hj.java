package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes.dex */
public final class hj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderWxProfileJumpDetailUI f121652d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(FinderWxProfileJumpDetailUI finderWxProfileJumpDetailUI) {
        super(0);
        this.f121652d = finderWxProfileJumpDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f121652d.getIntent().getStringExtra("InteractionNickname");
        return stringExtra == null ? "" : stringExtra;
    }
}
