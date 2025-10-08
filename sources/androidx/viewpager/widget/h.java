package androidx.viewpager.widget;

import android.content.res.Resources;

/* loaded from: classes12.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPager f8119d;

    public h(ViewPager viewPager) {
        this.f8119d = viewPager;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        ViewPager viewPager = this.f8119d;
        viewPager.setScrollState(0);
        viewPager.populate();
    }
}
