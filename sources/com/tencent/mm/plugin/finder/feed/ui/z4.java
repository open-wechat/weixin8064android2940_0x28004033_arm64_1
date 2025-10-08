package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class z4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGameLivePostVerifyUI f104952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(FinderGameLivePostVerifyUI finderGameLivePostVerifyUI) {
        super(0);
        this.f104952d = finderGameLivePostVerifyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f104952d.getIntent().getStringExtra("APPID");
    }
}
