package po2;

import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;

/* loaded from: classes12.dex */
public class n implements androidx.viewpager.widget.l {

    /* renamed from: d, reason: collision with root package name */
    public boolean f329223d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderTabLayout f329224e;

    public n(FinderTabLayout finderTabLayout) {
        this.f329224e = finderTabLayout;
    }

    @Override // androidx.viewpager.widget.l
    public void a(ViewPager viewPager, androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2) {
        FinderTabLayout finderTabLayout = this.f329224e;
        if (finderTabLayout.N == viewPager) {
            finderTabLayout.m(aVar2, this.f329223d);
        }
    }
}
