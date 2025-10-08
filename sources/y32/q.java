package y32;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderPagerView;
import com.tencent.mm.plugin.finder.view.FinderViewPager;

/* loaded from: classes2.dex */
public final class q implements q5.a {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f429282a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderViewPager f429283b;

    public q(FrameLayout frameLayout, FrameLayout frameLayout2, FinderPagerView finderPagerView, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, FinderViewPager finderViewPager, TextView textView) {
        this.f429282a = frameLayout;
        this.f429283b = finderViewPager;
    }

    @Override // q5.a
    public View h() {
        return this.f429282a;
    }
}
