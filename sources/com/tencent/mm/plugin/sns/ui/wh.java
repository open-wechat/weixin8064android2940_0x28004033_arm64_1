package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMViewPager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import wq4.q84;

/* loaded from: classes4.dex */
public class wh implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public int f160912d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfoFlip f160913e;

    public wh(SnsInfoFlip snsInfoFlip) {
        this.f160913e = snsInfoFlip;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        SnsMethodCalculate.markStartTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$6");
        SnsInfoFlip snsInfoFlip = this.f160913e;
        if (SnsInfoFlip.N(snsInfoFlip) != null) {
            ((SnsGalleryUI) SnsInfoFlip.N(snsInfoFlip)).getClass();
            SnsMethodCalculate.markStartTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            SnsMethodCalculate.markEndTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        SnsMethodCalculate.markEndTimeMs("onPageScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$6");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$6");
        SnsInfoFlip snsInfoFlip = this.f160913e;
        if (SnsInfoFlip.N(snsInfoFlip) != null) {
            ((SnsGalleryUI) SnsInfoFlip.N(snsInfoFlip)).getClass();
            SnsMethodCalculate.markStartTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            SnsMethodCalculate.markEndTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        if (i17 == 0 && this.f160912d != i16) {
            this.f160912d = i16;
            SnsTimelineImgBottomBar imgBottomBarView = snsInfoFlip.getImgBottomBarView();
            if (imgBottomBarView != null) {
                SnsMethodCalculate.markStartTimeMs("isCircleToSearchTagVisible", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
                boolean z16 = imgBottomBarView.f157745e.getVisibility() == 0;
                SnsMethodCalculate.markEndTimeMs("isCircleToSearchTagVisible", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
                if (z16) {
                    ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(2, 1, tb0.o0.f362981d);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPageScrolled", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$6");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$6");
        SnsInfoFlip snsInfoFlip = this.f160913e;
        if (SnsInfoFlip.J(snsInfoFlip) != null) {
            if (SnsInfoFlip.O(snsInfoFlip) && SnsInfoFlip.J(snsInfoFlip).getCount() > 1) {
                SnsInfoFlip.z(snsInfoFlip).setVisibility(0);
                SnsInfoFlip.z(snsInfoFlip).setPage(i16);
            }
            q84 q84Var = SnsInfoFlip.J(snsInfoFlip).l(i16).f406016d;
            String str = SnsInfoFlip.J(snsInfoFlip).l(i16).f406017e;
            di diVarJ = SnsInfoFlip.J(snsInfoFlip);
            diVarJ.getClass();
            SnsMethodCalculate.markStartTimeMs("onSelect", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            for (Map.Entry entry : ((HashMap) diVarJ.f158382o).entrySet()) {
                String str2 = (String) entry.getKey();
                View view = (View) ((WeakReference) entry.getValue()).get();
                if ((view instanceof FlexibleVideoView) && !str2.equals(str)) {
                    ((FlexibleVideoView) view).k(false);
                }
            }
            SnsMethodCalculate.markEndTimeMs("onSelect", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$SnsGalleryAdapter");
            SnsInfoFlip.J(snsInfoFlip).p(i16);
            int i17 = this.f160912d;
            SnsMethodCalculate.markStartTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            snsInfoFlip.f0(i17);
            SnsMethodCalculate.markEndTimeMs("access$1100", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            SnsMethodCalculate.markStartTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            snsInfoFlip.W(q84Var, i16, str);
            SnsMethodCalculate.markEndTimeMs("access$1200", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            if (q84Var.X == null) {
                tw4.f0 f0VarC = SnsInfoFlip.J(snsInfoFlip).c(i16, true);
                if (f0VarC == null) {
                    f0VarC = SnsInfoFlip.J(snsInfoFlip).f(i16, true);
                }
                SnsInfoFlip.B(snsInfoFlip, f0VarC);
                if (SnsInfoFlip.A(snsInfoFlip) != null) {
                    SnsInfoFlip.A(snsInfoFlip).e(SnsInfoFlip.C(snsInfoFlip));
                }
                snsInfoFlip.g0(f0VarC, i16);
                if (f0VarC != null) {
                    f0VarC.i();
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            Context context = snsInfoFlip.V;
            SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
            if (context instanceof SnsBrowseUI) {
                SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                Context context2 = snsInfoFlip.V;
                SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip");
                SnsBrowseUI snsBrowseUI = (SnsBrowseUI) context2;
                snsBrowseUI.getClass();
                SnsMethodCalculate.markStartTimeMs("runDragAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
                MMViewPager gallery = snsBrowseUI.f157061p.getGallery();
                gallery.setGalleryScaleListener(new ye(snsBrowseUI, gallery));
                SnsMethodCalculate.markEndTimeMs("runDragAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            }
            if (snsInfoFlip.S(q84Var)) {
                FlexibleLivePhotoView flexibleLivePhotoView = (FlexibleLivePhotoView) snsInfoFlip.P(i16).first;
                if (flexibleLivePhotoView != null) {
                    SnsInfoFlip.B(snsInfoFlip, flexibleLivePhotoView.getThumbImageView());
                    SnsInfoFlip.A(snsInfoFlip).e(SnsInfoFlip.C(snsInfoFlip));
                    SnsInfoFlip.A(snsInfoFlip).i();
                    snsInfoFlip.g0(SnsInfoFlip.A(snsInfoFlip), i16);
                    SnsMethodCalculate.markStartTimeMs("updateWhenScrollSelect", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                    flexibleLivePhotoView.m("updateWhenScrollSelect");
                    tz3.f fVar = flexibleLivePhotoView.f159295w;
                    if (fVar == tz3.f.f368340d || fVar == tz3.f.f368342f) {
                        flexibleLivePhotoView.p();
                    } else {
                        FlexibleLivePhotoView.q(flexibleLivePhotoView, flexibleLivePhotoView.f159298z, flexibleLivePhotoView.A, false, null, 8, null);
                        FlexibleVideoView flexibleVideoView = flexibleLivePhotoView.f159282g;
                        flexibleVideoView.getClass();
                        SnsMethodCalculate.markStartTimeMs("triggerDownload", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                        flexibleVideoView.j("triggerDownload");
                        flexibleVideoView.f159319o.e();
                        SnsMethodCalculate.markEndTimeMs("triggerDownload", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView");
                    }
                    SnsMethodCalculate.markEndTimeMs("updateWhenScrollSelect", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
                }
            } else {
                SnsInfoFlip.J(snsInfoFlip).s(i16, -1, q84Var.f408099d, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPageSelected", "com.tencent.mm.plugin.sns.ui.SnsInfoFlip$6");
    }
}
