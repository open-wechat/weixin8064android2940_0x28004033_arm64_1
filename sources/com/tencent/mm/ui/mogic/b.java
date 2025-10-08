package com.tencent.mm.ui.mogic;

import android.view.View;
import com.tencent.mm.ui.mogic.WxViewPager;
import java.util.Comparator;

/* loaded from: classes12.dex */
public class b implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        WxViewPager.LayoutParams layoutParams = (WxViewPager.LayoutParams) ((View) obj).getLayoutParams();
        WxViewPager.LayoutParams layoutParams2 = (WxViewPager.LayoutParams) ((View) obj2).getLayoutParams();
        boolean z16 = layoutParams.f196099a;
        return z16 != layoutParams2.f196099a ? z16 ? 1 : -1 : layoutParams.f196103e - layoutParams2.f196103e;
    }
}
