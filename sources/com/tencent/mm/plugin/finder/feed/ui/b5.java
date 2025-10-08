package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class b5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGameLivePostVerifyUI f103959d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5(FinderGameLivePostVerifyUI finderGameLivePostVerifyUI) {
        super(0);
        this.f103959d = finderGameLivePostVerifyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f103959d.getIntent().getBooleanExtra("IGNORE_CONTINUE_LIVE", false));
    }
}
