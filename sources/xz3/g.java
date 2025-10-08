package xz3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.y;
import bv3.y0;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AdGestureFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView;
import com.tencent.mm.plugin.sns.ui.widget.l;
import com.tencent.mm.repairer.config.ad.RepairerConfigAdGestureShowSamplePoints;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.jvm.internal.o;
import mt3.a1;
import nr3.p5;
import oh5.n;
import pw3.p;
import pw3.x0;
import uq3.j0;
import uq3.k0;
import v55.c1;

/* loaded from: classes4.dex */
public abstract class g extends l {
    public final zv3.a A;
    public final au3.l B;

    /* renamed from: o, reason: collision with root package name */
    public final View f428524o;

    /* renamed from: p, reason: collision with root package name */
    public final vu3.d f428525p;

    /* renamed from: q, reason: collision with root package name */
    public final a1 f428526q;

    /* renamed from: r, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.listener.i f428527r;

    /* renamed from: s, reason: collision with root package name */
    public final int f428528s;

    /* renamed from: t, reason: collision with root package name */
    public zv3.g f428529t;

    /* renamed from: u, reason: collision with root package name */
    public FrameLayout f428530u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f428531v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f428532w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f428533x;

    /* renamed from: y, reason: collision with root package name */
    public AdGestureFrameLayout f428534y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f428535z;

    public g(String str, y yVar, View view, vu3.d dVar, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, int i16) {
        super(str, yVar, view);
        this.f428524o = view;
        this.f428525p = dVar;
        this.f428526q = a1Var;
        this.f428527r = iVar;
        this.f428528s = i16;
        this.f428531v = oh5.h.a(a.f428515d);
        this.f428532w = oh5.h.a(c.f428517d);
        this.f428533x = oh5.h.a(new f(this));
        this.A = new b(this);
        this.B = new e(this);
    }

