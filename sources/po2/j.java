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
public final class j implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public TabLayout f329205a;

    /* renamed from: b, reason: collision with root package name */
    public HardTouchableLayout f329206b;

    /* renamed from: c, reason: collision with root package name */
    public ViewPager f329207c;

    @Override // po2.a0
    public FinderTabLayout a() {
        return null;
    }

    @Override // po2.a0
    public WxRecyclerView b() {
        return null;
    }

    @Override // po2.a0
    public void c(Window window) {
        kotlin.jvm.internal.o.g(window, "window");
        this.f329205a = (TabLayout) window.findViewById(R.id.nup);
        this.f329207c = (ViewPager) window.findViewById(R.id.p16);
        this.f329206b = (HardTouchableLayout) window.findViewById(R.id.nuq);
    }

    @Override // po2.a0
    public ViewPager e() {
        return this.f329207c;
    }

    @Override // po2.a0
    public View f() {
        return null;
    }

    @Override // po2.a0
    public TabLayout g() {
        return this.f329205a;
    }

    @Override // po2.a0
    public int getLayoutId() {
        return R.layout.f44924al2;
    }

    @Override // po2.a0
    public HardTouchableLayout h() {
        return this.f329206b;
    }
}
