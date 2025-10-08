package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes3.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderErrorTipUI f104196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(FinderErrorTipUI finderErrorTipUI) {
        super(0);
        this.f104196d = finderErrorTipUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f104196d.getIntent().getStringExtra("KEY_ERR_MSG");
    }
}
