package com.tencent.mm.plugin.finder.ui.fav;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGlobalMixFavFragment f121544d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(FinderGlobalMixFavFragment finderGlobalMixFavFragment) {
        super(1);
        this.f121544d = finderGlobalMixFavFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).intValue();
        int i16 = FinderGlobalMixFavFragment.f121464x;
        FinderGlobalMixFavFragment finderGlobalMixFavFragment = this.f121544d;
        finderGlobalMixFavFragment.d0("onTabSelected");
        finderGlobalMixFavFragment.f121467v = SystemClock.elapsedRealtime();
        return oh5.f0.f319900a;
    }
}
