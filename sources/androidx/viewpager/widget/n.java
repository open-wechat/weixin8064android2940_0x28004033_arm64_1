package androidx.viewpager.widget;

import android.content.res.Resources;
import android.database.DataSetObserver;

/* loaded from: classes12.dex */
public class n extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPager f8123a;

    public n(ViewPager viewPager) {
        this.f8123a = viewPager;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() throws Resources.NotFoundException {
        this.f8123a.dataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() throws Resources.NotFoundException {
        this.f8123a.dataSetChanged();
    }
}
