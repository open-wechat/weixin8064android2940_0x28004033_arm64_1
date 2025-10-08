package b72;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.plugin.finder.live.util.CommonCircleIndicator;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes9.dex */
public final class k implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12893d;

    public k(AnchorMilestoneShareView anchorMilestoneShareView) {
        this.f12893d = anchorMilestoneShareView;
    }

    public final void a(int i16) {
        ArrayList arrayList = this.f12893d.f105718q;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("postViewList");
            throw null;
        }
        View view = (View) n0.Y(arrayList, i16);
        View viewFindViewById = view != null ? view.findViewById(R.id.ci6) : null;
        if (viewFindViewById == null) {
            return;
        }
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById.findViewById(R.id.tvx);
        if (mMPAGView != null) {
            mMPAGView.setProgress(0.0d);
        }
        if (mMPAGView != null) {
            mMPAGView.n();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        a(this.f12893d.f105720s + 1);
        a(r1.f105720s - 1);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        MMPAGView mMPAGView;
        m2.j("FinderLiveAnchorMilestoneShareView", "onPageSelected " + i16, null);
        AnchorMilestoneShareView anchorMilestoneShareView = this.f12893d;
        anchorMilestoneShareView.f105720s = i16;
        CommonCircleIndicator commonCircleIndicator = anchorMilestoneShareView.f105712h;
        if (commonCircleIndicator == null) {
            kotlin.jvm.internal.o.o("circleIndicator");
            throw null;
        }
        commonCircleIndicator.a(i16);
        ArrayList arrayList = anchorMilestoneShareView.f105718q;
        if (arrayList == null) {
            kotlin.jvm.internal.o.o("postViewList");
            throw null;
        }
        View view = (View) n0.Y(arrayList, i16);
        View viewFindViewById = view != null ? view.findViewById(R.id.ci6) : null;
        if (viewFindViewById == null || (mMPAGView = (MMPAGView) viewFindViewById.findViewById(R.id.tvx)) == null) {
            return;
        }
        mMPAGView.g();
    }
}
