package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class d5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGameLivePostVerifyUI f104173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(FinderGameLivePostVerifyUI finderGameLivePostVerifyUI) {
        super(0);
        this.f104173d = finderGameLivePostVerifyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f104173d.getIntent().getStringExtra("REPORT_INFO");
    }
}
