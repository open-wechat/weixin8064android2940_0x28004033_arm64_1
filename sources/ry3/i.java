package ry3;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.qw;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import mt3.a1;
import nr3.z2;
import qu3.l1;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class i extends v implements mt3.i0 {
    public ViewStub A;
    public cr3.k B;
    public l1 C;
    public ViewStub D;
    public AdLivingStreamContainer E;
    public com.tencent.mm.plugin.sns.ad.widget.living.v F;
    public int G;
    public int H;
    public com.tencent.mm.plugin.sns.ui.widget.l I;

    /* renamed from: p, reason: collision with root package name */
    public final TimeLineObject f350712p;

    /* renamed from: q, reason: collision with root package name */
    public final SnsInfo f350713q;

    /* renamed from: r, reason: collision with root package name */
    public final a1 f350714r;

    /* renamed from: s, reason: collision with root package name */
    public final Activity f350715s;

    /* renamed from: t, reason: collision with root package name */
    public final int f350716t;

    /* renamed from: u, reason: collision with root package name */
    public final k4 f350717u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f350718v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f350719w;

    /* renamed from: x, reason: collision with root package name */
    public SnsTimelineVideoView f350720x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f350721y;

    /* renamed from: z, reason: collision with root package name */
    public tu3.a0 f350722z;

    public i(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var, Activity mActivity, int i16, k4 k4Var) {
        kotlin.jvm.internal.o.g(mActivity, "mActivity");
        this.f350712p = timeLineObject;
        this.f350713q = snsInfo;
        this.f350714r = a1Var;
        this.f350715s = mActivity;
        this.f350716t = i16;
        this.f350717u = k4Var;
        this.f350719w = oh5.h.a(new d(this));
    }

    public static final void l(i iVar, View view, q84 q84Var, int i16, int i17) {
        SnsInfo snsInfo;
        a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("access$fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        iVar.getClass();
        SnsMethodCalculate.markStartTimeMs("fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        if (q84Var == null || (snsInfo = iVar.f350713q) == null) {
            SnsMethodCalculate.markEndTimeMs("fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        } else if (i16 <= 0 || i17 <= 0) {
            m2.e("AdCombineGridDetailItem", "fillAdLivingView materialWidth or materialHeight less than 0", null);
            SnsMethodCalculate.markEndTimeMs("fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        } else {
            l1 l1Var = iVar.C;
            a1 a1Var2 = iVar.f350714r;
            if (l1Var != null) {
                Activity activity = iVar.f350715s;
                SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                int i18 = a1Var2 != null ? a1Var2.f306594j : 1;
                SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                a1Var = a1Var2;
                l1Var.b(activity, snsInfo, view, i18, true);
            } else {
                a1Var = a1Var2;
            }
            if (pw3.l0.Q(iVar.q()) && com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(snsInfo)) {
                ViewStub viewStub = iVar.D;
                if (viewStub != null && iVar.E == null) {
                    iVar.E = (AdLivingStreamContainer) y0.g(viewStub);
                }
                if (iVar.E == null) {
                    m2.e("AdCombineGridDetailItem", "fillAdLivingView but adLivingContainer is null", null);
                    SnsMethodCalculate.markEndTimeMs("fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                } else {
                    m2.j("AdCombineGridDetailItem", "showAdLivingStream fillAdLivingView", null);
                    tu3.a0 a0Var = iVar.f350722z;
                    if (a0Var != null) {
                        a0Var.m(tu3.l.f367055d);
                    }
                    y0.n(iVar.E, i16, i17);
                    if (iVar.F == null) {
                        iVar.F = new com.tencent.mm.plugin.sns.ad.widget.living.v(iVar.E);
                    }
                    com.tencent.mm.plugin.sns.ad.widget.living.v vVar = iVar.F;
                    if (vVar != null) {
                        SnsInfo snsInfo2 = iVar.f350713q;
                        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                        a1 a1Var3 = a1Var;
                        int i19 = a1Var3 != null ? a1Var3.f306594j : 1;
                        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                        vVar.d(snsInfo2, i19, q84Var, Integer.valueOf(i16), Integer.valueOf(i17));
                    }
                    if (snsInfo.isAdForbidAutoPlay()) {
                        tu3.a0 a0Var2 = iVar.f350722z;
                        if (a0Var2 != null) {
                            a0Var2.m(tu3.l.f367058g);
                        }
                    } else {
                        z2.f313937a.h(iVar.f350792e);
                        com.tencent.mm.plugin.sns.ad.widget.living.v vVar2 = iVar.F;
                        if (vVar2 != null) {
                            vVar2.i();
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                }
            } else {
                SnsMethodCalculate.markEndTimeMs("fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$fillAdLivingView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    public static final /* synthetic */ int m(i iVar) {
        SnsMethodCalculate.markStartTimeMs("access$getAdLivingContainerWidth$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        int i16 = iVar.G;
        SnsMethodCalculate.markEndTimeMs("access$getAdLivingContainerWidth$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        return i16;
    }

    public static final /* synthetic */ void n(i iVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$setAdLivingContainerHeight$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        iVar.H = i16;
        SnsMethodCalculate.markEndTimeMs("access$setAdLivingContainerHeight$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    public static final /* synthetic */ void o(i iVar, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$setAdLivingContainerWidth$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        iVar.G = i16;
        SnsMethodCalculate.markEndTimeMs("access$setAdLivingContainerWidth$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f350713q) && (vVar = this.F) != null) {
            vVar.b();
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    @Override // ry3.v
    public void d(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        this.f350718v = view instanceof ViewGroup ? (ViewGroup) view : null;
        this.f350794g = view2;
        SnsInfo snsInfo = this.f350713q;
        this.f350792e = snsInfo;
        TimeLineObject timeLineObject = this.f350712p;
        this.f350791d = timeLineObject;
        if ((timeLineObject != null ? timeLineObject.Id : null) != null) {
            kotlin.jvm.internal.o.d(timeLineObject != null ? timeLineObject.Id : null);
        }
        r();
        boolean zQ = pw3.l0.Q(q());
        a1 a1Var = this.f350714r;
        if (zQ) {
            SnsTimelineVideoView snsTimelineVideoView = new SnsTimelineVideoView((Context) this.f350715s, true);
            this.f350720x = snsTimelineVideoView;
            snsTimelineVideoView.u(false);
            SnsTimelineVideoView snsTimelineVideoView2 = this.f350720x;
            if (snsTimelineVideoView2 != null) {
                snsTimelineVideoView2.setVideoScaleType(k1.COVER);
            }
            SnsTimelineVideoView snsTimelineVideoView3 = this.f350720x;
            if (snsTimelineVideoView3 != null) {
                snsTimelineVideoView3.setThumbViewScaleType(ImageView.ScaleType.CENTER_CROP);
            }
            y0.n(this.f350720x, -1, -1);
            y0.o(this.f350720x, true);
            SnsMethodCalculate.markStartTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f350719w).getValue();
            SnsMethodCalculate.markEndTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            y0.b(viewGroup, this.f350720x, 0);
            SnsTimelineVideoView snsTimelineVideoView4 = this.f350720x;
            if (snsTimelineVideoView4 != null) {
                snsTimelineVideoView4.setUICallback(new a(this));
            }
            SnsTimelineVideoView snsTimelineVideoView5 = this.f350720x;
            if (snsTimelineVideoView5 != null) {
                snsTimelineVideoView5.setVideoCallback(new av3.e(this.f350792e, snsTimelineVideoView5, a1Var, 4));
            }
        }
        this.A = (ViewStub) this.f350796i.findViewById(R.id.g6y);
        this.D = (ViewStub) this.f350796i.findViewById(R.id.n4i);
        this.f350722z = new tu3.a0(this.f350718v, this.f350715s, this.f350713q, this.f350714r, this.f350716t, b.f350678d, c.f350682d, this.f350717u);
        SnsMethodCalculate.markStartTimeMs("addOnAdRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        if (a1Var != null) {
            String strV = pw3.x0.V(snsInfo);
            if (!TextUtils.isEmpty(strV) && !kotlin.jvm.internal.o.b("0", strV)) {
                a1Var.a(strV, this);
            }
        }
        SnsMethodCalculate.markEndTimeMs("addOnAdRemovedListener", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    @Override // ry3.v
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        super.g();
        com.tencent.mm.plugin.sns.ad.widget.living.u uVar = com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e;
        SnsInfo snsInfo = this.f350713q;
        if (uVar.a(snsInfo)) {
            com.tencent.mm.plugin.sns.ad.widget.living.v vVar = this.F;
            if (vVar != null) {
                vVar.g();
            }
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            return;
        }
        if (this.f350721y) {
            SnsTimelineVideoView snsTimelineVideoView = this.f350720x;
            if (snsTimelineVideoView != null) {
                snsTimelineVideoView.C();
            }
            a1 a1Var = this.f350714r;
            if (a1Var != null) {
                a1Var.s(snsInfo != null ? snsInfo.field_snsId : 0L);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    @Override // ry3.v
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        super.i();
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    @Override // ry3.v
    public void j() throws Throwable {
        String str;
        Activity activity;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        SnsInfo snsInfo = this.f350713q;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            return;
        }
        com.tencent.mm.plugin.sns.storage.i0 i0Var = snsInfo.getAdXml().adCombinedGridInfo;
        if (i0Var == null) {
            SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            return;
        }
        TimeLineObject timeLineObject = this.f350712p;
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            return;
        }
        q84 q84VarR = r();
        Integer numValueOf = q84VarR != null ? Integer.valueOf(q84VarR.f408100e) : null;
        this.f350721y = false;
        Activity activity2 = this.f350715s;
        qw qwVar = activity2 instanceof SnsCommentDetailUI ? ((SnsCommentDetailUI) activity2).f157164y2 : null;
        if (this.C == null) {
            this.C = new l1();
        }
        tu3.a0 a0Var = this.f350722z;
        if (a0Var != null) {
            activity = activity2;
            qw qwVar2 = qwVar;
            str = "refreshView";
            z16 = false;
            a0Var.l(i0Var, numValueOf, snsInfo, r(), this.f350712p, snsInfo.getLocalid(), qwVar2, this.C);
        } else {
            str = "refreshView";
            activity = activity2;
            z16 = false;
        }
        if (this.B == null) {
            this.B = new cr3.k(this.A, this.f350794g, z16);
        }
        i0Var.b();
        tu3.a0 a0Var2 = this.f350722z;
        if (a0Var2 != null) {
            a0Var2.k(i0Var, new e(this));
        }
        if (this.I == null) {
            this.I = new h(snsInfo, this, activity, this.f350718v);
        }
        com.tencent.mm.plugin.sns.ui.widget.l lVar = this.I;
        if (lVar != null) {
            lVar.f(snsInfo);
        }
        if (pw3.l0.Q(q())) {
            this.f350721y = true;
            SnsTimelineVideoView snsTimelineVideoView = this.f350720x;
            if (snsTimelineVideoView != null) {
                snsTimelineVideoView.setMute(true);
            }
            SnsTimelineVideoView snsTimelineVideoView2 = this.f350720x;
            if (snsTimelineVideoView2 != null) {
                snsTimelineVideoView2.M(r(), snsInfo.getLocalid(), timeLineObject.CreateTime);
            }
            SnsTimelineVideoView snsTimelineVideoView3 = this.f350720x;
            if (snsTimelineVideoView3 != null) {
                snsTimelineVideoView3.a();
            }
            if (snsInfo.isAdForbidAutoPlay()) {
                tu3.a0 a0Var3 = this.f350722z;
                if (a0Var3 != null) {
                    a0Var3.m(tu3.l.f367058g);
                }
            } else {
                SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f350792e)) {
                    SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                } else {
                    m2.j("AdCombineGridDetailItem", "startPlay", null);
                    SnsTimelineVideoView snsTimelineVideoView4 = this.f350720x;
                    if (snsTimelineVideoView4 != null) {
                        if (snsTimelineVideoView4.t() || snsTimelineVideoView4.c0()) {
                            m2.j("AdCombineGridDetailItem", "onlineVideo, resumePlay, hash=" + hashCode(), null);
                            snsTimelineVideoView4.H();
                        } else {
                            m2.j("AdCombineGridDetailItem", "onlineVideo, onResume, hash=" + hashCode(), null);
                            z2.f313937a.h(this.f350792e);
                            snsTimelineVideoView4.z();
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
    }

    public final Activity p() {
        SnsMethodCalculate.markStartTimeMs("getMActivity", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        SnsMethodCalculate.markEndTimeMs("getMActivity", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        return this.f350715s;
    }

    public final int q() {
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        TimeLineObject timeLineObject = this.f350712p;
        int i16 = (timeLineObject == null || (r50Var = timeLineObject.ContentObj) == null) ? 0 : r50Var.f408747e;
        SnsMethodCalculate.markEndTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        return i16;
    }

    public final q84 r() {
        SnsMethodCalculate.markStartTimeMs("getMMedia", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        q84 q84Var = null;
        TimeLineObject timeLineObject = this.f350712p;
        if ((timeLineObject != null ? timeLineObject.ContentObj : null) != null && timeLineObject.ContentObj.f408750h.size() >= 1) {
            q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
        }
        SnsMethodCalculate.markEndTimeMs("getMMedia", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        return q84Var;
    }
}
