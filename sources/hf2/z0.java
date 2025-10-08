package hf2;

import android.view.Window;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes2.dex */
public final class z0 extends po2.l {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b1 f261252g;

    public z0(b1 b1Var) {
        this.f261252g = b1Var;
    }

    @Override // po2.l, po2.a0
    public void c(Window window) {
        kotlin.jvm.internal.o.g(window, "window");
        super.c(window);
        b1 b1Var = this.f261252g;
        ViewPager viewPager = (ViewPager) b1Var.getRootView().findViewById(R.id.q0q);
        if (viewPager == null) {
            viewPager = (ViewPager) window.findViewById(R.id.q0q);
        }
        this.f329218c = viewPager;
        TabLayout tabLayout = (TabLayout) b1Var.getRootView().findViewById(R.id.q0o);
        if (tabLayout == null) {
            tabLayout = (TabLayout) window.findViewById(R.id.q0o);
        }
        this.f329216a = tabLayout;
        HardTouchableLayout hardTouchableLayout = (HardTouchableLayout) b1Var.getRootView().findViewById(R.id.q0p);
        if (hardTouchableLayout == null) {
            hardTouchableLayout = (HardTouchableLayout) window.findViewById(R.id.q0p);
        }
        this.f329217b = hardTouchableLayout;
    }

    @Override // po2.l, po2.a0
    public int getLayoutId() {
        return R.layout.dcc;
    }
}
