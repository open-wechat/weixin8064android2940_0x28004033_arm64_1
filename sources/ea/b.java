package ea;

import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes12.dex */
public class b implements androidx.viewpager.widget.l {

    /* renamed from: d, reason: collision with root package name */
    public boolean f219916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TabLayout f219917e;

    public b(TabLayout tabLayout) {
        this.f219917e = tabLayout;
    }

    @Override // androidx.viewpager.widget.l
    public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
        TabLayout tabLayout = this.f219917e;
        if (tabLayout.N == viewPager) {
            tabLayout.r(aVar2, this.f219916d);
        }
    }
}
