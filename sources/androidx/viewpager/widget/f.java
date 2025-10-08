package androidx.viewpager.widget;

import androidx.viewpager.widget.ViewPager;
import java.util.Comparator;

/* loaded from: classes12.dex */
public final class f implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((ViewPager.ItemInfo) obj).position - ((ViewPager.ItemInfo) obj2).position;
    }
}
