package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.view.FinderFragmentChangeObserver;

/* loaded from: classes2.dex */
public final class i70 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderTabUIC f126624d;

    /* renamed from: e */
    public final /* synthetic */ int f126625e;

    /* renamed from: f */
    public final /* synthetic */ boolean f126626f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i70(FinderTabUIC finderTabUIC, int i16, boolean z16) {
        super(0);
        this.f126624d = finderTabUIC;
        this.f126625e = i16;
        this.f126626f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        FinderTabUIC finderTabUIC = this.f126624d;
        ViewPager viewPager = finderTabUIC.f125650h;
        int i16 = this.f126625e;
        if (!(viewPager != null && viewPager.getCurrentItem() == i16) && finderTabUIC.T3().size() > i16) {
            finderTabUIC.f125647e = this.f126626f;
            FinderFragmentChangeObserver finderFragmentChangeObserver = finderTabUIC.f125659t;
            if (finderFragmentChangeObserver == null) {
                kotlin.jvm.internal.o.o("fragmentChangeObserver");
                throw null;
            }
            finderFragmentChangeObserver.onPageSelected(i16);
            finderTabUIC.f125647e = true;
        }
        return oh5.f0.f319900a;
    }
}
