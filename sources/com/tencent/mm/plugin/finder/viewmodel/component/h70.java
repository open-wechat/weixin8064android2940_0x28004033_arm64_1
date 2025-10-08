package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;

/* loaded from: classes2.dex */
public final class h70 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTabUIC f126530d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h70(FinderTabUIC finderTabUIC) {
        super(0);
        this.f126530d = finderTabUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderTabUIC finderTabUIC = this.f126530d;
        ViewPager viewPager = finderTabUIC.f125650h;
        if ((viewPager != null && viewPager.getCurrentItem() == 0) && (!finderTabUIC.T3().isEmpty())) {
            FinderFragmentChangeObserver finderFragmentChangeObserver = finderTabUIC.f125659t;
            if (finderFragmentChangeObserver == null) {
                kotlin.jvm.internal.o.o("fragmentChangeObserver");
                throw null;
            }
            finderFragmentChangeObserver.onPageSelected(0);
        }
        return oh5.f0.f319900a;
    }
}
