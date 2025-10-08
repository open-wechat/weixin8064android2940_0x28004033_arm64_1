package d62;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.live.plugin.gi0;
import com.tencent.mm.sdk.platformtools.m2;
import ph5.c0;

/* loaded from: classes3.dex */
public final class p implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f208376d;

    public p(q qVar) {
        this.f208376d = qVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        m2.j("FinderLiveViewPagerComm", "onPageSelected: " + i16 + " positionOffset: " + f16, null);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws Resources.NotFoundException {
        m2.j("FinderLiveViewPagerComm", "onPageSelected: " + i16, null);
        q qVar = this.f208376d;
        Object obj = qVar.f208383v.f226097e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        c62.a aVar = (c62.a) obj;
        if (aVar.f19814g instanceof gi0) {
            qVar.C1();
        } else {
            qVar.u1(aVar.f19811d);
        }
        int i17 = 0;
        for (Object obj2 : qVar.f208383v.f226097e) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                c0.p();
                throw null;
            }
            ((c62.a) obj2).i(i17 == i16);
            i17 = i18;
        }
    }
}
