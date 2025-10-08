package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.plugin.finder.live.multistream.MultiStreamRecyclerView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveInterceptTouchRelativeLayout;
import com.tencent.mm.plugin.finder.live.view.FinderLiveSwipeToCloseRelativeLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class y60 extends i implements yh0.a0 {
    public boolean A;
    public int B;
    public int C;
    public final zh0.b D;
    public kotlinx.coroutines.q2 E;
    public final Handler F;
    public final Runnable G;

    /* renamed from: p */
    public final aj0.c f109091p;

    /* renamed from: q */
    public final FinderLiveInterceptTouchRelativeLayout f109092q;

    /* renamed from: r */
    public long f109093r;

    /* renamed from: s */
    public long f109094s;

    /* renamed from: t */
    public LinkedList f109095t;

    /* renamed from: u */
    public final oh5.g f109096u;

    /* renamed from: v */
    public kotlinx.coroutines.q2 f109097v;

    /* renamed from: w */
    public final View f109098w;

    /* renamed from: x */
    public final MultiStreamRecyclerView f109099x;

    /* renamed from: y */
    public int f109100y;

    /* renamed from: z */
    public boolean f109101z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.tencent.mm.plugin.finder.live.view.FinderLiveInterceptTouchRelativeLayout] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.tencent.mm.plugin.finder.live.view.FinderLiveInterceptTouchRelativeLayout] */
    /* JADX WARN: Type inference failed for: r7v0, types: [aj0.c, java.lang.Object] */
    public y60(ViewGroup root, aj0.c statusMonitor) {
        FinderLiveSwipeToCloseRelativeLayout finderLiveSwipeToCloseRelativeLayout;
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f109091p = statusMonitor;
        if (root instanceof FinderLiveInterceptTouchRelativeLayout) {
            finderLiveSwipeToCloseRelativeLayout = (FinderLiveInterceptTouchRelativeLayout) root;
        } else {
            View viewFindViewById = root.findViewById(R.id.fkn);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            finderLiveSwipeToCloseRelativeLayout = (FinderLiveInterceptTouchRelativeLayout) viewFindViewById;
        }
        this.f109092q = finderLiveSwipeToCloseRelativeLayout;
        this.f109093r = SystemClock.elapsedRealtime();
        this.f109094s = -1L;
        this.f109096u = oh5.h.a(new x60(root));
        ViewGroup viewGroup = statusMonitor instanceof ViewGroup ? (ViewGroup) statusMonitor : null;
        this.f109098w = viewGroup != null ? viewGroup.findViewById(R.id.ey8) : null;
        ViewGroup viewGroup2 = statusMonitor instanceof ViewGroup ? (ViewGroup) statusMonitor : null;
        MultiStreamRecyclerView multiStreamRecyclerView = viewGroup2 != null ? (MultiStreamRecyclerView) viewGroup2.findViewById(R.id.ig6) : null;
        this.f109099x = multiStreamRecyclerView;
        this.f109100y = 1;
        this.f109101z = true;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.D = new zh0.b(context);
        this.F = new Handler(Looper.getMainLooper());
        this.G = new q60(this);
        finderLiveSwipeToCloseRelativeLayout.setOnTouchListener(new n60(this));
        FinderLiveSwipeToCloseRelativeLayout finderLiveSwipeToCloseRelativeLayout2 = finderLiveSwipeToCloseRelativeLayout instanceof FinderLiveSwipeToCloseRelativeLayout ? finderLiveSwipeToCloseRelativeLayout : null;
        if (finderLiveSwipeToCloseRelativeLayout2 != null) {
            finderLiveSwipeToCloseRelativeLayout2.f109733f = this;
        }
        if (multiStreamRecyclerView != null) {
            o60 o60Var = new o60(this);
            p60 p60Var = new p60(this);
            multiStreamRecyclerView.f105873t2 = o60Var;
            multiStreamRecyclerView.f105874u2 = p60Var;
        }
        root.setImportantForAccessibility(4);
        root.setContentDescription(root.getContext().getString(R.string.ec8));
    }

    /* JADX WARN: Removed duplicated region for block: B:324:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x071a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void s1(com.tencent.mm.plugin.finder.live.plugin.y60 r16, android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 1877
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.y60.s1(com.tencent.mm.plugin.finder.live.plugin.y60, android.view.MotionEvent):void");
    }

    public static /* synthetic */ boolean z1(y60 y60Var, Boolean bool, MotionEvent motionEvent, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bool = null;
        }
        if ((i16 & 2) != 0) {
            motionEvent = null;
        }
        return y60Var.y1(bool, motionEvent);
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        this.f109100y = micUserMap.size();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // yh0.a0
    public void H(boolean z16, float f16, float f17, float f18, String str) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        StringBuilder sb6 = new StringBuilder("visibility:");
        sb6.append(i16 == 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", sb6.toString(), null);
        super.K0(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        super.M0(status, bundle);
        int iOrdinal = status.ordinal();
        if (iOrdinal != 130) {
            if (iOrdinal != 183) {
                return;
            }
            this.A = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false) : false;
            return;
        }
        boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", false) : false;
        ViewGroup viewGroup = this.f3734d;
        if (z16) {
            viewGroup.setImportantForAccessibility(1);
            viewGroup.setOnClickListener(new w60(this));
        } else {
            viewGroup.setImportantForAccessibility(4);
            viewGroup.setOnClickListener(null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        this.f109095t = null;
        zh0.b bVar = this.D;
        if (bVar != null) {
            bVar.f444770d = null;
        }
        e0(false);
        this.F.removeCallbacksAndMessages(null);
    }

    @Override // yh0.a0
    public void P() {
        x1(2);
    }

    @Override // yh0.a0
    public void d0(MotionEvent event, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(event, "event");
        ah0.v.V(new v60(this, event));
    }

    @Override // yh0.a0
    public void e0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", "notifyClipChildren clip: " + z16, null);
        aj0.c cVar = this.f109091p;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        if (k0Var != null) {
            ViewGroup viewGroup = (ViewGroup) k0Var.findViewById(R.id.fqe);
            if (viewGroup != null) {
                viewGroup.setClipChildren(z16);
            }
            ViewGroup viewGroup2 = (ViewGroup) k0Var.findViewById(R.id.fh8);
            if (viewGroup2 != null) {
                viewGroup2.setClipChildren(z16);
            }
            ViewGroup viewGroup3 = (ViewGroup) k0Var.findViewById(R.id.ig6);
            if (viewGroup3 != null) {
                viewGroup3.setClipChildren(z16);
            }
            ViewGroup viewGroup4 = (ViewGroup) k0Var.findViewById(R.id.ig7);
            if (viewGroup4 != null) {
                viewGroup4.setClipChildren(z16);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void t1(boolean z16) {
        ((zd2.v0) P0(zd2.v0.class)).D1 = z16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", "screenAction business(LiveCommonSlice::class.java).screenClear:" + ((zd2.v0) P0(zd2.v0.class)).D1, null);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", ((zd2.v0) P0(zd2.v0.class)).D1);
        aj0.b bVar = aj0.b.S2;
        aj0.c cVar = this.f109091p;
        cVar.statusChange(bVar, bundle);
        if (cVar.getLiveRole() == 0) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jb(((zd2.v0) P0(zd2.v0.class)).D1 ? yc2.k1.f434057e : yc2.k1.f434058f);
        }
        if (((zd2.v0) P0(zd2.v0.class)).D1 && v0()) {
            Context context = this.f3734d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(3846);
        }
        this.F.removeCallbacks(this.G);
    }

    public final void u1() {
        View view = this.f109098w;
        if (view != null && view.getVisibility() == 0) {
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveScreenClearPlugin", "hideFrameScaleTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveScreenClearPlugin", "hideFrameScaleTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            md2.k4.f304092a.L0().putBoolean("FRAME_SCALE_TIPS_SHOW_KEY", false);
            kotlinx.coroutines.q2 q2Var = this.f109097v;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
    }

    public final void v1() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", "onScaleTouchEnd", null);
        ei eiVar = (ei) W0(ei.class);
        if (eiVar == null || eiVar.o()) {
            return;
        }
        eiVar.f3734d.setAlpha(1.0f);
    }

    public final void w1(View.OnTouchListener onTouchListener) {
        LinkedList linkedList;
        if (onTouchListener == null) {
            return;
        }
        if (this.f109095t == null) {
            this.f109095t = new LinkedList();
        }
        LinkedList linkedList2 = this.f109095t;
        boolean z16 = false;
        if (linkedList2 != null && linkedList2.contains(onTouchListener)) {
            z16 = true;
        }
        if (z16 || (linkedList = this.f109095t) == null) {
            return;
        }
        linkedList.add(onTouchListener);
    }

    public final void x1(int i16) {
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.G1;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o("screen_status", this.f109101z ? 1 : 0);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        if (v0()) {
            Handler handler = this.F;
            Runnable runnable = this.G;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 5000L);
        }
    }

    public final boolean y1(Boolean bool, MotionEvent motionEvent) {
        View view;
        StringBuilder sb6 = new StringBuilder("screenClickLogic\uff0c pointerCount = ");
        sb6.append(motionEvent != null ? motionEvent.getPointerCount() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", sb6.toString(), null);
        if (SystemClock.elapsedRealtime() - this.f109093r >= ViewConfiguration.getDoubleTapTimeout()) {
            if ((motionEvent != null ? motionEvent.getPointerCount() : 0) != 3) {
                this.f109093r = SystemClock.elapsedRealtime();
                if (FinderLiveViewCallback.N != 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", "[screenAction] inNewGuideStatus:" + FinderLiveViewCallback.N + " return", null);
                } else {
                    Context context = this.f109092q.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(bd2.v.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    bd2.v vVar = (bd2.v) c1VarA;
                    if (vVar.f14521e) {
                        StringBuilder sb7 = new StringBuilder("inSideBarStatus, is NUll? ");
                        sb7.append(vVar.f14522f == null);
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveScreenClearPlugin", sb7.toString(), null);
                        vVar.f14525i.f14517h = 3;
                        bd2.q qVar = vVar.f14522f;
                        if (qVar != null) {
                            bd2.q.e(qVar, 0L, null, 3, null);
                        }
                    } else {
                        t1(bool != null ? bool.booleanValue() : !((zd2.v0) P0(zd2.v0.class)).D1);
                    }
                }
                boolean z16 = ((zd2.v0) P0(zd2.v0.class)).D1;
                ViewGroup viewGroup = this.f3734d;
                if (z16) {
                    if (md2.k4.f304092a.L0().getBoolean("FRAME_SCALE_TIPS_SHOW_KEY", true) && this.f109100y == 1 && !this.A) {
                        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                        this.f109097v = ld2.u.n(this, kotlinx.coroutines.internal.b0.f293133a, null, new r60(this, null), 2, null);
                    }
                    this.f109101z = true;
                } else {
                    viewGroup.post(new s60(this));
                    v1();
                    zh0.b bVar = this.D;
                    if (bVar != null) {
                        bVar.f444768b = false;
                        bVar.f444788v = false;
                        bVar.f444787u = false;
                        bVar.f444781o = 0.0f;
                        bVar.f444782p = 0.0f;
                        bVar.f444783q = 0.0f;
                        bVar.f444784r = 0.0f;
                        bVar.f444786t = 1.0f;
                        bVar.f444780n = 0.0f;
                        bVar.f444779m = new PointF();
                        bVar.f444776j = new PointF();
                        bVar.f444777k = 0;
                        bVar.f444778l = new PointF();
                        bVar.a();
                    }
                    u1();
                }
                if (((zd2.v0) P0(zd2.v0.class)).e5()) {
                    if (((zd2.v0) P0(zd2.v0.class)).D1) {
                        ni0 ni0Var = (ni0) W0(ni0.class);
                        if (ni0Var != null) {
                            if (ni0Var.f107571p == null) {
                                ViewGroup viewGroup2 = ni0Var.f3734d;
                                ni0Var.f107571p = viewGroup2.findViewById(R.id.fko);
                                StringBuilder sb8 = new StringBuilder("init vrTipGroup:");
                                View view2 = ni0Var.f107571p;
                                sb8.append(view2 != null ? view2.hashCode() : 0);
                                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorVRActionTipsLazyPlugin", sb8.toString(), null);
                                View view3 = ni0Var.f107571p;
                                if (view3 != null) {
                                    com.tencent.mm.ui.oj.o0(((TextView) view3.findViewById(R.id.fqn)).getPaint(), 0.8f);
                                    com.tencent.mm.ui.oj.o0(((TextView) view3.findViewById(R.id.fqm)).getPaint(), 0.8f);
                                    view3.setPadding(view3.getPaddingLeft(), view3.getPaddingTop(), view3.getPaddingRight(), com.tencent.mm.ui.lk.a(viewGroup2.getContext(), 32) + com.tencent.mm.ui.nk.c(viewGroup2.getContext()));
                                }
                            }
                            View view4 = ni0Var.f107571p;
                            if (view4 != null) {
                                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                                yc2.g4[] g4VarArr = yc2.g4.f433900d;
                                p0Var.gf(String.valueOf(5));
                                view4.animate().alpha(1.0f).translationY(0.0f).withStartAction(new li0(view4, ni0Var)).withEndAction(new mi0(ni0Var)).start();
                            }
                        }
                        viewGroup.post(new t60(this));
                    } else {
                        ni0 ni0Var2 = (ni0) W0(ni0.class);
                        if (ni0Var2 != null && (view = ni0Var2.f107571p) != null) {
                            view.removeCallbacks((Runnable) ((oh5.n) ni0Var2.f107572q).getValue());
                            view.animate().alpha(0.0f).translationY(com.tencent.mm.ui.nk.b(ni0Var2.f3734d.getContext()).y / 2.0f).withEndAction(new ki0(view, ni0Var2)).start();
                        }
                        viewGroup.post(new u60(this));
                    }
                }
                return true;
            }
        }
        return false;
    }
}
