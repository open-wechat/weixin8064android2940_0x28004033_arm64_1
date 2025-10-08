package fh2;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f229333d;

    public f(j jVar) {
        this.f229333d = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        j jVar = this.f229333d;
        FinderViewPager finderViewPager = jVar.f229342h;
        if (finderViewPager != null && finderViewPager.isAttachedToWindow()) {
            FinderViewPager finderViewPager2 = jVar.f229342h;
            if (finderViewPager2 != null && finderViewPager2.getOffscreenPageLimit() == 2) {
                m2.j("LiveTabViewPagerConvert", "onBindViewHolder: view pager post delay set page cache", null);
                FinderViewPager finderViewPager3 = jVar.f229342h;
                if (finderViewPager3 == null) {
                    return;
                }
                finderViewPager3.setOffscreenPageLimit(jVar.f229345n.size());
            }
        }
    }
}
