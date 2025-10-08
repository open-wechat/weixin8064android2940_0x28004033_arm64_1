package ry3;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.ad;
import com.tencent.mm.vfs.w6;
import mt3.a1;
import uu3.m2;
import uu3.n2;
import uu3.p4;
import uu3.v2;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class p extends v {
    public SnsTimelineVideoView A;
    public boolean B;
    public boolean C;
    public final av3.c D;
    public final n E;
    public m2 F;
    public ViewGroup G;

    /* renamed from: p */
    public final TimeLineObject f350757p;

    /* renamed from: q */
    public final SnsInfo f350758q;

    /* renamed from: r */
    public final com.tencent.mm.plugin.sns.ui.listener.i f350759r;

    /* renamed from: s */
    public final a1 f350760s;

    /* renamed from: t */
    public final Activity f350761t;

    /* renamed from: u */
    public final int f350762u;

    /* renamed from: v */
    public final k4 f350763v;

    /* renamed from: w */
    public final o55.r f350764w;

    /* renamed from: x */
    public ViewGroup f350765x;

    /* renamed from: y */
    public final oh5.g f350766y;

    /* renamed from: z */
    public final oh5.g f350767z;

    public p(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var, Activity mActivity, int i16, k4 k4Var, o55.r rVar) {
        kotlin.jvm.internal.o.g(mActivity, "mActivity");
        this.f350757p = timeLineObject;
        this.f350758q = snsInfo;
        this.f350759r = iVar;
        this.f350760s = a1Var;
        this.f350761t = mActivity;
        this.f350762u = i16;
        this.f350763v = k4Var;
        this.f350764w = rVar;
        this.f350766y = oh5.h.a(new l(this));
        this.f350767z = oh5.h.a(new m(this));
        this.D = new o(this);
        this.E = new n(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ry3.v
    public void d(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2008, 6);
        this.f350765x = view instanceof ViewGroup ? (ViewGroup) view : null;
        ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.width = -1;
        }
        if (view2 != null) {
            view2.requestLayout();
        }
        SnsInfo snsInfo = this.f350758q;
        this.f350792e = snsInfo;
        TimeLineObject timeLineObject = this.f350757p;
        this.f350791d = timeLineObject;
        if ((timeLineObject != null ? timeLineObject.Id : null) != null) {
            kotlin.jvm.internal.o.d(timeLineObject != null ? timeLineObject.Id : null);
        }
        ViewGroup viewGroup = this.G;
        Activity activity = this.f350761t;
        if (viewGroup == null) {
            this.G = (ViewGroup) ad.b(activity).inflate(R.layout.cu1, (ViewGroup) null);
        }
        int iM = m();
        oh5.g gVar = this.f350766y;
        a1 a1Var = this.f350760s;
        if (iM == 5 || m() == 15) {
            q84 q84VarO = o();
            if (q84VarO == null) {
                SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
                return;
            }
            nr3.e0.b(this.f350792e, q84VarO);
            this.C = v2.g() && bv3.p.c(this.f350792e);
            if (a1Var != null) {
                String strD = f6.d(l4.ga(), q84VarO.f408099d);
                kotlin.jvm.internal.o.f(strD, "getMediaFilePath(...)");
                String strT = pw3.x0.T(q84VarO);
                kotlin.jvm.internal.o.f(strT, "getSnsSightName(...)");
                if (w6.k(strD.concat(strT))) {
                    a1Var.D(this.f350792e.field_snsId, (int) q84VarO.R, true);
                    nr3.e0.e();
                } else {
                    a1Var.D(this.f350792e.field_snsId, (int) q84VarO.R, false);
                }
                a1Var.C(this.f350792e.field_snsId, l4.Na().v(this.f350792e) == 5, 1);
            }
            SnsTimelineVideoView snsTimelineVideoView = new SnsTimelineVideoView((Context) activity, true);
            this.A = snsTimelineVideoView;
            snsTimelineVideoView.u(false);
            SnsTimelineVideoView snsTimelineVideoView2 = this.A;
            if (snsTimelineVideoView2 != null) {
                snsTimelineVideoView2.setVideoScaleType(k1.COVER);
            }
            SnsTimelineVideoView snsTimelineVideoView3 = this.A;
            if (snsTimelineVideoView3 != null) {
                snsTimelineVideoView3.setThumbViewScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            y0.n(this.A, -1, -1);
            y0.o(this.A, true);
            SnsMethodCalculate.markStartTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
            ViewGroup viewGroup2 = (ViewGroup) ((oh5.n) gVar).getValue();
            SnsMethodCalculate.markEndTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
            y0.b(viewGroup2, this.A, 0);
            SnsTimelineVideoView snsTimelineVideoView4 = this.A;
            if (snsTimelineVideoView4 != null) {
                snsTimelineVideoView4.setUICallback(new j(this));
            }
            SnsTimelineVideoView snsTimelineVideoView5 = this.A;
            if (snsTimelineVideoView5 != null) {
                av3.e eVar = new av3.e(this.f350792e, snsTimelineVideoView5, a1Var, 4);
                SnsMethodCalculate.markStartTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
                boolean z16 = this.C;
                SnsMethodCalculate.markEndTimeMs("hasEndCover", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
                if (z16) {
                    SnsMethodCalculate.markStartTimeMs("setVideoCallbackHelper", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
                    eVar.f9650f = this.E;
                    SnsMethodCalculate.markEndTimeMs("setVideoCallbackHelper", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
                    av3.c cVar = this.D;
                    SnsMethodCalculate.markStartTimeMs("setVideoCallbackListener", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
                    eVar.f9649e = cVar;
                    SnsMethodCalculate.markEndTimeMs("setVideoCallbackListener", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineAdVideoCallback");
                }
                snsTimelineVideoView5.setVideoCallback(eVar);
            }
        }
        f9 f9Var = new f9();
        this.f350795h = f9Var;
        f9Var.f158537h = this.G;
        f9Var.f158538i = p();
        f9 f9Var2 = this.f350795h;
        String localid = snsInfo != null ? snsInfo.getLocalid() : null;
        if (localid == null) {
            localid = "";
        }
        f9Var2.a(timeLineObject, 0, localid, snsInfo != null ? snsInfo.isAd() : false);
        if (this.F == null) {
            int iJ = p4.f375976a.j(activity);
            androidx.lifecycle.y yVar = activity instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) activity : null;
            View itemRootView = this.f350796i;
            int i16 = this.f350762u;
            if (a1Var == null) {
                SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
                return;
            }
            k kVar = new k(this);
            k4 k4Var = this.f350763v;
            kotlin.jvm.internal.o.f(itemRootView, "itemRootView");
            int iF = iJ - (is4.a.f(activity, R.dimen.i_) * 2);
            Activity activity2 = this.f350761t;
            ViewGroup viewGroup3 = this.f350765x;
            if (viewGroup3 == null) {
                SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
                return;
            }
            ViewGroup viewGroup4 = this.G;
            if (viewGroup4 == null) {
                SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
            ViewGroup viewGroup5 = (ViewGroup) ((oh5.n) gVar).getValue();
            SnsMethodCalculate.markEndTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
            if (viewGroup5 == null) {
                SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
                return;
            }
            this.F = new m2("DynamicViewDetail", yVar, itemRootView, i16, a1Var, kVar, k4Var, new n2(itemRootView, iF, activity2, viewGroup3, viewGroup4, viewGroup5, this, this.f350759r, this.f350764w, -1));
        }
        m2 m2Var = this.F;
        if (m2Var != null) {
            boolean z17 = this.f350799o;
            SnsMethodCalculate.markStartTimeMs("setInLargeWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            m2Var.B = z17;
            SnsMethodCalculate.markEndTimeMs("setInLargeWindow", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        }
        m2 m2Var2 = this.F;
        if (m2Var2 != null) {
            m2Var2.f(snsInfo);
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
    }

    @Override // ry3.v
    public void g() {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVarP;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        super.g();
        com.tencent.mm.sdk.platformtools.m2.j("AdDynamicViewDetailItem", "onPause", null);
        if (this.F != null) {
            SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        }
        com.tencent.mm.plugin.sns.ad.widget.living.u uVar = com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e;
        SnsInfo snsInfo = this.f350758q;
        if (uVar.a(snsInfo)) {
            com.tencent.mm.sdk.platformtools.m2.j("AdDynamicViewDetailItem", "pause pausePlayerStream", null);
            m2 m2Var = this.F;
            if (m2Var != null && (vVarP = m2Var.P()) != null) {
                vVarP.g();
            }
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
            return;
        }
        if (this.B) {
            com.tencent.mm.sdk.platformtools.m2.j("AdDynamicViewDetailItem", "pausePlay", null);
            SnsTimelineVideoView snsTimelineVideoView = this.A;
            if (snsTimelineVideoView != null) {
                snsTimelineVideoView.C();
            }
            a1 a1Var = this.f350760s;
            if (a1Var != null) {
                a1Var.s(snsInfo != null ? snsInfo.field_snsId : 0L);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
    }

    @Override // ry3.v
    public void i() {
        m2 m2Var;
        com.tencent.mm.plugin.sns.ad.widget.living.v vVarP;
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        super.i();
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f350758q) && (m2Var = this.F) != null && (vVarP = m2Var.P()) != null) {
            vVarP.f();
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0042  */
    @Override // ry3.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ry3.p.j():void");
    }

    public final m2 l() {
        SnsMethodCalculate.markStartTimeMs("getMAdComponent", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        m2 m2Var = this.F;
        SnsMethodCalculate.markEndTimeMs("getMAdComponent", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        return m2Var;
    }

    public final int m() {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        TimeLineObject timeLineObject = this.f350757p;
        int i16 = (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null) ? 0 : r50Var.f408747e;
        SnsMethodCalculate.markEndTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        return i16;
    }

    public final ViewGroup n() {
        SnsMethodCalculate.markStartTimeMs("getMMainContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        ViewGroup viewGroup = this.G;
        SnsMethodCalculate.markEndTimeMs("getMMainContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        return viewGroup;
    }

    public final q84 o() {
        SnsMethodCalculate.markStartTimeMs("getMMedia", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        q84 q84Var = null;
        TimeLineObject timeLineObject = this.f350757p;
        if ((timeLineObject != null ? timeLineObject.ContentObj : null) != null && timeLineObject.ContentObj.f408750h.size() >= 1) {
            q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
        }
        SnsMethodCalculate.markEndTimeMs("getMMedia", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        return q84Var;
    }

    public final ImageView p() {
        SnsMethodCalculate.markStartTimeMs("getMVideoStatusIV", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        ImageView imageView = (ImageView) ((oh5.n) this.f350767z).getValue();
        SnsMethodCalculate.markEndTimeMs("getMVideoStatusIV", "com.tencent.mm.plugin.sns.ui.detail.item.AdDynamicViewDetailItem");
        return imageView;
    }
}
