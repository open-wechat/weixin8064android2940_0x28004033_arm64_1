package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderGameLivePostVerifyUI f104203d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(FinderGameLivePostVerifyUI finderGameLivePostVerifyUI) {
        super(0);
        this.f104203d = finderGameLivePostVerifyUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f104203d.getIntent().getIntExtra("VERSION_TYPE", 0));
    }
}
