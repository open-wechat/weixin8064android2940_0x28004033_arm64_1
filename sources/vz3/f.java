package vz3;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bv3.t0;
import com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import mt3.a1;
import pw3.l0;
import pw3.x0;

/* loaded from: classes4.dex */
public class f extends c {

    /* renamed from: q, reason: collision with root package name */
    public AdDragViewContainer f387553q;

    /* renamed from: r, reason: collision with root package name */
    public int f387554r;

    /* renamed from: s, reason: collision with root package name */
    public int f387555s;

    /* renamed from: t, reason: collision with root package name */
    public Point f387556t;

    /* renamed from: u, reason: collision with root package name */
    public uq3.k f387557u;

    /* renamed from: v, reason: collision with root package name */
    public SnsInfo f387558v;

    /* renamed from: w, reason: collision with root package name */
    public Bitmap f387559w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f387560x = false;

    /* renamed from: y, reason: collision with root package name */
    public boolean f387561y = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f387562z = true;
    public long A = 0;
    public long B = 0;
    public final pv3.a C = new pv3.a();
    public long D = 0;
    public final pv3.j E = new d(this);
    public final Handler F = new e(this, Looper.getMainLooper());

    public static /* synthetic */ pv3.a s(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        pv3.a aVar = fVar.C;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        return aVar;
    }

