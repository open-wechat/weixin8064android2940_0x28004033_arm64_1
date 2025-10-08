package androidx.viewpager.widget;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes12.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PagerTabStrip f8114d;

    public b(PagerTabStrip pagerTabStrip) {
        this.f8114d = pagerTabStrip;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        this.f8114d.f8091d.setCurrentItem(r2.getCurrentItem() - 1);
    }
}
