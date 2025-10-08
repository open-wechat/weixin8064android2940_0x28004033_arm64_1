package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes.dex */
public final class rj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTeenModeLimitUI f104698d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(FinderTeenModeLimitUI finderTeenModeLimitUI) {
        super(0);
        this.f104698d = finderTeenModeLimitUI;
    }

    @Override // di5.a
    public Object invoke() {
        FinderTeenModeLimitUI finderTeenModeLimitUI = this.f104698d;
        finderTeenModeLimitUI.setResult(11112);
        if (!(finderTeenModeLimitUI.isFinishing() | finderTeenModeLimitUI.isDestroyed())) {
            finderTeenModeLimitUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
