package sj2;

import android.view.View;
import android.view.Window;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c extends po2.l {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f356796g;

    public c(f fVar) {
        this.f356796g = fVar;
    }

    @Override // po2.l, po2.a0
    public void c(Window window) {
        ViewPager viewPager;
        o.g(window, "window");
        this.f329219d = null;
        f fVar = this.f356796g;
        View rootView = fVar.getRootView();
        View viewFindViewById = rootView != null ? rootView.findViewById(R.id.nup) : null;
        if (viewFindViewById == null) {
            viewFindViewById = window.findViewById(R.id.nup);
            o.f(viewFindViewById, "findViewById(...)");
        }
        if (viewFindViewById instanceof TabLayout) {
            this.f329216a = (TabLayout) viewFindViewById;
        } else if (viewFindViewById instanceof FinderTabLayout) {
            this.f329220e = (FinderTabLayout) viewFindViewById;
        }
        View rootView2 = fVar.getRootView();
        if (rootView2 == null || (viewPager = (ViewPager) rootView2.findViewById(R.id.p16)) == null) {
            viewPager = (ViewPager) window.findViewById(R.id.p16);
        }
        this.f329218c = viewPager;
    }

    @Override // po2.a0
    public int d() {
        return R.id.f42787ld3;
    }

    @Override // po2.l, po2.a0
    public View f() {
        return null;
    }

    @Override // po2.l, po2.a0
    public int getLayoutId() {
        return R.layout.dse;
    }
}
