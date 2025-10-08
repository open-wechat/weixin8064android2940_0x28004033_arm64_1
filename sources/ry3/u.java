package ry3;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import mt3.a1;
import nr3.z2;
import qu3.l1;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class u extends v implements mt3.i0 {
    public ViewStub A;
    public cr3.k B;
    public final TextView C;
    public View E;
    public CommonShakeLogic F;

    /* renamed from: p, reason: collision with root package name */
    public Context f350779p;

    /* renamed from: q, reason: collision with root package name */
    public final a1 f350780q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f350781r;

    /* renamed from: s, reason: collision with root package name */
    public SnsTimelineVideoView f350782s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f350783t;

    /* renamed from: u, reason: collision with root package name */
    public l1 f350784u;

    /* renamed from: v, reason: collision with root package name */
    public int f350785v;

    /* renamed from: w, reason: collision with root package name */
    public int f350786w;

    /* renamed from: x, reason: collision with root package name */
    public ViewStub f350787x;

    /* renamed from: y, reason: collision with root package name */
    public AdLivingStreamContainer f350788y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.ad.widget.living.v f350789z;
    public final Handler D = new Handler(Looper.getMainLooper());
    public final boolean G = CommonShakeLogic.e();

    public u(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var, TextView textView) {
        this.f350791d = timeLineObject;
        this.f350792e = snsInfo;
        this.f350798n = iVar;
        this.f350780q = a1Var;
        snsInfo.getLocalid();
        this.C = textView;
    }

    public static /* synthetic */ SnsTimelineVideoView l(u uVar) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        SnsTimelineVideoView snsTimelineVideoView = uVar.f350782s;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        return snsTimelineVideoView;
    }

    @Override // mt3.i0
    public void c(String str) {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f350792e) && (vVar = this.f350789z) != null) {
            vVar.b();
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0309  */
    @Override // ry3.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.view.View r21, android.view.View r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ry3.u.d(android.view.View, android.view.View):void");
    }

    @Override // ry3.v
    public void g() {
        boolean zA;
        SnsInfo snsInfo;
        SnsTimelineVideoView snsTimelineVideoView;
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        try {
            zA = com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f350792e);
            m2.j("MicroMsg.AdNormalSightDetailItem", "onPause, isAdUseOnlineVideoView=" + this.f350781r + ", isAdLivingStream=" + zA, null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.AdNormalSightDetailItem", "onPause, exp=" + th6.toString(), null);
        }
        if (zA) {
            this.f350789z.g();
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
            return;
        }
        if (this.f350781r && (snsTimelineVideoView = this.f350782s) != null) {
            snsTimelineVideoView.C();
        }
        a1 a1Var = this.f350780q;
        if (a1Var != null && (snsInfo = this.f350792e) != null) {
            a1Var.s(snsInfo.field_snsId);
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
    }

    @Override // ry3.v
    public void h() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        CommonShakeLogic commonShakeLogic = this.F;
        if (commonShakeLogic != null) {
            commonShakeLogic.d2();
        }
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
    }

    @Override // ry3.v
    public void j() {
        l1 l1Var;
        SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        this.f350792e = g1.a(this.f350792e.getSnsId());
        m2.j("MicroMsg.AdNormalSightDetailItem", "refreshView, hash=" + hashCode(), null);
        r50 r50Var = this.f350791d.ContentObj;
        q84 q84Var = (r50Var == null || r50Var.f408750h.size() < 1) ? null : (q84) this.f350791d.ContentObj.f408750h.get(0);
        if (q84Var != null) {
            or3.a.g(q84Var);
            if (this.f350781r) {
                nr3.e0.b(this.f350792e, q84Var);
            }
        }
        r50 r50Var2 = this.f350791d.ContentObj;
        if (r50Var2 != null && r50Var2.f408750h.size() >= 1) {
            if (com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f350792e)) {
                l1 l1Var2 = this.f350784u;
                if (l1Var2 != null) {
                    l1Var2.a(this.f350779p, this.f350792e, this.f350793f, m());
                }
                SnsInfo snsInfo = this.f350792e;
                SnsMethodCalculate.markStartTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
                if (this.f350788y == null) {
                    SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
                } else {
                    this.f350795h.f158538i.setVisibility(8);
                    this.f350795h.f158539j.setVisibility(8);
                    this.f350783t.setVisibility(8);
                    if (this.f350789z == null) {
                        this.f350789z = new com.tencent.mm.plugin.sns.ad.widget.living.v(this.f350788y);
                    }
                    this.f350789z.d(snsInfo, ((SnsCommentDetailUI) this.f350779p).s7(), q84Var, Integer.valueOf(this.f350785v), Integer.valueOf(this.f350786w));
                    SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
                }
                SnsInfo snsInfo2 = this.f350792e;
                if (snsInfo2 != null && !snsInfo2.isAdForbidAutoPlay()) {
                    z2.f313937a.h(this.f350792e);
                    this.f350789z.i();
                }
            } else {
                if (l4.Na().D(q84Var)) {
                    if (l4.Na().F(q84Var)) {
                        this.f350795h.f158538i.setVisibility(0);
                        this.f350795h.f158539j.setVisibility(8);
                        this.f350795h.f158538i.setImageDrawable(is4.a.i(this.f350779p, R.raw.shortvideo_play_btn));
                    } else if (l4.Na().B(q84Var)) {
                        this.f350795h.f158538i.setVisibility(8);
                        this.f350795h.f158539j.setVisibility(8);
                    } else if (!this.f350792e.isAd() || l4.Na().v(this.f350792e) > 5) {
                        l4.Na().X(q84Var);
                        this.f350795h.f158538i.setVisibility(0);
                        this.f350795h.f158539j.setVisibility(8);
                        this.f350795h.f158538i.setImageDrawable(is4.a.i(this.f350779p, R.raw.shortvideo_play_btn));
                    } else {
                        this.f350795h.f158538i.setVisibility(8);
                        this.f350795h.f158539j.setVisibility(8);
                    }
                } else if (l4.Na().C(q84Var)) {
                    this.f350795h.f158538i.setVisibility(8);
                    this.f350795h.f158539j.setVisibility(0);
                    this.f350795h.f158539j.a();
                } else if (this.f350792e.isAd() && l4.Na().v(this.f350792e) == 5) {
                    l4.Na().W(q84Var);
                    this.f350795h.f158538i.setVisibility(8);
                    this.f350795h.f158539j.setVisibility(0);
                    this.f350795h.f158539j.a();
                } else {
                    l4.Na().X(q84Var);
                    this.f350795h.f158538i.setVisibility(0);
                    this.f350795h.f158539j.setVisibility(8);
                    this.f350795h.f158538i.setImageDrawable(is4.a.i(this.f350779p, R.raw.shortvideo_play_btn));
                }
                boolean z16 = this.f350781r;
                a1 a1Var = this.f350780q;
                if (z16) {
                    if (this.f350782s == null) {
                        y0.c(this.f350783t);
                        SnsTimelineVideoView snsTimelineVideoView = new SnsTimelineVideoView(this.f350779p, true);
                        this.f350782s = snsTimelineVideoView;
                        snsTimelineVideoView.u(false);
                        this.f350782s.setVideoScaleType(k1.COVER);
                        this.f350782s.setThumbViewScaleType(ImageView.ScaleType.CENTER_CROP);
                        y0.n(this.f350782s, -1, -1);
                        y0.o(this.f350782s, true);
                        y0.b(this.f350783t, this.f350782s, 0);
                        this.f350782s.setUICallback(new q(this));
                        SnsTimelineVideoView snsTimelineVideoView2 = this.f350782s;
                        snsTimelineVideoView2.setVideoCallback(new av3.e(this.f350792e, snsTimelineVideoView2, a1Var, 1));
                        m2.j("MicroMsg.AdNormalSightDetailItem", "refreshView, new OnLineVideoView, hash=" + this.f350782s.hashCode() + ", innerType=" + this.f350782s.getInnerVideoView(), null);
                    } else {
                        m2.j("MicroMsg.AdNormalSightDetailItem", "refreshView, OnLineVideoView.hash=" + this.f350782s.hashCode() + ", hasErr=" + this.f350782s.r(), null);
                    }
                    this.f350782s.setMute(true);
                    this.f350782s.M(q84Var, this.f350792e.getLocalid(), this.f350792e.getTimeLine().CreateTime);
                    this.f350782s.a();
                    Handler handler = this.D;
                    handler.removeCallbacksAndMessages(null);
                    handler.postDelayed(new r(this), 250L);
                    y0.o(this.f350795h.f158539j, false);
                    if (this.f350782s.r()) {
                        m2.e("MicroMsg.AdNormalSightDetailItem", "play video error " + q84Var.f408099d + " " + q84Var.f408102g + " " + q84Var.f408104i, null);
                        l4.Na().X(q84Var);
                        y0.o(this.f350795h.f158538i, true);
                        y0.o(this.f350795h.f158539j, false);
                        this.f350795h.f158538i.setImageDrawable(is4.a.i(this.f350779p, R.raw.shortvideo_play_btn));
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1910, 1);
                    }
                }
                if (a1Var != null) {
                    if (w6.k(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.T(q84Var))) {
                        a1Var.D(this.f350792e.field_snsId, (int) q84Var.R, true);
                        nr3.e0.e();
                    } else {
                        a1Var.D(this.f350792e.field_snsId, (int) q84Var.R, false);
                    }
                    a1Var.C(this.f350792e.field_snsId, l4.Na().v(this.f350792e) == 5, 1);
                }
            }
        }
        if (!com.tencent.mm.plugin.sns.ad.widget.living.v.a(this.f350792e) && (l1Var = this.f350784u) != null) {
            l1Var.a(this.f350779p, this.f350792e, this.f350793f, m());
        }
        if (this.B == null) {
            this.B = new cr3.k(this.A, this.f350794g, false);
        }
        this.B.g(this.f350779p, this.f350792e, this.f350785v);
        int i16 = this.f350785v;
        SnsMethodCalculate.markStartTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        try {
            if (this.G && CommonShakeLogic.d(this.f350792e)) {
                if (this.F == null) {
                    n();
                }
                CommonShakeLogic commonShakeLogic = this.F;
                if (commonShakeLogic != null) {
                    SnsInfo snsInfo3 = this.f350792e;
                    commonShakeLogic.j(snsInfo3, snsInfo3.getAdInfo().commonShakeInfo, 0, i16);
                }
            } else {
                CommonShakeLogic commonShakeLogic2 = this.F;
                if (commonShakeLogic2 != null) {
                    commonShakeLogic2.j(this.f350792e, null, 0, i16);
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.AdNormalSightDetailItem", "refreshCommonShakeView, exp=" + e16, null);
            pw3.p.c("refreshCommonShakeView, normalSightDetail", e16);
        }
        SnsMethodCalculate.markEndTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        SnsInfo snsInfo4 = this.f350792e;
        if ((snsInfo4 != null && bv3.p.b(150432, snsInfo4.getAdInfo())) || bv3.p.a(this.f350792e)) {
            this.C.setOnClickListener(new s(this));
        }
        SnsInfo snsInfo5 = this.f350792e;
        if (snsInfo5 != null && snsInfo5.isAdForbidAutoPlay()) {
            o();
        }
        SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
    }

    public final int m() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        a1 a1Var = this.f350780q;
        if (a1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
            return 1;
        }
        int i16 = a1Var.f306594j;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        return i16;
    }

    public final void n() {
        SnsMethodCalculate.markStartTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        FrameLayout frameLayout = (FrameLayout) this.f350793f.findViewById(R.id.qgn);
        View view = this.f350793f;
        Context context = this.f350779p;
        if (context == null || frameLayout == null || view == null) {
            m2.e("MicroMsg.AdNormalSightDetailItem", "initCommonShakeLogic, clickView==null", null);
        } else {
            this.F = new CommonShakeLogic(context, frameLayout, view, 1, new t(this));
        }
        SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
    }

    public final void o() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
        m2.j("MicroMsg.AdNormalSightDetailItem", "showPlayBtn", null);
        View view = this.E;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/AdNormalSightDetailItem", "showPlayBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/detail/item/AdNormalSightDetailItem", "showPlayBtn", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.detail.item.AdNormalSightDetailItem");
    }
}
