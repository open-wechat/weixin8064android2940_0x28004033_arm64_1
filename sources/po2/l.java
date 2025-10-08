package po2;

import android.view.View;
import android.view.Window;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import com.tencent.mm.view.HardTouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public class l implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public TabLayout f329216a;

    /* renamed from: b, reason: collision with root package name */
    public HardTouchableLayout f329217b;

    /* renamed from: c, reason: collision with root package name */
    public ViewPager f329218c;

    /* renamed from: d, reason: collision with root package name */
    public View f329219d;

    /* renamed from: e, reason: collision with root package name */
    public FinderTabLayout f329220e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerView f329221f;

    @Override // po2.a0
    public FinderTabLayout a() {
        return this.f329220e;
    }

    @Override // po2.a0
    public WxRecyclerView b() {
        return this.f329221f;
    }

    @Override // po2.a0
    public void c(Window window) {
        View viewFindViewById;
        ViewPager viewPager;
        HardTouchableLayout hardTouchableLayout;
        WxRecyclerView wxRecyclerView;
        kotlin.jvm.internal.o.g(window, "window");
        View viewFindViewById2 = d() != -1 ? window.findViewById(d()) : null;
        if (viewFindViewById2 == null || (viewFindViewById = viewFindViewById2.findViewById(R.id.backBtn)) == null) {
            viewFindViewById = window.findViewById(R.id.backBtn);
        }
        this.f329219d = viewFindViewById;
        View viewFindViewById3 = viewFindViewById2 != null ? viewFindViewById2.findViewById(R.id.nup) : null;
        if (viewFindViewById3 == null) {
            viewFindViewById3 = window.findViewById(R.id.nup);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        }
        if (viewFindViewById3 instanceof TabLayout) {
            this.f329216a = (TabLayout) viewFindViewById3;
        } else if (viewFindViewById3 instanceof FinderTabLayout) {
            this.f329220e = (FinderTabLayout) viewFindViewById3;
        }
        if (viewFindViewById2 == null || (viewPager = (ViewPager) viewFindViewById2.findViewById(R.id.p16)) == null) {
            viewPager = (ViewPager) window.findViewById(R.id.p16);
        }
        this.f329218c = viewPager;
        if (viewFindViewById2 == null || (hardTouchableLayout = (HardTouchableLayout) viewFindViewById2.findViewById(R.id.nuq)) == null) {
            hardTouchableLayout = (HardTouchableLayout) window.findViewById(R.id.nuq);
        }
        this.f329217b = hardTouchableLayout;
        if (viewFindViewById2 == null || (wxRecyclerView = (WxRecyclerView) viewFindViewById2.findViewById(R.id.f41792hd3)) == null) {
            wxRecyclerView = (WxRecyclerView) window.findViewById(R.id.f41792hd3);
        }
        this.f329221f = wxRecyclerView;
    }

    @Override // po2.a0
    public ViewPager e() {
        return this.f329218c;
    }

    @Override // po2.a0
    public View f() {
        return this.f329219d;
    }

    @Override // po2.a0
    public TabLayout g() {
        return this.f329216a;
    }

    @Override // po2.a0
    public int getLayoutId() {
        return R.layout.ba7;
    }

    @Override // po2.a0
    public HardTouchableLayout h() {
        return this.f329217b;
    }
}
