package androidx.viewpager.widget;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes12.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PagerTabStrip f8115d;

    public c(PagerTabStrip pagerTabStrip) {
        this.f8115d = pagerTabStrip;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ViewPager viewPager = this.f8115d.f8091d;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
    }
}
