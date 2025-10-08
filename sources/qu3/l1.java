package qu3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.living.FinderLivingAnimWrapper;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class l1 {

    /* renamed from: a */
    public ViewGroup f340334a;

    /* renamed from: b */
    public com.tencent.mm.plugin.sns.ad.widget.living.j0 f340335b;

    /* renamed from: c */
    public FinderLivingAnimWrapper f340336c;

    static {
        new k1(null);
    }

    public final void a(Context context, SnsInfo snsInfo, View view, int i16) {
        SnsMethodCalculate.markStartTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
        b(context, snsInfo, view, i16, false);
        SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
    }

    public final void b(Context context, SnsInfo snsInfo, View view, int i16, boolean z16) {
        boolean z17;
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
            return;
        }
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
            return;
        }
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper$Companion");
        ADXml adXml = snsInfo.getAdXml();
        if ((adXml != null ? adXml.adLiveInfo : null) == null) {
            SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper$Companion");
            z17 = false;
        } else {
            SnsMethodCalculate.markEndTimeMs("shouldShowLivingView", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper$Companion");
            z17 = true;
        }
        if (z17) {
            TimeLineObject timeLine = snsInfo.getTimeLine();
            kotlin.jvm.internal.o.f(timeLine, "getTimeLine(...)");
            if (this.f340334a == null && (viewStub = (ViewStub) view.findViewById(R.id.ke)) != null) {
                View viewG = bv3.y0.g(viewStub);
                this.f340334a = viewG instanceof ViewGroup ? (ViewGroup) viewG : null;
            }
            if (this.f340334a == null) {
                m2.e("SnsAdLivingStatusHelper", "livingStatusLayout is null, maybe inflateViewStub error", null);
                SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
                return;
            }
            d(context, snsInfo, timeLine, i16, view, z16);
        } else {
            ViewGroup viewGroup = this.f340334a;
            if (viewGroup != null) {
                bv3.y0.o(viewGroup, false);
            }
            FinderLivingAnimWrapper finderLivingAnimWrapper = this.f340336c;
            if (finderLivingAnimWrapper != null) {
                bv3.y0.o(finderLivingAnimWrapper, false);
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillLivingViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
    }

    public final void c(Context context, SnsInfo snsInfo, View view, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("fillLivingViewInfoForPhotoAd", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("fillLivingViewInfoForPhotoAd", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
            return;
        }
        if (snsInfo.isAd() && i17 == 2) {
            b(context, snsInfo, view, i16, false);
            SnsMethodCalculate.markEndTimeMs("fillLivingViewInfoForPhotoAd", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
            return;
        }
        ViewGroup viewGroup = this.f340334a;
        if (viewGroup != null) {
            bv3.y0.o(viewGroup, false);
        }
        FinderLivingAnimWrapper finderLivingAnimWrapper = this.f340336c;
        if (finderLivingAnimWrapper != null) {
            bv3.y0.o(finderLivingAnimWrapper, false);
        }
        SnsMethodCalculate.markEndTimeMs("fillLivingViewInfoForPhotoAd", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
    }

    public final void d(Context context, SnsInfo snsInfo, TimeLineObject timeLineObject, int i16, View view, boolean z16) {
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("handleLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
        if (this.f340335b == null) {
            this.f340335b = new com.tencent.mm.plugin.sns.ad.widget.living.j0(this.f340334a, null, null);
        }
        if (this.f340335b != null) {
            uq3.q0 q0Var = snsInfo.getAdXml().adLiveInfo;
            int iC = com.tencent.mm.plugin.sns.ad.widget.living.i0.c(timeLineObject.Id, q0Var.f375003a);
            com.tencent.mm.plugin.sns.ad.widget.living.j0 j0Var = this.f340335b;
            if (j0Var != null) {
                j0Var.g(timeLineObject.Id, q0Var);
            }
            com.tencent.mm.plugin.sns.ad.widget.living.j0 j0Var2 = this.f340335b;
            if (j0Var2 != null) {
                j0Var2.h(iC);
            }
            m2.j("SnsAdLivingStatusHelper", "snsId is " + timeLineObject.Id + ", current living status is " + iC + ", liveInfo finderUsername is " + q0Var.f375005c + ", liveInfo id is " + q0Var.f375006d, null);
            com.tencent.mm.plugin.sns.ad.widget.living.i0.a(timeLineObject.Id, this.f340335b);
            if (!com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(snsInfo)) {
                iu3.g.e().c(i16, snsInfo);
            }
            if (z16) {
                if (view == null) {
                    SnsMethodCalculate.markEndTimeMs("handleLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
                    return;
                }
                boolean zF = com.tencent.mm.plugin.sns.ad.widget.living.j0.f(iC);
                String str = timeLineObject.Id;
                SnsMethodCalculate.markStartTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
                if (context == null || str == null) {
                    SnsMethodCalculate.markEndTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
                } else {
                    if (FinderLivingAnimWrapper.e(q0Var, zF)) {
                        if (this.f340336c == null && (viewStub = (ViewStub) view.findViewById(R.id.k6)) != null) {
                            View viewG = bv3.y0.g(viewStub);
                            this.f340336c = viewG instanceof FinderLivingAnimWrapper ? (FinderLivingAnimWrapper) viewG : null;
                        }
                        int iB = is4.a.b(context, 60);
                        int iB2 = is4.a.b(context, 35);
                        FinderLivingAnimWrapper finderLivingAnimWrapper = this.f340336c;
                        if (finderLivingAnimWrapper != null) {
                            finderLivingAnimWrapper.d(q0Var, str, iB, iB2);
                        }
                        FinderLivingAnimWrapper finderLivingAnimWrapper2 = this.f340336c;
                        if (finderLivingAnimWrapper2 != null) {
                            finderLivingAnimWrapper2.setVisibility(0);
                        }
                    } else {
                        FinderLivingAnimWrapper finderLivingAnimWrapper3 = this.f340336c;
                        if (finderLivingAnimWrapper3 != null) {
                            finderLivingAnimWrapper3.setVisibility(8);
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("checkShowLivingAnim", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleLivingStatusController", "com.tencent.mm.plugin.sns.ad.timeline.helper.SnsAdLivingStatusHelper");
    }
}