    public static int t(f fVar) {
        int iCurrentTimeMillis;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("calcDragTime", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        if (fVar.D != 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - fVar.D);
            if (iCurrentTimeMillis > 0) {
                fVar.C.f331133a += iCurrentTimeMillis;
            }
            fVar.D = 0L;
        } else {
            m2.s("DragAdBusiness", "calcDragTime, startTime==0", null);
            iCurrentTimeMillis = -1;
        }
        SnsMethodCalculate.markEndTimeMs("calcDragTime", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        return iCurrentTimeMillis;
    }

    @Override // vz3.c, vz3.l
    public void a(int i16, SnsInfo snsInfo, com.tencent.mm.plugin.sns.storage.n nVar, ViewGroup.LayoutParams layoutParams) {
        SnsMethodCalculate.markStartTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        super.a(i16, snsInfo, nVar, layoutParams);
        if (l0.O(this.f387558v, snsInfo)) {
            m2.j("DragAdBusiness", "onRefresh, same ad:" + x0.y0(snsInfo) + ", hash=" + hashCode(), null);
        } else {
            m2.j("DragAdBusiness", "onRefresh, snsInfo changed, last=" + x0.y0(this.f387558v) + ", cur=" + x0.y0(snsInfo) + ", hash=" + hashCode(), null);
            v();
            this.f387558v = snsInfo;
        }
        uq3.k kVar = nVar.adDragInfo;
        this.f387557u = kVar;
        if (kVar == null) {
            m2.e("DragAdBusiness", "mAdDragInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        } else {
            w();
            SnsMethodCalculate.markEndTimeMs("onRefresh", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        }
    }

    @Override // vz3.c, vz3.l
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onCardClickAnimEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        super.e();
        AdDragViewContainer adDragViewContainer = this.f387553q;
        if (adDragViewContainer != null) {
            adDragViewContainer.setDragEnabled(false);
            this.f387553q.b(false);
        }
        SnsMethodCalculate.markEndTimeMs("onCardClickAnimEnd", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void f(Activity activity, a1 a1Var, com.tencent.mm.plugin.sns.ui.listener.i iVar, vu3.d dVar, vu3.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        super.f(activity, a1Var, iVar, dVar, fVar);
        AdDragViewContainer adDragViewContainer = new AdDragViewContainer(activity);
        this.f387553q = adDragViewContainer;
        adDragViewContainer.setDragEventCallback(this.E);
        this.f387553q.setDragEnabled(false);
        this.f387553q.b(false);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    @Override // vz3.l
    public void h(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = (int) j16;
        messageObtain.arg2 = i16;
        Handler handler = this.F;
        handler.removeMessages(1);
        handler.sendMessageDelayed(messageObtain, 50L);
        SnsMethodCalculate.markEndTimeMs("onVideoPlaying", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    @Override // vz3.c, vz3.l
    public void j() {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        super.j();
        SnsInfo snsInfo = this.f387546i;
        int i16 = this.f387543f.T.f386201a;
        pv3.a aVar = this.C;
        t0.a(new pv3.b(snsInfo, i16, aVar));
        m2.j("DragAdBusiness", "onAdRemoved, reportData:" + aVar, null);
        v();
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    @Override // vz3.c
    public boolean n() {
        SnsMethodCalculate.markStartTimeMs("isNeedBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        SnsMethodCalculate.markEndTimeMs("isNeedBreakFrameContainer", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        return true;
    }

    @Override // vz3.c
    public void o(FrameLayout frameLayout) {
        SnsMethodCalculate.markStartTimeMs("onBreakFrameContainerInflated", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        super.o(frameLayout);
        SnsMethodCalculate.markEndTimeMs("onBreakFrameContainerInflated", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    @Override // vz3.c
    public void p(FrameLayout frameLayout, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onBreakFrameContainerSizeCalcFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        super.p(frameLayout, i16, i17);
        if (this.f387553q.getParent() == null) {
            frameLayout.addView(this.f387553q, m() ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(i16, i17));
        }
        SnsMethodCalculate.markEndTimeMs("onBreakFrameContainerSizeCalcFinish", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    @Override // vz3.c
    public void q(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onContentPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        u(this.f387543f);
        SnsMethodCalculate.markEndTimeMs("onContentPreDraw", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    public final void u(vu3.d dVar) {
        SnsMethodCalculate.markStartTimeMs("calcOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        this.f387554r = dVar.f386235z.getWidth();
        this.f387555s = dVar.f386235z.getHeight();
        int[] iArr = new int[2];
        dVar.f386233x.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        dVar.f386235z.getLocationOnScreen(iArr2);
        this.f387556t = new Point(iArr2[0], iArr2[1] - iArr[1]);
        m2.j("DragAdBusiness", "calcOffset, w=" + this.f387554r + ", h=" + this.f387555s + ", offset=" + this.f387556t + ", root[0]=" + iArr[0] + ", root[1]=" + iArr[1] + ", content[0]=" + iArr2[0] + ", content[1]=" + iArr2[1], null);
        SnsMethodCalculate.markEndTimeMs("calcOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    public final void v() {
        SnsMethodCalculate.markStartTimeMs("doClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        this.F.removeCallbacksAndMessages(null);
        pv3.a aVar = this.C;
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData$DragData");
        aVar.f331133a = 0;
        aVar.f331134b = 0;
        aVar.f331135c = 0;
        aVar.f331136d = 0;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragReportData$DragData");
        this.f387553q.setDragEnabled(false);
        this.f387553q.b(false);
        this.f387553q.setDragViewImg(null);
        this.f387558v = null;
        this.f387557u = null;
        this.f387559w = null;
        this.f387560x = false;
        this.f387561y = false;
        this.f387562z = true;
        this.A = 0L;
        this.D = 0L;
        this.B = 0L;
        SnsMethodCalculate.markEndTimeMs("doClear", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }

    public final void w() {
        Point point;
        uq3.k kVar;
        SnsMethodCalculate.markStartTimeMs("tryInitData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        if (!this.f387560x) {
            if (this.f387554r == 0 || this.f387556t == null) {
                u(this.f387543f);
            }
            int i16 = this.f387554r;
            if (i16 <= 0 || this.f387555s <= 0 || (point = this.f387556t) == null || (kVar = this.f387557u) == null) {
                m2.e("DragAdBusiness", "tryInitData, mContentW=" + this.f387554r + ", mOffset=" + this.f387556t, null);
            } else {
                this.f387560x = true;
                Rect rectA = uq3.k.a(kVar.f374959c, i16, point);
                Rect rectA2 = uq3.k.a(this.f387557u.f374961e, this.f387554r, this.f387556t);
                Rect rectA3 = uq3.k.a(this.f387557u.f374960d, this.f387554r, this.f387556t);
                Rect rectA4 = uq3.k.a(this.f387557u.f374962f, this.f387554r, this.f387556t);
                m2.j("DragAdBusiness", "tryInitData succ", null);
                AdDragViewContainer adDragViewContainer = this.f387553q;
                adDragViewContainer.getClass();
                SnsMethodCalculate.markStartTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
                m2.j("AdDragViewContainer", "initData", null);
                Rect rect = adDragViewContainer.f153773e;
                rect.set(rectA);
                adDragViewContainer.f153776h.set(rectA2);
                adDragViewContainer.f153774f.set(rectA3);
                adDragViewContainer.f153775g.set(rectA4);
                int i17 = rect.right - rect.left;
                int i18 = rect.bottom - rect.top;
                ViewGroup.LayoutParams layoutParams = adDragViewContainer.f153778m.getLayoutParams();
                layoutParams.width = i17;
                layoutParams.height = i18;
                adDragViewContainer.f153778m.setLayoutParams(layoutParams);
                adDragViewContainer.f153778m.setVisibility(8);
                adDragViewContainer.d();
                if (adDragViewContainer.f153786u) {
                    adDragViewContainer.invalidate();
                }
                SnsMethodCalculate.markEndTimeMs("initData", "com.tencent.mm.plugin.sns.ad.widget.dragad.AdDragViewContainer");
            }
        }
        SnsMethodCalculate.markStartTimeMs("initDragBmp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        try {
            if (this.f387559w == null && System.currentTimeMillis() - this.A >= 1000) {
                this.A = System.currentTimeMillis();
                this.f387559w = this.f387557u.b();
            }
            if (this.f387559w != null && !this.f387561y) {
                this.f387561y = true;
                m2.j("DragAdBusiness", "onVideoPlaying, setDragViewImg", null);
                this.f387553q.setDragViewImg(this.f387559w);
            }
        } catch (Throwable th6) {
            m2.e("DragAdBusiness", "checkSetDragBmp, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initDragBmp", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
        SnsMethodCalculate.markEndTimeMs("tryInitData", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.DragAdBusiness");
    }
}
