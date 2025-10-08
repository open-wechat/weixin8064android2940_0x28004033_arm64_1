package androidx.viewpager.widget;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import java.util.Comparator;

/* loaded from: classes12.dex */
public class q implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ViewPager.LayoutParams layoutParams = (ViewPager.LayoutParams) ((View) obj).getLayoutParams();
        ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) ((View) obj2).getLayoutParams();
        boolean z16 = layoutParams.f8105a;
        return z16 != layoutParams2.f8105a ? z16 ? 1 : -1 : layoutParams.f8109e - layoutParams2.f8109e;
    }
}
