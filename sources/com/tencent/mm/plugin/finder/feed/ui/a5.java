package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGameLivePostVerifyUI f103923d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(FinderGameLivePostVerifyUI finderGameLivePostVerifyUI) {
        super(0);
        this.f103923d = finderGameLivePostVerifyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f103923d.getIntent().getStringExtra("WXA_DEVELOPER_CUSTOM_PARAM");
    }
}
