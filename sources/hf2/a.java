package hf2;

import android.view.Window;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes2.dex */
public final class a extends po2.l {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f261095g;

    public a(c cVar) {
        this.f261095g = cVar;
    }

    @Override // po2.l, po2.a0
    public void c(Window window) {
        kotlin.jvm.internal.o.g(window, "window");
        super.c(window);
        c cVar = this.f261095g;
        ViewPager viewPager = (ViewPager) cVar.getRootView().findViewById(R.id.q0q);
        if (viewPager == null) {
            viewPager = (ViewPager) window.findViewById(R.id.q0q);
        }
        this.f329218c = viewPager;
        TabLayout tabLayout = (TabLayout) cVar.getRootView().findViewById(R.id.q0o);
        if (tabLayout == null) {
            tabLayout = (TabLayout) window.findViewById(R.id.q0o);
        }
        this.f329216a = tabLayout;
        HardTouchableLayout hardTouchableLayout = (HardTouchableLayout) cVar.getRootView().findViewById(R.id.q0p);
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
