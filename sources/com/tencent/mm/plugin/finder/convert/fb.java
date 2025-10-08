package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class fb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f97762e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(BaseFinderFeed baseFinderFeed, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f97761d = baseFinderFeed;
        this.f97762e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f97761d.e1(true);
        ((View) this.f97762e.f292782d).animate().translationX(0.0f).setInterpolator(new DecelerateInterpolator()).setStartDelay(100L).setDuration(300L).start();
        return oh5.f0.f319900a;
    }
}
