package y32;

import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes6.dex */
public final class k implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f429186a;

    /* renamed from: b, reason: collision with root package name */
    public final TabLayout f429187b;

    /* renamed from: c, reason: collision with root package name */
    public final FinderViewPager f429188c;

    public k(LinearLayout linearLayout, LinearLayout linearLayout2, TabLayout tabLayout, HardTouchableLayout hardTouchableLayout, FinderViewPager finderViewPager) {
        this.f429186a = linearLayout;
        this.f429187b = tabLayout;
        this.f429188c = finderViewPager;
    }

    @Override // q5.a
    public View h() {
        return this.f429186a;
    }
}
