package v72;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.ui.widget.TopRoundCornerConstraintLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class e0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final TopRoundCornerConstraintLayout f379681a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f379682b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageView f379683c;

    /* renamed from: d, reason: collision with root package name */
    public final TabLayout f379684d;

    /* renamed from: e, reason: collision with root package name */
    public final ViewPager f379685e;

    public e0(TopRoundCornerConstraintLayout topRoundCornerConstraintLayout, WeImageView weImageView, FrameLayout frameLayout, TopRoundCornerConstraintLayout topRoundCornerConstraintLayout2, TextView textView, ImageView imageView, TabLayout tabLayout, ViewPager viewPager) {
        this.f379681a = topRoundCornerConstraintLayout;
        this.f379682b = textView;
        this.f379683c = imageView;
        this.f379684d = tabLayout;
        this.f379685e = viewPager;
    }

    @Override // q5.a
    public View h() {
        return this.f379681a;
    }
}
