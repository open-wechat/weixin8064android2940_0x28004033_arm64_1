package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes2.dex */
public final class q0 implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final HardTouchableLayout f429284a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f429285b;

    /* renamed from: c, reason: collision with root package name */
    public final ProgressBar f429286c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f429287d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f429288e;

    public q0(HardTouchableLayout hardTouchableLayout, TextView textView, FrameLayout frameLayout, LinearLayout linearLayout, AppBarLayout appBarLayout, TextView textView2, LinearLayout linearLayout2, ImageView imageView, TextView textView3, TextView textView4, CoordinatorLayout coordinatorLayout, TextView textView5, FrameLayout frameLayout2, LinearLayout linearLayout3, WeImageView weImageView, LinearLayout linearLayout4, WeImageView weImageView2, HardTouchableLayout hardTouchableLayout2, LinearLayout linearLayout5, WeImageView weImageView3, TextView textView6, FrameLayout frameLayout3, FrameLayout frameLayout4, ProgressBar progressBar, TextView textView7, TabLayout tabLayout, HardTouchableLayout hardTouchableLayout3, FrameLayout frameLayout5, LinearLayout linearLayout6, FinderViewPager finderViewPager) {
        this.f429284a = hardTouchableLayout;
        this.f429285b = frameLayout2;
        this.f429286c = progressBar;
        this.f429287d = textView7;
        this.f429288e = linearLayout6;
    }

    @Override // q5.a
    public View h() {
        return this.f429284a;
    }
}