    public static final Rect x(g gVar) {
        SnsMethodCalculate.markStartTimeMs("access$getAnimDisplayRect", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        gVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAnimDisplayRect", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        Rect rect = (Rect) ((n) gVar.f428531v).getValue();
        SnsMethodCalculate.markEndTimeMs("getAnimDisplayRect", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        SnsMethodCalculate.markEndTimeMs("access$getAnimDisplayRect", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        return rect;
    }

    public static final Point y(g gVar) {
        SnsMethodCalculate.markStartTimeMs("access$getCoordOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        gVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getCoordOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        Point point = (Point) ((n) gVar.f428532w).getValue();
        SnsMethodCalculate.markEndTimeMs("getCoordOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        SnsMethodCalculate.markEndTimeMs("access$getCoordOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        return point;
    }

    public final vu3.d A() {
        SnsMethodCalculate.markStartTimeMs("getViewHolder", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        SnsMethodCalculate.markEndTimeMs("getViewHolder", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        return this.f428525p;
    }

    public final void B(SnsInfo snsInfo, long j16) {
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView;
        View view;
        SnsMethodCalculate.markStartTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        View view2 = this.f428524o;
        Context context = view2 != null ? view2.getContext() : null;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            return;
        }
        if (snsInfo == null || !snsInfo.isBreakFrameGestureAd()) {
            m2.j(j(), "onPlayProgress, is not breakFrameGestureAd", null);
            SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            return;
        }
        com.tencent.mm.plugin.sns.storage.n nVar = snsInfo.getAdXml().adFullCardInfo;
        k0 k0Var = nVar != null ? nVar.f156333g : null;
        if (k0Var == null) {
            SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            return;
        }
        if (k0Var.f374965a <= j16 && j16 <= k0Var.f374966b) {
            m2.j(j(), "onPlayProgress, milliseconds is " + j16 + ", enable", null);
            SnsMethodCalculate.markStartTimeMs("enableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            AdGestureFrameLayout adGestureFrameLayout = this.f428534y;
            if ((adGestureFrameLayout != null ? adGestureFrameLayout.getGestureListener() : null) == null) {
                AdGestureFrameLayout adGestureFrameLayout2 = this.f428534y;
                if (adGestureFrameLayout2 != null) {
                    adGestureFrameLayout2.a();
                }
                AdGestureFrameLayout adGestureFrameLayout3 = this.f428534y;
                if (adGestureFrameLayout3 != null) {
                    adGestureFrameLayout3.setVisibility(0);
                }
                AdGestureFrameLayout adGestureFrameLayout4 = this.f428534y;
                if (adGestureFrameLayout4 != null) {
                    adGestureFrameLayout4.setOnGestureListener(new d(this, snsInfo, k0Var, context));
                }
            }
            SnsMethodCalculate.markEndTimeMs("enableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        } else {
            m2.j(j(), "onPlayProgress, milliseconds is " + j16 + ", disable", null);
            z();
        }
        if (c1.f378898a.g(new RepairerConfigAdGestureShowSamplePoints()) == 1) {
            SnsMethodCalculate.markStartTimeMs("setDebugView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            vu3.d dVar = this.f428525p;
            if (dVar == null || (snsAdBreakFrameVideoView = dVar.f386226q) == null || (view = dVar.f386235z) == null) {
                SnsMethodCalculate.markEndTimeMs("setDebugView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            } else {
                float fH = p5.h(k0Var, view.getHeight());
                List listG = p5.g(k0Var, dVar.f386235z.getWidth(), dVar.f386235z.getHeight());
                int[] iArr = new int[2];
                dVar.f386235z.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                snsAdBreakFrameVideoView.getLocationOnScreen(iArr2);
                float f16 = iArr[0] - iArr2[0];
                float f17 = iArr[1] - iArr2[1];
                SnsMethodCalculate.markStartTimeMs("setDebugInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
                j0 j0Var = snsAdBreakFrameVideoView.gestureDebugInfo;
                j0Var.f374950a = listG;
                j0Var.f374952c = f16;
                j0Var.f374953d = f17;
                j0Var.f374951b = fH;
                SnsMethodCalculate.markEndTimeMs("setDebugInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView");
                snsAdBreakFrameVideoView.setWillNotDraw(false);
                View debugOverlayView = snsAdBreakFrameVideoView.getDebugOverlayView();
                if (debugOverlayView != null) {
                    debugOverlayView.bringToFront();
                }
                snsAdBreakFrameVideoView.postInvalidate();
                SnsMethodCalculate.markEndTimeMs("setDebugView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            }
        }
        SnsMethodCalculate.markEndTimeMs("onPlayProgress", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void d(Object obj, boolean z16) {
        FrameLayout frameLayout;
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        SnsInfo model = (SnsInfo) obj;
        SnsMethodCalculate.markStartTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        o.g(model, "model");
        View view = this.f428524o;
        Context context = view != null ? view.getContext() : null;
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        } else {
            if (!this.f428535z) {
                SnsMethodCalculate.markStartTimeMs("getMSnsAdGestureContainerStub", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                ViewStub viewStub = (ViewStub) ((n) this.f428533x).getValue();
                SnsMethodCalculate.markEndTimeMs("getMSnsAdGestureContainerStub", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                View viewG = y0.g(viewStub);
                this.f428534y = viewG instanceof AdGestureFrameLayout ? (AdGestureFrameLayout) viewG : null;
                this.f428535z = true;
            }
            m2.j(j(), "bindComponentModel, snsId is " + x0.t0(model.field_snsId) + ", isSame is " + z16, null);
            z();
            SnsMethodCalculate.markStartTimeMs("setTouchParticleAnimConfig", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            String strJ = j();
            try {
                ADXml adXml = model.getAdXml();
                o.f(adXml, "getAdXml(...)");
                if (adXml.touchParticleAnimConfig != null) {
                    if (this.f428530u == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context);
                        this.f428530u = frameLayout2;
                        vu3.d dVar = this.f428525p;
                        if (dVar != null && (snsAdBreakFrameVideoView = dVar.f386226q) != null) {
                            snsAdBreakFrameVideoView.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                        }
                    }
                    if (this.f428529t == null && (frameLayout = this.f428530u) != null) {
                        this.f428529t = new zv3.g(context, frameLayout, this.A, this.f428528s);
                    }
                    AdGestureFrameLayout adGestureFrameLayout = this.f428534y;
                    if (adGestureFrameLayout != null) {
                        adGestureFrameLayout.setTouchEventProxy(this.f428529t);
                    }
                } else {
                    AdGestureFrameLayout adGestureFrameLayout2 = this.f428534y;
                    if (adGestureFrameLayout2 != null) {
                        adGestureFrameLayout2.setTouchEventProxy(null);
                    }
                }
                zv3.g gVar = this.f428529t;
                if (gVar != null) {
                    gVar.b(adXml.touchParticleAnimConfig);
                }
            } catch (Throwable th6) {
                p.c(strJ, th6);
            }
            SnsMethodCalculate.markEndTimeMs("setTouchParticleAnimConfig", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
            SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        }
        SnsMethodCalculate.markEndTimeMs("bindComponentModel", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
    }

    @Override // com.tencent.mm.plugin.sns.ui.widget.l
    public void u(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        SnsMethodCalculate.markStartTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        super.u((SnsInfo) obj);
        m2.j(j(), "resetComponentState", null);
        z();
        AdGestureFrameLayout adGestureFrameLayout = this.f428534y;
        if (adGestureFrameLayout != null) {
            adGestureFrameLayout.setTouchEventProxy(null);
        }
        zv3.g gVar = this.f428529t;
        if (gVar != null) {
            gVar.b(null);
        }
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        SnsMethodCalculate.markEndTimeMs("resetComponentState", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
    }

    public final void z() {
        SnsMethodCalculate.markStartTimeMs("disableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
        AdGestureFrameLayout adGestureFrameLayout = this.f428534y;
        if (adGestureFrameLayout != null) {
            adGestureFrameLayout.setVisibility(8);
        }
        AdGestureFrameLayout adGestureFrameLayout2 = this.f428534y;
        if (adGestureFrameLayout2 != null) {
            adGestureFrameLayout2.a();
        }
        AdGestureFrameLayout adGestureFrameLayout3 = this.f428534y;
        if (adGestureFrameLayout3 != null) {
            adGestureFrameLayout3.setOnGestureListener(null);
        }
        SnsMethodCalculate.markEndTimeMs("disableGestureDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
    }
}
