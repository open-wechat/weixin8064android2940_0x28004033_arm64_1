package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;

/* loaded from: classes2.dex */
public interface r9 {
    void f2(int i16, int i17, int i18, int i19);

    void i(int i16, int i17, int i18, int i19);

    void l(boolean z16, int i16, FinderHomeTabFragment finderHomeTabFragment);

    default void onPageScrollStateChanged(int i16) {
    }

    void onPageScrolled(int i16, float f16, int i17);
}
