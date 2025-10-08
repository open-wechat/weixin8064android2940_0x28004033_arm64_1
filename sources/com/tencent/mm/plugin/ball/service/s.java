package com.tencent.mm.plugin.ball.service;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import android.util.SparseArray;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.plugin.ball.model.BallSizeAndPosInfo;
import com.tencent.mm.plugin.ball.view.BaseFloatBallButtonView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import com.tencent.mm.plugin.ball.view.FloatBallView;
import com.tencent.mm.plugin.ball.view.FloatMenuView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z5;
import com.tencent.mm.view.shadow.layout.WxShadowLinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import ji1.w$$a;

/* loaded from: classes13.dex */
public class s implements zh1.x, com.tencent.mm.plugin.appbrand.backgroundrunning.w0 {

    /* renamed from: x */
    public static s f87801x;

    /* renamed from: a */
    public final List f87802a = new CopyOnWriteArrayList();

    /* renamed from: b */
    public final Set f87803b;

    /* renamed from: c */
    public final Set f87804c;

    /* renamed from: d */
    public final SparseArray f87805d;

    /* renamed from: e */
    public final SparseArray f87806e;

    /* renamed from: f */
    public final Map f87807f;

    /* renamed from: g */
    public volatile BallInfo f87808g;

    /* renamed from: h */
    public volatile BallInfo f87809h;

    /* renamed from: i */
    public volatile boolean f87810i;

    /* renamed from: j */
    public volatile boolean f87811j;

    /* renamed from: k */
    public volatile boolean f87812k;

    /* renamed from: l */
    public volatile boolean f87813l;

    /* renamed from: m */
    public volatile boolean f87814m;

    /* renamed from: n */
    public volatile boolean f87815n;

    /* renamed from: o */
    public volatile boolean f87816o;

    /* renamed from: p */
    public volatile long f87817p;

    /* renamed from: q */
    public volatile int f87818q;

    /* renamed from: r */
    public volatile int f87819r;

    /* renamed from: s */
    public volatile int f87820s;

    /* renamed from: t */
    public volatile boolean f87821t;

    /* renamed from: u */
    public View f87822u;

    /* renamed from: v */
    public volatile BallInfo f87823v;

    /* renamed from: w */
    public int f87824w;

    public s() {
        new CopyOnWriteArrayList();
        this.f87803b = new CopyOnWriteArraySet();
        this.f87804c = new CopyOnWriteArraySet();
        this.f87805d = new SparseArray();
        this.f87806e = new SparseArray();
        this.f87807f = new ConcurrentHashMap();
        this.f87808g = null;
        this.f87809h = null;
        this.f87810i = false;
        this.f87811j = false;
        this.f87812k = false;
        this.f87813l = false;
        this.f87814m = false;
        this.f87815n = false;
        this.f87816o = true;
        this.f87817p = 0L;
        this.f87818q = 0;
        this.f87819r = 0;
        this.f87820s = 0;
        this.f87821t = false;
        this.f87823v = null;
        this.f87824w = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void C0(com.tencent.mm.plugin.ball.service.s r10, com.tencent.mm.plugin.ball.model.BallInfo r11, zh1.c0 r12) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.service.s.C0(com.tencent.mm.plugin.ball.service.s, com.tencent.mm.plugin.ball.model.BallInfo, zh1.c0):void");
    }

    public static void D0(s sVar, BallInfo ballInfo, boolean z16) {
        SparseArray sparseArray = sVar.f87806e;
        Set<ji1.i0> set = (Set) sparseArray.get(ballInfo.f87634d);
        if (ji1.w.a(set)) {
            for (ji1.i0 i0Var : set) {
                if (z16) {
                    i0Var.d();
                } else {
                    i0Var.b();
                }
            }
        }
        Set<ji1.i0> set2 = (Set) sparseArray.get(0);
        if (ji1.w.a(set2)) {
            for (ji1.i0 i0Var2 : set2) {
                if (z16) {
                    i0Var2.d();
                } else {
                    i0Var2.b();
                }
            }
        }
    }

    public static s E0() {
        synchronized (s.class) {
            if (f87801x == null) {
                synchronized (s.class) {
                    f87801x = new s();
                }
            }
        }
        return f87801x;
    }

    @Override // zh1.x
    public void A(View view) {
        this.f87822u = view;
    }

    @Override // zh1.x
    public void A0(zh1.b0 b0Var) {
        ((CopyOnWriteArraySet) this.f87803b).remove(b0Var);
    }

    @Override // zh1.x
    public Point B(int i16, int i17, int i18, Point point) {
        if (i16 != 1) {
            return O(i17, point);
        }
        WindowManager windowManager = (WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window");
        int rotation = windowManager != null ? windowManager.getDefaultDisplay().getRotation() : 0;
        ki1.h hVar = ContentFloatBallView.T;
        Point point2 = new Point();
        j4.f().getClass();
        int iB = hVar.b(i18, j4.f87757m);
        j4.f().getClass();
        if (j4.f87759o) {
            point2.x = (int) (ii1.b.f270192f - (hVar.a() * ji1.c0.f280151c));
            point2.y = (int) (iB + ii1.b.f270191e + ((ji1.c0.f280152d * (1 - hVar.a())) / 2));
        } else {
            point2.x = (int) (i17 - ((Number) ((oh5.n) ContentFloatBallView.f87998p0).getValue()).floatValue());
            point2.y = (int) (iB + ii1.b.f270191e + ((ji1.c0.f280152d * (1 - hVar.a())) / 2));
        }
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        j4.f().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "getFloatBallPositionForAnimation viewWidth: %s, viewHeight: %s, dockLeft: %s, ballSize: %s, position: %s, rotation: %s", numValueOf, numValueOf2, Boolean.valueOf(j4.f87759o), point, point2, Integer.valueOf(rotation));
        return point2;
    }

    @Override // zh1.x
    public void B0(boolean z16) {
        W0(z16, true, null);
    }

    @Override // zh1.x
    public void C(long j16) {
        this.f87817p = j16;
    }

    @Override // zh1.x
    public void D(BallInfo ballInfo, AnimatorListenerAdapter animatorListenerAdapter) {
        FloatBallView floatBallView;
        BallInfo ballInfoF0 = F0();
        if (ballInfoF0 != null) {
            ballInfoF0.H = ballInfo.H;
            ballInfoF0.N = ballInfo.N;
            com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
            if (nVar == null || (floatBallView = nVar.f87901c) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallView", "switchVoipVoice", null);
            if (ballInfoF0.N == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallView", "switchVoip animationInfo invalid and ignore", null);
                return;
            }
            Point point = new Point(ballInfoF0.N.f247257a);
            Point point2 = new Point(ballInfoF0.N.f247258b);
            if (!floatBallView.b0(point) || !floatBallView.b0(point2)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallView", "switchVoip animationInfo size invalid and ignore", null);
                return;
            }
            floatBallView.A0((floatBallView.f88138q1 ? 8388611 : 8388613) | floatBallView.K1, true);
            FrameLayout frameLayout = floatBallView.f88149w;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallView", "animateVoipSwitch state: %d, startSize: %s, endSize: %s, current: %d, %d", Integer.valueOf(ballInfoF0.H), point, point2, Integer.valueOf(layoutParams.width), Integer.valueOf(layoutParams.height));
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            if (animatorListenerAdapter != null) {
                valueAnimatorOfFloat.addListener(animatorListenerAdapter);
            }
            valueAnimatorOfFloat.addListener(new ki1.k1(floatBallView, ballInfoF0, point, point2));
            valueAnimatorOfFloat.addUpdateListener(new ki1.m1(floatBallView, layoutParams, point, point2, frameLayout));
            valueAnimatorOfFloat.start();
        }
    }

    @Override // zh1.x
    public Point E() {
        Point point;
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar == null) {
            Boolean bool = ji1.w.f280213a;
            j4.f().getClass();
            point = new Point(j4.f87752e, ji1.w.k());
        } else {
            FloatBallView floatBallView = nVar.f87901c;
            if (floatBallView != null) {
                point = floatBallView.getBallPosition();
            } else {
                Boolean bool2 = ji1.w.f280213a;
                j4.f().getClass();
                point = new Point(j4.f87752e, ji1.w.k());
            }
            if (point == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallUIManager", "getBallPosition, position is null, return default position", null);
                Boolean bool3 = ji1.w.f280213a;
                j4.f().getClass();
                point = new Point(j4.f87752e, ji1.w.k());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "getBallPosition, position:[%s, %s]", Integer.valueOf(point.x), Integer.valueOf(point.y));
        return point;
    }

    @Override // zh1.x
    public void F(boolean z16) {
        FloatBallView floatBallView;
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar == null || (floatBallView = nVar.f87901c) == null || !nVar.f87908j) {
            return;
        }
        floatBallView.B.setAlpha(z16 ? 1.0f : 0.0f);
    }

    public final BallInfo F0() {
        List list = this.f87802a;
        if (!ji1.w.a(list)) {
            return null;
        }
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            BallInfo ballInfo = (BallInfo) it.next();
            if (ji1.w.s(ballInfo)) {
                return ballInfo;
            }
        }
        return null;
    }

    @Override // zh1.x
    public long G() {
        return this.f87817p;
    }

    public void G0(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        if (this.f87813l) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "hideFloatBall, has marked QB file view page, ignore hiding", null);
            return;
        }
        boolean z17 = l0() && !this.f87812k;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "hideFloatBall forceHide: %b, canShowFloatBall: %b, videoBallInfo: %s", Boolean.valueOf(this.f87812k), Boolean.valueOf(z17), F0());
        if (z17) {
            return;
        }
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        q0VarE.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.n0(q0VarE, z16, animatorListenerAdapter));
    }

    @Override // zh1.x
    public int H() {
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar == null) {
            zh1.k[] kVarArr = zh1.k.f444802d;
            return -1;
        }
        FloatBallView floatBallView = nVar.f87901c;
        if (floatBallView != null) {
            return floatBallView.getCurrentCollapseState();
        }
        zh1.k[] kVarArr2 = zh1.k.f444802d;
        return -1;
    }

    public void H0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "markNoFloatBallPage:%s", Boolean.valueOf(z16));
        this.f87811j = z16;
    }

    @Override // zh1.x
    public void I(int i16) {
        if (this.f87808g == null || this.f87808g.f87635e != i16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "removeMessageBall type: %d", Integer.valueOf(i16));
        synchronized (this.f87802a) {
            P(this.f87808g);
        }
    }

    public final void I0(final BallInfo ballInfo) {
        SparseArray sparseArray = this.f87805d;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            Set set = (Set) sparseArray.get(sparseArray.keyAt(i16));
            if (ji1.w.a(set)) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((zh1.c0) it.next()).M0(ballInfo);
                }
            }
        }
        zq.g.b(zh1.a0.class, new zq.o() { // from class: com.tencent.mm.plugin.ball.service.s$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((zh1.a0) nVar).M0(ballInfo);
                return false;
            }
        });
    }

    @Override // zh1.x
    public void J(BallInfo ballInfo, boolean z16) {
        BallInfo ballInfoP0 = p0(ballInfo);
        if (ballInfoP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallVisibility, existed:false", null);
            return;
        }
        ballInfoP0.f87633J = !z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallVisibility, existed:true, visible:%s, ballInfo:%s", Boolean.valueOf(z16), ballInfoP0);
        N0();
    }

    public final void J0(int i16, Bundle bundle) {
        Iterator it = ((ConcurrentHashMap) this.f87807f).values().iterator();
        while (it.hasNext()) {
            ((ResultReceiver) it.next()).send(i16, bundle);
        }
    }

    @Override // zh1.x
    public Point K() {
        FloatBallView floatBallView;
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar == null || (floatBallView = nVar.f87901c) == null) {
            return null;
        }
        return floatBallView.getCurrentCustomBallSize();
    }

    public final void K0(List list) {
        int size;
        Map map = this.f87807f;
        if (((ConcurrentHashMap) map).isEmpty() || this.f87824w == (size = ((Vector) ji1.w.d(list)).size())) {
            return;
        }
        this.f87824w = size;
        Bundle bundle = new Bundle();
        bundle.putInt("ActiveCount", size);
        Iterator it = ((ConcurrentHashMap) map).values().iterator();
        while (it.hasNext()) {
            ((ResultReceiver) it.next()).send(5, bundle);
        }
    }

    @Override // zh1.x
    public void L(boolean z16) {
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar != null) {
            nVar.f87907i = z16;
        }
    }

    public void L0(BallInfo ballInfo) {
        try {
            synchronized (this.f87805d) {
                Set set = (Set) this.f87805d.get(ballInfo.f87634d);
                if (ji1.w.a(set)) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((zh1.c0) it.next()).C0(ballInfo);
                    }
                }
                Integer numValueOf = Integer.valueOf(ballInfo.f87634d);
                for (zq.q qVar : ((zq.c) zq.g.f(zh1.a0.class)).all()) {
                    if (qVar.hasKey(numValueOf) && zq.g.d(zq.g.f446839c, qVar)) {
                        ((zh1.a0) ((zq.n) qVar.get())).C0(ballInfo);
                    }
                }
                Set set2 = (Set) this.f87805d.get(0);
                if (ji1.w.a(set2)) {
                    Iterator it5 = set2.iterator();
                    while (it5.hasNext()) {
                        ((zh1.c0) it5.next()).C0(ballInfo);
                    }
                }
                for (zq.q qVar2 : ((zq.c) zq.g.f(zh1.a0.class)).all()) {
                    if (qVar2.hasKey(0) && zq.g.d(zq.g.f446839c, qVar2)) {
                        ((zh1.a0) ((zq.n) qVar2.get())).C0(ballInfo);
                    }
                }
            }
            P0(ballInfo, 7);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallService", e16, "notifyBallDeleteButtonClicked exception", new Object[0]);
        }
    }

    @Override // zh1.x
    public void M(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "markQBFileViewPage:%s", Boolean.valueOf(z16));
        this.f87813l = z16;
    }

    public void M0(BallInfo target) {
        try {
            List ballList = this.f87802a;
            kotlin.jvm.internal.o.g(target, "target");
            kotlin.jvm.internal.o.g(ballList, "ballList");
            i.c(target, ballList, target.f87642o.f87657d ? 2 : 3);
            synchronized (this.f87805d) {
                Set set = (Set) this.f87805d.get(target.f87634d);
                if (ji1.w.a(set)) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        ((zh1.c0) it.next()).K0(target);
                    }
                }
                Integer numValueOf = Integer.valueOf(target.f87634d);
                for (zq.q qVar : ((zq.c) zq.g.f(zh1.a0.class)).all()) {
                    if (qVar.hasKey(numValueOf) && zq.g.d(zq.g.f446839c, qVar)) {
                        ((zh1.a0) ((zq.n) qVar.get())).K0(target);
                    }
                }
                Set set2 = (Set) this.f87805d.get(0);
                if (ji1.w.a(set2)) {
                    Iterator it5 = set2.iterator();
                    while (it5.hasNext()) {
                        ((zh1.c0) it5.next()).K0(target);
                    }
                }
                for (zq.q qVar2 : ((zq.c) zq.g.f(zh1.a0.class)).all()) {
                    if (qVar2.hasKey(0) && zq.g.d(zq.g.f446839c, qVar2)) {
                        ((zh1.a0) ((zq.n) qVar2.get())).K0(target);
                    }
                }
            }
            P0(target, 6);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallService", e16, "notifyBallPlayButtonClicked exception", new Object[0]);
        }
    }

    @Override // zh1.x
    public void N() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resetReadyStatusBallInfo", null);
        this.f87809h = null;
    }

    public final void N0() {
        vt.m0 m0Var = (vt.m0) bv4.n0.c(vt.m0.class);
        m0Var.getClass();
        if (rg0.j1.a()) {
            m0Var.requireAccountInitialized();
        }
        synchronized (this.f87802a) {
            Vector vector = new Vector(this.f87802a);
            if (U()) {
                if (ji1.w.a(vector)) {
                    Collections.sort(vector, new w$$a());
                } else {
                    vector = new Vector();
                }
            } else if (ji1.w.a(vector)) {
                Collections.sort(vector, new ji1.x());
            } else {
                vector = new Vector();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "notifyFloatBallInfoChanged, originSize: %d, sortedSize: %d, ballInfoList:%s", Integer.valueOf(((CopyOnWriteArrayList) this.f87802a).size()), Integer.valueOf(vector.size()), vector);
            Iterator it = ((CopyOnWriteArraySet) this.f87803b).iterator();
            while (it.hasNext()) {
                ((zh1.b0) it.next()).D(vector, this.f87823v);
                K0(vector);
            }
        }
    }

    @Override // zh1.x
    public Point O(int i16, Point point) {
        Point point2 = new Point();
        j4.f().getClass();
        if (j4.f87755h) {
            point2.set(ji1.e0.a(FloatBallView.f88109z2), ji1.w.k() + ji1.e0.a(ji1.c0.f280161m));
        } else {
            point2.set((i16 - point.x) - ji1.e0.a(FloatBallView.f88109z2), ji1.w.k() + ji1.e0.a(ji1.c0.f280161m));
        }
        Integer numValueOf = Integer.valueOf(i16);
        j4.f().getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "getFloatBallPositionForAnimation viewWidth: %s, dockLeft: %s, ballSize: %s, position:[%s, %s]", numValueOf, Boolean.valueOf(j4.f87755h), point, Integer.valueOf(point2.x), Integer.valueOf(point2.y));
        return point2;
    }

    public final void O0(BallInfo ballInfo, int i16, Bundle bundle) {
        String strE = ballInfo.e();
        ResultReceiver resultReceiver = (ResultReceiver) ((ConcurrentHashMap) this.f87807f).get(strE);
        if (resultReceiver != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "notifyResultReceiver, event:%s, ballInfoHashKey:%s, receiver:%s", Integer.valueOf(i16), strE, Integer.valueOf(resultReceiver.hashCode()));
            if (bundle == null) {
                bundle = new Bundle();
            }
            resultReceiver.send(i16, bundle);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0074  */
    @Override // zh1.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P(com.tencent.mm.plugin.ball.model.BallInfo r6) {
        /*
            r5 = this;
            java.util.List r0 = r5.f87802a
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            boolean r0 = r0.contains(r6)
            java.lang.String r1 = "MicroMsg.FloatBallService"
            r2 = 0
            if (r0 == 0) goto Ldf
            java.util.List r0 = r5.f87802a
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            r0.remove(r6)
            com.tencent.mm.plugin.ball.service.j4 r0 = com.tencent.mm.plugin.ball.service.j4.f()
            r0.j(r6)
            java.util.List r0 = r5.f87802a
            java.util.concurrent.CopyOnWriteArrayList r0 = (java.util.concurrent.CopyOnWriteArrayList) r0
            boolean r0 = r0.isEmpty()
            com.tencent.mm.plugin.ball.service.h.d(r6, r0)
            java.util.List r0 = r5.f87802a
            r3 = 4
            com.tencent.mm.plugin.ball.service.i.c(r6, r0, r3)
            java.lang.String r0 = "removeBallInfo, existed:true, ballInfo:%s"
            java.lang.Object[] r3 = new java.lang.Object[]{r6}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r3)
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r5.f87823v
            if (r0 == 0) goto L4a
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r5.f87823v
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto L4a
            java.lang.String r0 = "removeBallInfo, remove last enteredBallInfo"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r5.f87823v = r2
        L4a:
            com.tencent.mm.plugin.ball.ui.q0 r0 = com.tencent.mm.plugin.ball.ui.q0.e()
            java.util.List r1 = r5.f87802a
            java.util.concurrent.CopyOnWriteArrayList r1 = (java.util.concurrent.CopyOnWriteArrayList) r1
            int r1 = r1.size()
            r0.getClass()
            r3 = 1
            if (r1 != 0) goto L74
            boolean r1 = r0.f()
            if (r1 == 0) goto L74
            int r1 = r6.H
            if (r1 == 0) goto L6c
            boolean r1 = r6.f87633J
            if (r1 != 0) goto L6c
            r1 = r3
            goto L6d
        L6c:
            r1 = 0
        L6d:
            if (r1 == 0) goto L74
            boolean r1 = r6.f87647t
            r0.f87930e = r1
            goto L94
        L74:
            boolean r1 = ji1.w.s(r6)
            if (r1 == 0) goto L94
            com.tencent.mm.plugin.ball.ui.f0 r1 = new com.tencent.mm.plugin.ball.ui.f0
            r1.<init>(r0)
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r0 != r4) goto L8d
            r1.run()
            goto L94
        L8d:
            rd5.u0 r0 = rd5.t0.f344539d
            rd5.t0 r0 = (rd5.t0) r0
            r0.B(r1)
        L94:
            r5.T0(r3)
            r0 = 3
            r5.O0(r6, r0, r2)
            r5.R0(r6)
            java.lang.Class<mx2.i> r0 = mx2.i.class
            bv4.m r0 = bv4.n0.c(r0)
            mx2.i r0 = (mx2.i) r0
            java.lang.String r1 = r6.f87637g
            r0.O7(r1)
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r5.f87808g
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto Lb5
            r5.f87808g = r2
        Lb5:
            boolean r0 = ji1.w.s(r6)
            if (r0 == 0) goto Lc6
            rd5.u0 r0 = rd5.t0.f344539d
            ji1.h r1 = ji1.h.f280181d
            java.lang.String r2 = "MicroMsg.FloatBallCollapseHelper"
            rd5.t0 r0 = (rd5.t0) r0
            r0.h(r1, r2)
        Lc6:
            com.tencent.mm.plugin.ball.service.g r0 = com.tencent.mm.plugin.ball.service.g.f87734a
            java.lang.String r6 = r6.e()
            java.lang.String r1 = "generateHashKey(...)"
            kotlin.jvm.internal.o.f(r6, r1)
            java.lang.String r6 = r0.a(r6)
            boolean r0 = com.tencent.mm.vfs.w6.k(r6)
            if (r0 == 0) goto Le5
            com.tencent.mm.vfs.w6.h(r6)
            goto Le5
        Ldf:
            java.lang.String r6 = "removeBallInfo, existed:false"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r2)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.service.s.P(com.tencent.mm.plugin.ball.model.BallInfo):void");
    }

    public final void P0(BallInfo ballInfo, int i16) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", ballInfo.f87634d);
        bundle.putString("key", ballInfo.f87637g);
        O0(ballInfo, i16, bundle);
    }

    @Override // zh1.x
    public void Q(BallInfo ballInfo) {
        BallInfo ballInfoP0 = p0(ballInfo);
        if (ballInfoP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallInfo, existed:false", null);
            return;
        }
        ballInfoP0.n(ballInfo);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallInfo, existed:true, ballInfo:%s", ballInfoP0);
        N0();
        if (ballInfo.f87643p == ballInfoP0.f87643p) {
            c(ballInfo);
        }
    }

    public void Q0(BallInfo ballInfo, int i16, int i17, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", ballInfo.f87634d);
        bundle2.putString("key", ballInfo.f87637g);
        bundle2.putInt("function_type", i17);
        if (bundle != null) {
            bundle2.putBundle("function_param", bundle);
        }
        O0(ballInfo, i16, bundle2);
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x00fe  */
    @Override // zh1.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void R(long r11, zh1.v r13) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.service.s.R(long, zh1.v):void");
    }

    public final void R0(BallInfo ballInfo) {
        SparseArray sparseArray = this.f87805d;
        Set set = (Set) sparseArray.get(ballInfo.f87634d);
        if (ji1.w.a(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.c0) it.next()).w0(ballInfo);
            }
        }
        zq.g.c(zh1.a0.class, Integer.valueOf(ballInfo.f87634d), new t(this, ballInfo));
        Set set2 = (Set) sparseArray.get(0);
        if (ji1.w.a(set2)) {
            Iterator it5 = set2.iterator();
            while (it5.hasNext()) {
                ((zh1.c0) it5.next()).w0(ballInfo);
            }
        }
        zq.g.c(zh1.a0.class, 0, new u(this, ballInfo));
    }

    @Override // zh1.x
    public void S(float f16) {
        FloatBallView floatBallView;
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar == null || (floatBallView = nVar.f87901c) == null || !nVar.f87908j) {
            return;
        }
        floatBallView.setFloatBallAlpha(f16);
    }

    public final void S0(BallInfo ballInfo, boolean z16) {
        BallInfo ballInfoP0 = p0(ballInfo);
        if (ballInfoP0 == null) {
            Object[] objArr = new Object[2];
            objArr[0] = ballInfo != null ? ballInfo.e() : "null";
            objArr[1] = Boolean.valueOf(z16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onEnterBallInfoPage, no this ball info:%s, withFloatBall: %s", objArr);
            return;
        }
        boolean z17 = x8.f182599a;
        ballInfoP0.B = System.currentTimeMillis();
        this.f87823v = ballInfoP0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onEnterBallInfoPage, set lastEnteredBallInfo:%s, withFloatBall: %s", this.f87823v.e(), Boolean.valueOf(z16));
        T0(z16);
    }

    @Override // zh1.x
    public void T(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "markForceHideAllFloatBall %b", Boolean.valueOf(z16));
        this.f87812k = z16;
        com.tencent.mm.plugin.ball.ui.q0.e().f87931f = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T0(boolean r9) {
        /*
            r8 = this;
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r8.f87823v
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r8.p0(r0)
            r1 = 0
            r2 = 1
            java.lang.String r3 = "MicroMsg.FloatBallService"
            if (r0 == 0) goto Lc4
            java.util.List r4 = r8.f87802a
            boolean r4 = ji1.w.a(r4)
            if (r4 == 0) goto Lc4
            java.util.List r4 = r8.f87802a
            boolean r5 = ji1.w.a(r4)
            if (r5 == 0) goto L36
            java.util.concurrent.CopyOnWriteArrayList r4 = (java.util.concurrent.CopyOnWriteArrayList) r4
            java.util.Iterator r4 = r4.iterator()
        L22:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L36
            java.lang.Object r5 = r4.next()
            com.tencent.mm.plugin.ball.model.BallInfo r5 = (com.tencent.mm.plugin.ball.model.BallInfo) r5
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L22
            r4 = r2
            goto L37
        L36:
            r4 = r1
        L37:
            r5 = 0
            if (r4 == 0) goto La0
            java.lang.String r4 = "recheckBallInfoList, has other balls, hidden current ball info"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)
            com.tencent.mm.plugin.ball.ui.q0 r4 = com.tencent.mm.plugin.ball.ui.q0.e()
            com.tencent.mm.plugin.ball.ui.n r4 = r4.f87929d
            if (r4 == 0) goto L50
            boolean r4 = r4.c()
            if (r4 == 0) goto L50
            r4 = r2
            goto L51
        L50:
            r4 = r1
        L51:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r9)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r7}
            java.lang.String r7 = "recheckBallInfoList, canNotShowFloatBall:%s, withFloatBall:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r6)
            if (r4 != 0) goto L6c
            if (r9 == 0) goto L6c
            r9 = 1065353216(0x3f800000, float:1.0)
            r8.l(r0, r9)
        L6c:
            java.util.List r9 = r8.f87802a
            java.util.concurrent.CopyOnWriteArrayList r9 = (java.util.concurrent.CopyOnWriteArrayList) r9
            java.util.Iterator r9 = r9.iterator()
        L74:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto Ldb
            java.lang.Object r3 = r9.next()
            com.tencent.mm.plugin.ball.model.BallInfo r3 = (com.tencent.mm.plugin.ball.model.BallInfo) r3
            boolean r4 = ji1.w.q(r3)
            if (r4 == 0) goto L97
            boolean r4 = r3.f87633J
            if (r4 == 0) goto L97
            boolean r4 = r3.equals(r0)
            if (r4 != 0) goto L97
            r3.f87633J = r1
            r4 = 4
            r8.O0(r3, r4, r5)
            goto L74
        L97:
            boolean r4 = r3.equals(r0)
            if (r4 == 0) goto L74
            r3.f87633J = r2
            goto L74
        La0:
            java.util.List r9 = r8.f87802a
            boolean r9 = ji1.w.b(r9, r0)
            if (r9 == 0) goto Ldb
            java.lang.String r9 = "recheckBallInfoList, no other balls, make float ball transparent"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r5)
            boolean r9 = ji1.w.q(r0)
            if (r9 == 0) goto Lbd
            boolean r9 = r8.U()
            if (r9 == 0) goto Lbd
            r0.f87633J = r2
            goto Ldb
        Lbd:
            r0.f87633J = r1
            r9 = 0
            r8.l(r0, r9)
            goto Ldb
        Lc4:
            java.lang.Object[] r9 = new java.lang.Object[r2]
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r8.f87823v
            if (r0 == 0) goto Ld1
            com.tencent.mm.plugin.ball.model.BallInfo r0 = r8.f87823v
            java.lang.String r0 = r0.e()
            goto Ld3
        Ld1:
            java.lang.String r0 = "null"
        Ld3:
            r9[r1] = r0
            java.lang.String r0 = "recheckBallInfoList, last enteredBallInfo:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r9)
        Ldb:
            r8.N0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.service.s.T0(boolean):void");
    }

    @Override // zh1.x
    public boolean U() {
        return ji1.u.f280201a.a();
    }

    public final void U0(BallInfo ballInfo) {
        BallInfo ballInfoP0 = p0(ballInfo);
        if (ballInfoP0 == null || !ballInfoP0.I) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "removeAppBrandPassiveBallInfo, remove existedBallInfo:%s", ballInfoP0);
        ballInfoP0.M.f87677m = 10;
        P(ballInfoP0);
    }

    @Override // zh1.x
    public void V() {
        z5.b(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.l73);
    }

    public void V0(BallInfo ballInfo, BallInfo ballInfo2) {
        if (!((CopyOnWriteArrayList) this.f87802a).contains(ballInfo) || ((CopyOnWriteArrayList) this.f87802a).contains(ballInfo2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallService", "replacedBalInfo invalid", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "replaceBallInfo, replaced.type: %s, target.type: %s", Integer.valueOf(ballInfo.f87634d), Integer.valueOf(ballInfo2.f87634d));
        if (ji1.w.s(ballInfo)) {
            com.tencent.mm.plugin.ball.ui.q0.e().b();
            ballInfo.f87638h = null;
        }
        ((CopyOnWriteArrayList) this.f87802a).remove(ballInfo);
        j4.f().j(ballInfo);
        h.d(ballInfo, ((CopyOnWriteArrayList) this.f87802a).isEmpty());
        i.c(ballInfo, this.f87802a, 4);
        if (this.f87823v != null && this.f87823v.equals(ballInfo)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "replacedBallInfo, remove last enteredBallInfo", null);
            this.f87823v = null;
        }
        ((mx2.i) bv4.n0.c(mx2.i.class)).O7(ballInfo.f87637g);
        if (ballInfo.equals(this.f87808g)) {
            this.f87808g = null;
        }
        O0(ballInfo, 3, null);
        R0(ballInfo);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ballInfo2.B = jCurrentTimeMillis;
        ballInfo2.C = jCurrentTimeMillis;
        BallReportInfo ballReportInfo = ballInfo2.M;
        ballReportInfo.f87677m = -1;
        if (ballInfo2.f87634d != 20) {
            ballReportInfo.f87671d = (ballInfo2.I && ballReportInfo.f87671d == 0) ? 3 : ballReportInfo.f87671d;
        } else {
            int i16 = ballReportInfo.f87671d;
            if (i16 == 0) {
                i16 = 5;
            }
            ballReportInfo.f87671d = i16;
        }
        ((CopyOnWriteArrayList) this.f87802a).add(ballInfo2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "replacedBallInfo addBallInfo, existed:false, ballInfo:%s", ballInfo2);
        if (!ballInfo2.L) {
            h.a(ballInfo2, this.f87802a);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("type", ballInfo2.f87634d);
        bundle.putString("key", ballInfo2.f87637g);
        J0(1, bundle);
        I0(ballInfo2);
        ((mx2.i) bv4.n0.c(mx2.i.class)).ed(ballInfo2);
        int i17 = ballInfo.f87634d;
        if (i17 == 20) {
            i17 = ballInfo.f87635e;
        }
        SparseArray sparseArray = this.f87805d;
        Set set = (Set) sparseArray.get(i17);
        if (ji1.w.a(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.c0) it.next()).v0(ballInfo, ballInfo2);
            }
        }
        Integer numValueOf = Integer.valueOf(ballInfo.f87634d);
        Iterator it5 = ((zq.e) ((zq.c) zq.g.f(zh1.a0.class)).all()).iterator();
        while (true) {
            zq.f fVar = (zq.f) it5;
            if (!fVar.hasNext()) {
                break;
            }
            zq.q qVar = (zq.q) fVar.next();
            if (qVar.hasKey(numValueOf) && zq.g.d(zq.g.f446839c, qVar)) {
                ((zh1.a0) ((zq.n) qVar.get())).v0(ballInfo, ballInfo2);
            }
        }
        Set set2 = (Set) sparseArray.get(0);
        if (ji1.w.a(set2)) {
            Iterator it6 = set2.iterator();
            while (it6.hasNext()) {
                ((zh1.c0) it6.next()).v0(ballInfo, ballInfo2);
            }
        }
        Iterator it7 = ((zq.e) ((zq.c) zq.g.f(zh1.a0.class)).all()).iterator();
        while (true) {
            zq.f fVar2 = (zq.f) it7;
            if (!fVar2.hasNext()) {
                break;
            }
            zq.q qVar2 = (zq.q) fVar2.next();
            if (qVar2.hasKey(0) && zq.g.d(zq.g.f446839c, qVar2)) {
                ((zh1.a0) ((zq.n) qVar2.get())).v0(ballInfo, ballInfo2);
            }
        }
        T0(true);
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        q0VarE.getClass();
        ah0.v.W(new com.tencent.mm.plugin.ball.ui.j0(q0VarE, true));
        if (ji1.w.s(ballInfo2)) {
            ((rd5.t0) rd5.t0.f344539d).h(new ji1.g(ballInfo2), "MicroMsg.FloatBallCollapseHelper");
        }
    }

    @Override // zh1.x
    public void W(BallInfo ballInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateCustomViewInMMProcess", null);
        com.tencent.mm.sdk.platformtools.x3.h(new c0(this, ballInfo));
    }

    public final void W0(boolean z16, boolean z17, AnimatorListenerAdapter animatorListenerAdapter) {
        BallInfo ballInfo;
        if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resumeFloatBall, no float window permission", null);
            List list = this.f87802a;
            if (ji1.w.a(list)) {
                Iterator it = ((CopyOnWriteArrayList) list).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ballInfo = null;
                        break;
                    } else {
                        ballInfo = (BallInfo) it.next();
                        if (ballInfo.f87634d == 7) {
                            break;
                        }
                    }
                }
                if (ballInfo != null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "removeLocationBackgroundBallInfoIfNeed, removed", null);
                    P(ballInfo);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "removeLocationBackgroundBallInfoIfNeed, ignore", null);
                }
            }
            com.tencent.mm.plugin.ball.ui.q0.e().c();
            this.f87810i = false;
            ((CopyOnWriteArrayList) this.f87802a).clear();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "ballinfo clear2", null);
            j4 j4VarF = j4.f();
            synchronized (j4VarF) {
                com.tencent.mm.sdk.platformtools.r4.H(j4VarF.d()).remove("balls");
            }
            N0();
            return;
        }
        if (this.f87810i) {
            if (this.f87811j && !l0()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resumeFloatBall, has marked no float ball page, ignore resuming", null);
                return;
            }
            if (this.f87812k) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resumeFloatBall, has marked forceHideAllFloatBall, ignore resuming", null);
                return;
            }
            if (this.f87814m) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resumeFloatBall, hasHideForKeyboardHeightChange, ignore resuming", null);
                return;
            }
            BallInfo ballInfoP0 = p0(this.f87823v);
            if (!((ballInfoP0 == null || !ji1.w.a(this.f87802a)) ? false : ji1.w.b(this.f87802a, ballInfoP0))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resumeFloatBall not singleBallInfoCondition, withAnimation:%s", Boolean.valueOf(z16));
                com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
                q0VarE.getClass();
                com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.o0(q0VarE, z16, z17, animatorListenerAdapter));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resumeFloatBall singleBallInfoCondition, withAnimation:false", null);
            com.tencent.mm.plugin.ball.ui.q0 q0VarE2 = com.tencent.mm.plugin.ball.ui.q0.e();
            q0VarE2.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.o0(q0VarE2, false, z17, animatorListenerAdapter));
            S0(this.f87823v, true);
        }
    }

    @Override // zh1.x
    public boolean X() {
        List list = this.f87802a;
        if (ji1.w.a(list)) {
            Iterator it = ((CopyOnWriteArrayList) list).iterator();
            while (it.hasNext()) {
                BallInfo ballInfo = (BallInfo) it.next();
                if (!ballInfo.f87633J) {
                    if (ji1.w.p(ballInfo.H, 2048) || ji1.w.p(ballInfo.H, 4) || ji1.w.p(ballInfo.H, 8) || ji1.w.p(ballInfo.H, 512) || ji1.w.p(ballInfo.H, 1024)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean X0(int i16, int i17, boolean z16, boolean z17, boolean z18, AnimatorListenerAdapter animatorListenerAdapter) {
        FloatBallView floatBallView;
        boolean zL0 = l0();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallVisibilityByKbHeight needShowFloatBall: %b", Boolean.valueOf(zL0));
        if (!zL0 || this.f87821t || !this.f87814m) {
            int iMax = ji1.c0.f280150b + ji1.c0.f280161m + ji1.c0.f280163o;
            View view = this.f87822u;
            if (view != null) {
                iMax = Math.max(view.getMeasuredHeight(), iMax);
            }
            com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
            int iK = (nVar == null || (floatBallView = nVar.f87901c) == null) ? ji1.w.k() : floatBallView.getPositionY();
            boolean z19 = ((iK + iMax) + i16) + (z18 ? i17 : 0) >= this.f87820s && i16 > 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallVisibilityByKbHeight, ballPositionY:[%s, %s], keyboardHeight:%s, screenHeight:%s, extraHeight: %d, hide: %b, checkBottomShadow: %b, checkExtraHeight: %b", Integer.valueOf(iK), Integer.valueOf(iMax), Integer.valueOf(i16), Integer.valueOf(this.f87820s), Integer.valueOf(i17), Boolean.valueOf(z19), Boolean.valueOf(z17), Boolean.valueOf(z18));
            if (z19) {
                this.f87814m = true;
                G0(z16, animatorListenerAdapter);
                return true;
            }
            if (!this.f87814m) {
                return false;
            }
            this.f87814m = false;
            W0(z16, true, animatorListenerAdapter);
            return true;
        }
        this.f87814m = false;
        View view2 = this.f87822u;
        if (view2 != null) {
            if (!(view2 instanceof FloatBallView ? ((FloatBallView) view2).a0() : false)) {
                View view3 = this.f87822u;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/ball/service/FloatBallService", "updateBallVisibilityByKbHeight", "(IIZZZLandroid/animation/AnimatorListenerAdapter;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/ball/service/FloatBallService", "updateBallVisibilityByKbHeight", "(IIZZZLandroid/animation/AnimatorListenerAdapter;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f87822u;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/ball/service/FloatBallService", "updateBallVisibilityByKbHeight", "(IIZZZLandroid/animation/AnimatorListenerAdapter;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view4.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/ball/service/FloatBallService", "updateBallVisibilityByKbHeight", "(IIZZZLandroid/animation/AnimatorListenerAdapter;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                W0(z16, false, animatorListenerAdapter);
                return true;
            }
        }
        return false;
    }

    @Override // zh1.x
    public void Y() {
        M(false);
        H0(false);
        if (this.f87823v == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "fixFloatBallIfNeed, safe", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "fixFloatBallIfNeed, lastEnteredBallInfo:%s", this.f87823v);
            i(p0(this.f87823v));
        }
    }

    public final void Y0(int i16, int i17, boolean z16, boolean z17, AnimatorListenerAdapter animatorListenerAdapter) {
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        ContentFloatBallView contentFloatBallView = nVar != null ? nVar.f87903e : null;
        if (contentFloatBallView != null && contentFloatBallView.s()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateContentBallVisibilityByKbHeight keyboardHeight: %s, extraHeight: %s, withAnimation: %s, checkExtraHeight: %s, animatorListenerAdapter: %s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), Boolean.valueOf(z17), animatorListenerAdapter);
            if (!this.f87821t) {
                if (this.f87815n) {
                    this.f87815n = false;
                    if (contentFloatBallView.y()) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateContentBallVisibilityByKbHeight keyboard hide and try to showContentBall", null);
                    contentFloatBallView.K(true, false, animatorListenerAdapter);
                    return;
                }
                return;
            }
            int floatBallHeight = contentFloatBallView.getFloatBallHeight();
            int currentBallPositionY = contentFloatBallView.getCurrentBallPositionY();
            boolean z18 = ((currentBallPositionY + floatBallHeight) + i16) + (z17 ? i17 : 0) >= this.f87820s && i16 > 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateContentBallVisibilityByKbHeight, ballPositionY:[%s, %s], keyboardHeight:%s, screenHeight:%s, extraHeight: %d, hide: %b, checkExtraHeight: %b", Integer.valueOf(currentBallPositionY), Integer.valueOf(floatBallHeight), Integer.valueOf(i16), Integer.valueOf(this.f87820s), Integer.valueOf(i17), Boolean.valueOf(z18), Boolean.valueOf(z17));
            if (z18) {
                this.f87815n = true;
                contentFloatBallView.t(z16, animatorListenerAdapter);
            } else if (this.f87815n) {
                this.f87815n = false;
                contentFloatBallView.K(z16, false, animatorListenerAdapter);
            }
        }
    }

    @Override // zh1.x
    public boolean Z() {
        return this.f87812k;
    }

    public void Z0(BallInfo ballInfo) {
        if (this.f87808g == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallService", "updateMessageBall messageBallInfo is null and ignore", null);
            return;
        }
        if (p0(this.f87808g) == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallService", "updateMessageBall messageBallInfo not null but not added!!", null);
            return;
        }
        this.f87808g.n(ballInfo);
        this.f87808g.f87637g = ballInfo.f87637g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateMessageBall existed: true, and update %s", this.f87808g);
        Q(this.f87808g);
    }

    @Override // zh1.x
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onAccountRelease:%s", Integer.valueOf(hashCode()));
        A0(com.tencent.mm.plugin.ball.ui.q0.e());
        A0(j4.f());
        this.f87810i = false;
        com.tencent.mm.plugin.ball.ui.q0.e().c();
    }

    @Override // zh1.x
    public void a0(int i16, zh1.c0 c0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "addFloatBallInfoEventListener, type:%s", Integer.valueOf(i16));
        if (c0Var != null) {
            synchronized (this.f87805d) {
                Set hashSet = (Set) this.f87805d.get(i16);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f87805d.put(i16, hashSet);
                }
                hashSet.add(c0Var);
            }
        }
    }

    @Override // zh1.x
    public void b(BallInfo ballInfo) {
        wh1.b bVar;
        BaseFloatBallButtonView baseFloatBallButtonView;
        BallInfo ballInfo2;
        BallInfo ballInfoP0 = p0(ballInfo);
        if (ballInfoP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updatePlayButton, existed:false", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updatePlayButton, existed:true, ballInfo:%s", ballInfoP0);
        ballInfoP0.f87642o.a(ballInfo.f87642o);
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        if (q0VarE.f()) {
            com.tencent.mm.plugin.ball.ui.n nVar = q0VarE.f87929d;
            FloatBallView floatBallView = nVar.f87901c;
            if (floatBallView != null && (baseFloatBallButtonView = floatBallView.f88157z) != null && (ballInfo2 = floatBallView.F1) != null && ballInfo2 == ballInfoP0) {
                baseFloatBallButtonView.a(ballInfoP0);
            }
            FloatMenuView floatMenuView = nVar.f87902d;
            if (!(floatMenuView != null && floatMenuView.getVisibility() == 0) || (bVar = nVar.f87902d.f88169g) == null) {
                return;
            }
            ah0.v.W(new wh1.c(bVar, ballInfoP0));
        }
    }

    @Override // zh1.x
    public void b0(BallInfo ballInfo) {
        t0(ballInfo, true);
    }

    @Override // zh1.x
    public void c(BallInfo ballInfo) {
        FloatBallView floatBallView;
        BallInfo ballInfo2;
        BallInfo ballInfoP0 = p0(ballInfo);
        if (ballInfoP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallBlurInfo, existed:false", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallBlurInfo, existed:true, ballInfo:%s", ballInfoP0);
        BallInfo.BallBlurInfo ballBlurInfo = ballInfo.f87643p;
        BallInfo.BallBlurInfo ballBlurInfo2 = ballInfoP0.f87643p;
        ballBlurInfo2.getClass();
        ballBlurInfo2.f87654d = ballBlurInfo.f87654d;
        ballBlurInfo2.f87655e = ballBlurInfo.f87655e;
        ballBlurInfo2.f87656f = ballBlurInfo.f87656f;
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        if (!q0VarE.f() || (floatBallView = q0VarE.f87929d.f87901c) == null || floatBallView.f88154y == null || (ballInfo2 = floatBallView.E1) == null || ballInfo2 != ballInfoP0) {
            return;
        }
        floatBallView.x0(ballBlurInfo2);
        ji1.b.a(ballBlurInfo2, floatBallView.f88154y);
    }

    @Override // zh1.x
    public void c0(int i16) {
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar != null) {
            ji1.j.a(i16, nVar.f87901c);
            ji1.j.a(i16, nVar.f87903e);
        }
    }

    @Override // zh1.x
    public void d(zh1.g0 g0Var) {
        if (g0Var != null) {
            List list = this.f87802a;
            if (ji1.w.a(list)) {
                g0Var.a(new ArrayList(list));
            } else {
                g0Var.a(new ArrayList());
            }
        }
    }

    @Override // zh1.x
    public void d0(boolean z16) {
        FloatBallView floatBallView;
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar == null || (floatBallView = nVar.f87901c) == null || !nVar.f87908j) {
            return;
        }
        floatBallView.setFloatBallPageAnimating(z16);
    }

    @Override // zh1.x
    public void e(boolean z16) {
        H0(true);
        G0(z16, null);
    }

    @Override // zh1.x
    public void e0() {
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        q0VarE.getClass();
        ah0.v.W(new com.tencent.mm.plugin.ball.ui.i0(q0VarE, 2));
    }

    @Override // zh1.x
    public void f(BallInfo ballInfo, ResultReceiver resultReceiver) {
        if (ballInfo == null || resultReceiver == null) {
            return;
        }
        String strE = ballInfo.e();
        Map map = this.f87807f;
        ((ConcurrentHashMap) map).put(strE, resultReceiver);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "registerFloatBallEventReceiver, key:%s, receiver:%s, size: %s", strE, Integer.valueOf(resultReceiver.hashCode()), Integer.valueOf(((ConcurrentHashMap) map).size()));
    }

    @Override // zh1.x
    public boolean f0(BallInfo ballInfo) {
        if (p0(ballInfo) != null) {
            return true;
        }
        synchronized (this.f87802a) {
            if (ji1.w.l(this.f87802a) >= 5) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "canAddBallInfo, false", null);
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "canAddBallInfo, true", null);
            return true;
        }
    }

    @Override // zh1.x
    public void g(int i16) {
        this.f87820s = i16;
    }

    @Override // zh1.x
    public void g0(int i16, ji1.i0 i0Var) {
        if (i0Var != null) {
            synchronized (this.f87806e) {
                Set hashSet = (Set) this.f87806e.get(i16);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f87806e.put(i16, hashSet);
                }
                hashSet.add(i0Var);
            }
        }
    }

    @Override // zh1.x
    public void h(BallInfo ballInfo) {
        if (ballInfo != null) {
            h.a(ballInfo, this.f87802a);
        }
    }

    @Override // zh1.x
    public void h0(BallInfo ballInfo) {
        S0(ballInfo, false);
    }

    @Override // zh1.x
    public void i(BallInfo ballInfo) {
        Object[] objArr = new Object[1];
        objArr[0] = this.f87823v != null ? this.f87823v.e() : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onExitBallInfoPage, lastEnteredBallInfo:%s", objArr);
        this.f87823v = null;
        BallInfo ballInfoP0 = p0(ballInfo);
        if (ballInfoP0 == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onExitBallInfoPage, no this ball info", null);
            com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
            j0 j0Var = new j0(this, ballInfo);
            q0VarE.getClass();
            if (Looper.getMainLooper() == Looper.myLooper()) {
                q0VarE.d(true, j0Var);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.m0(q0VarE, true, j0Var));
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onExitBallInfoPage, ballInfo:%s", ballInfoP0);
        BallReportInfo ballReportInfo = ballInfoP0.M;
        int i16 = ballReportInfo.f87677m;
        if (i16 == -1) {
            ballReportInfo.f87677m = 0;
        } else if (i16 != -1) {
            if (!(i16 == 7 || i16 == 4 || i16 == 5 || i16 == 12 || i16 == 13)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallReportLogic", "minimizeBallReport unexpected opType:%d", Integer.valueOf(i16));
                ballReportInfo.f87677m = 6;
            }
            boolean z16 = x8.f182599a;
            h.c(ballInfoP0, ballReportInfo.f87677m, 0L, 0L, 0L, System.currentTimeMillis() - ballInfoP0.B, 0L);
        }
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar != null && nVar.c()) {
            com.tencent.mm.plugin.ball.ui.q0 q0VarE2 = com.tencent.mm.plugin.ball.ui.q0.e();
            j0 j0Var2 = new j0(this, ballInfo);
            q0VarE2.getClass();
            if (Looper.getMainLooper() == Looper.myLooper()) {
                q0VarE2.d(true, j0Var2);
            } else {
                com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.m0(q0VarE2, true, j0Var2));
            }
        } else if (!this.f87812k) {
            l(ballInfo, 1.0f);
        }
        if (ballInfoP0.f87633J) {
            ballInfoP0.f87633J = false;
            N0();
        }
    }

    @Override // zh1.x
    public void i0() {
        Bundle bundle;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onAccountInitialized:%s", Integer.valueOf(hashCode()));
        s(com.tencent.mm.plugin.ball.ui.q0.e());
        s(j4.f());
        this.f87810i = false;
        if (rg0.j1.a()) {
            j4.f().getClass();
            List<BallInfo> list = j4.f87751d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "restoreProcessNameWithFileType", null);
            if (list != null && list.size() != 0) {
                for (BallInfo ballInfo : list) {
                    if (ballInfo != null && ballInfo.f87634d == 4 && (bundle = ballInfo.G) != null) {
                        String string = bundle.getString("processName");
                        if (!x8.K0(string)) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "restore with process name: %s", string);
                            ballInfo.G.putString("processName", "");
                        }
                    }
                }
            }
            synchronized (this.f87802a) {
                if (!this.f87810i) {
                    ((CopyOnWriteArrayList) this.f87802a).clear();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "ballinfo clear1", null);
                    List listI = ji1.w.i(list);
                    ((CopyOnWriteArrayList) this.f87802a).addAll(listI);
                    Vector vector = (Vector) listI;
                    if (!vector.isEmpty()) {
                        Iterator it = vector.iterator();
                        while (it.hasNext()) {
                            BallInfo ballInfo2 = (BallInfo) it.next();
                            zq.g.c(zh1.a0.class, Integer.valueOf(ballInfo2.f87634d), new x(this, ballInfo2));
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "ballinfo add1, size:" + ((CopyOnWriteArrayList) this.f87802a).size(), null);
                    if (U()) {
                        ((CopyOnWriteArrayList) this.f87802a).addAll(ji1.w.d(list));
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "ballinfo add2, size:" + ((CopyOnWriteArrayList) this.f87802a).size(), null);
                    this.f87810i = true;
                    com.tencent.mm.sdk.platformtools.x3.i(new d0(this), 100L);
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "restoreDataFromStorage, account not ready", null);
        }
        B0(true);
    }

    @Override // zh1.x
    public boolean j() {
        return this.f87813l;
    }

    @Override // zh1.x
    public void j0(BallInfo ballInfo) {
        if (ballInfo != null) {
            if (this.f87809h == null) {
                this.f87809h = new BallInfo(20, ballInfo.f87637g, null);
            }
            this.f87809h.n(ballInfo);
            this.f87809h.f87637g = ballInfo.f87637g;
            this.f87809h.f87634d = 20;
            this.f87809h.f87636f = ballInfo.f87636f;
            this.f87809h.H = 256;
            this.f87809h.f87633J = false;
            this.f87809h.I = false;
            this.f87809h.D = System.currentTimeMillis();
            if (ballInfo.f87634d != 4 || this.f87809h.G == null || x8.K0(this.f87809h.G.getString("processName"))) {
                return;
            }
            this.f87809h.G.putString("processName", "");
        }
    }

    @Override // zh1.x
    public void k(BallInfo ballInfo, zh1.c0 c0Var) {
        boolean z16 = false;
        if ((ballInfo.f87634d == 6 && ballInfo.M.f87672e == 11) && !ji1.q.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "isAskForPermissionAlready, no permission & no ask for", null);
            return;
        }
        int i16 = ballInfo.f87634d;
        if (i16 == 7) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "shouldCheckPermissionWhenAddBallInfo, ignore for ballType: location", null);
        } else if (i16 == 17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "shouldCheckPermissionWhenAddBallInfo, ignore for ballType: appbrand_voip", null);
        } else if (i16 == 18) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "shouldCheckPermissionWhenAddBallInfo, ignore for ballType: audio_of_video_background_play", null);
        } else if (i16 == 33) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "shouldCheckPermissionWhenAddBallInfo, ignore for ballType: appbrand bluetooth", null);
        } else {
            z16 = true;
        }
        if (z16) {
            ji1.q.a(com.tencent.mm.sdk.platformtools.a3.f181960a, ballInfo.f87634d, true, new g0(this, ballInfo, c0Var), new h0(this, ballInfo));
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new i0(this, ballInfo, c0Var));
        }
    }

    @Override // zh1.x
    public List k0() {
        return this.f87802a;
    }

    @Override // zh1.x
    public void l(BallInfo ballInfo, float f16) {
        if (f16 == 1.0f || ji1.w.b(this.f87802a, ballInfo)) {
            com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
            q0VarE.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.k0(q0VarE, f16));
        }
    }

    @Override // zh1.x
    public boolean l0() {
        List list = this.f87802a;
        if (ji1.w.a(list)) {
            Iterator it = ((CopyOnWriteArrayList) list).iterator();
            while (it.hasNext()) {
                BallInfo ballInfo = (BallInfo) it.next();
                if (!ballInfo.f87633J) {
                    if (!ji1.w.s(ballInfo)) {
                        int i16 = ballInfo.f87634d;
                        if (i16 == 17 || i16 == 19) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // zh1.x
    public void m(BallInfo ballInfo) {
        if (ballInfo != null) {
            String strE = ballInfo.e();
            ResultReceiver resultReceiver = (ResultReceiver) ((ConcurrentHashMap) this.f87807f).remove(strE);
            Object[] objArr = new Object[2];
            objArr[0] = strE;
            objArr[1] = resultReceiver != null ? Integer.valueOf(resultReceiver.hashCode()) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "removeFloatBallEventReceiver, key:%s, receiver:%s", objArr);
        }
    }

    @Override // zh1.x
    public void m0() {
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        q0VarE.getClass();
        ah0.v.W(new com.tencent.mm.plugin.ball.ui.j0(q0VarE, false));
    }

    @Override // zh1.x
    public void n(int i16, int i17, boolean z16, long j16) {
        this.f87818q = i16;
        this.f87819r = i17;
        this.f87821t = z16;
        if (!com.tencent.mm.plugin.ball.ui.q0.e().f()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "KeyboardHeightChanged, no float ball", null);
            return;
        }
        Y0(i16, i17, true, this.f87818q != 0, null);
        if (z16) {
            T(true);
        } else {
            T(false);
        }
        if (j16 != 0) {
            com.tencent.mm.sdk.platformtools.x3.i(new e0(this, i16, i17), j16);
        } else {
            X0(i16, i17, true, true, this.f87818q != 0, null);
        }
    }

    @Override // zh1.x
    public void n0(int i16, zh1.c0 c0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "removeFloatBallInfoEventListener, type:%s", Integer.valueOf(i16));
        if (c0Var != null) {
            synchronized (this.f87805d) {
                Set set = (Set) this.f87805d.get(i16);
                if (set != null) {
                    set.remove(c0Var);
                }
            }
        }
    }

    @Override // zh1.x
    public void o(boolean z16) {
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        y yVar = new y(this);
        q0VarE.getClass();
        if (Looper.getMainLooper() == Looper.myLooper()) {
            q0VarE.d(z16, yVar);
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.m0(q0VarE, z16, yVar));
        }
    }

    @Override // zh1.x
    public void o0() {
        this.f87822u = null;
    }

    @Override // zh1.x
    public void p() {
        j4 j4VarF = j4.f();
        synchronized (j4VarF) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallStorage", "clearFloatBallStorage", null);
            com.tencent.mm.sdk.platformtools.r4.H(j4VarF.d()).clear();
        }
    }

    @Override // zh1.x
    public BallInfo p0(BallInfo ballInfo) {
        synchronized (this.f87802a) {
            if (!((CopyOnWriteArrayList) this.f87802a).contains(ballInfo)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "getBallInfo, existed:false", null);
                return null;
            }
            int iIndexOf = ((CopyOnWriteArrayList) this.f87802a).indexOf(ballInfo);
            if (iIndexOf < 0 || iIndexOf >= ((CopyOnWriteArrayList) this.f87802a).size()) {
                return null;
            }
            try {
                BallInfo ballInfo2 = (BallInfo) ((CopyOnWriteArrayList) this.f87802a).get(iIndexOf);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "getBallInfo, existed:true, responseBallInfo:%s", ballInfo2);
                return ballInfo2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FloatBallService", e16, "getBallInfo exception", new Object[0]);
                return null;
            }
        }
    }

    @Override // zh1.x
    public void q(boolean z16) {
        FloatBallView floatBallView;
        WxShadowLinearLayout wxShadowLinearLayout;
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar == null || (floatBallView = nVar.f87901c) == null || !nVar.f87908j || (wxShadowLinearLayout = floatBallView.f88151x) == null) {
            return;
        }
        wxShadowLinearLayout.setAlpha(z16 ? 1.0f : 0.0f);
    }

    @Override // zh1.x
    public void q0(boolean z16) {
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar != null) {
            FloatBallView floatBallView = nVar.f87901c;
            if (floatBallView != null) {
                floatBallView.setEnableClick(z16);
            }
            ContentFloatBallView contentFloatBallView = nVar.f87903e;
            if (contentFloatBallView != null) {
                contentFloatBallView.setEnableClick(z16);
            }
        }
    }

    @Override // zh1.x
    public BallSizeAndPosInfo r(BallInfo ballInfo) {
        FloatBallView floatBallView;
        ji1.c cVar;
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        ji1.c cVar2 = ji1.g0.f280180b;
        Point currentCustomBallSize = null;
        BallSizeAndPosInfo ballSizeAndPosInfo = (kotlin.jvm.internal.o.b(cVar2 != null ? cVar2.f280147a : null, ballInfo) && (cVar = ji1.g0.f280180b) != null) ? cVar.f280148b : null;
        if (ballSizeAndPosInfo != null) {
            ji1.g0.f280180b = null;
            return ballSizeAndPosInfo;
        }
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar != null && (floatBallView = nVar.f87901c) != null) {
            currentCustomBallSize = floatBallView.getCurrentCustomBallSize();
        }
        return new BallSizeAndPosInfo(currentCustomBallSize, E());
    }

    @Override // zh1.x
    public void r0(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "markWechatInForeground, foreground:%s", Boolean.valueOf(z16));
        this.f87816o = z16;
        if (this.f87813l) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "markWechatInForeground, has marked QB file view page, mark Wechat in foreground", null);
            com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
            q0VarE.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.h0(q0VarE, true));
        } else {
            com.tencent.mm.plugin.ball.ui.q0 q0VarE2 = com.tencent.mm.plugin.ball.ui.q0.e();
            q0VarE2.getClass();
            com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.h0(q0VarE2, z16));
        }
        if (this.f87816o) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resetReadyStatusBallInfo", null);
        this.f87809h = null;
    }

    @Override // zh1.x
    public void s(zh1.b0 b0Var) {
        ((CopyOnWriteArraySet) this.f87803b).add(b0Var);
    }

    @Override // zh1.x
    public void s0(BallInfo ballInfo) {
        S0(ballInfo, true);
    }

    @Override // zh1.x
    public void t(int i16) {
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        if (nVar != null) {
            nVar.m(i16);
        }
    }

    @Override // zh1.x
    public void t0(BallInfo ballInfo, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "clickBallInfo, ballInfo:%s enterPage:%s", ballInfo, Boolean.valueOf(z16));
        BallReportInfo ballReportInfo = ballInfo.M;
        int i16 = ballReportInfo.f87677m;
        if (!(i16 == 1 || i16 == 2 || i16 == 3)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallReportLogic", "activeBallTypeReport unexpected opType:%d", Integer.valueOf(i16));
            ballReportInfo.f87677m = 3;
        }
        boolean z17 = x8.f182599a;
        h.c(ballInfo, ballReportInfo.f87677m, System.currentTimeMillis() - ballInfo.B, 0L, 0L, 0L, 0L);
        if (z16) {
            S0(ballInfo, true);
        }
        i.c(ballInfo, this.f87802a, 1);
        int i17 = ballInfo.f87634d;
        if (i17 == 20) {
            i17 = ballInfo.f87635e;
        }
        SparseArray sparseArray = this.f87805d;
        Set set = (Set) sparseArray.get(i17);
        if (ji1.w.a(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.c0) it.next()).k0(ballInfo);
            }
        }
        Integer numValueOf = Integer.valueOf(i17);
        for (zq.q qVar : ((zq.c) zq.g.f(zh1.a0.class)).all()) {
            if (qVar.hasKey(numValueOf) && zq.g.d(zq.g.f446839c, qVar)) {
                ((zh1.a0) ((zq.n) qVar.get())).k0(ballInfo);
            }
        }
        Set set2 = (Set) sparseArray.get(0);
        if (ji1.w.a(set2)) {
            Iterator it5 = set2.iterator();
            while (it5.hasNext()) {
                ((zh1.c0) it5.next()).k0(ballInfo);
            }
        }
        for (zq.q qVar2 : ((zq.c) zq.g.f(zh1.a0.class)).all()) {
            if (qVar2.hasKey(0) && zq.g.d(zq.g.f446839c, qVar2)) {
                ((zh1.a0) ((zq.n) qVar2.get())).k0(ballInfo);
            }
        }
    }

    @Override // zh1.x
    public boolean u(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        if (!com.tencent.mm.plugin.ball.ui.q0.e().f()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateContentBallVisibilityByPosition, no float ball", null);
            return false;
        }
        if (this.f87821t) {
            Y0(this.f87818q, this.f87819r, z16, false, animatorListenerAdapter);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateContentBallVisibilityByPosition keyboard not show and ignore", null);
        return false;
    }

    @Override // zh1.x
    public Set u0() {
        return this.f87804c;
    }

    @Override // zh1.x
    public void v(BallInfo ballInfo) {
        k(ballInfo, null);
    }

    @Override // zh1.x
    public boolean v0() {
        return this.f87811j;
    }

    @Override // zh1.x
    public boolean w(boolean z16, AnimatorListenerAdapter animatorListenerAdapter) {
        if (!com.tencent.mm.plugin.ball.ui.q0.e().f()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallVisibilityByPosition, no float ball", null);
            return false;
        }
        if (this.f87821t) {
            return X0(this.f87818q, this.f87819r, z16, false, false, animatorListenerAdapter);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "updateBallVisibilityByPosition keyboard not show and ignore", null);
        return false;
    }

    @Override // zh1.x
    public void w0(BallInfo ballInfo) {
        if (!((CopyOnWriteArrayList) this.f87802a).contains(ballInfo)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "exposeBallInfo, existed:false", null);
            return;
        }
        SparseArray sparseArray = this.f87805d;
        Set set = (Set) sparseArray.get(ballInfo.f87634d);
        if (ji1.w.a(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zh1.c0) it.next()).M(ballInfo);
            }
        }
        zq.g.c(zh1.a0.class, Integer.valueOf(ballInfo.f87634d), new v(this, ballInfo));
        Set set2 = (Set) sparseArray.get(0);
        if (ji1.w.a(set2)) {
            Iterator it5 = set2.iterator();
            while (it5.hasNext()) {
                ((zh1.c0) it5.next()).M(ballInfo);
            }
        }
        zq.g.c(zh1.a0.class, 0, new w(this, ballInfo));
    }

    @Override // zh1.x
    public void x(boolean z16) {
        H0(false);
        B0(z16);
    }

    @Override // zh1.x
    public void x0(BallInfo info, Bitmap bitmap) {
        g gVar = g.f87734a;
        kotlin.jvm.internal.o.g(info, "info");
        String strE = info.e();
        kotlin.jvm.internal.o.f(strE, "generateHashKey(...)");
        gVar.c(bitmap, gVar.a(strE));
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.w0
    public void y(List list, AppBrandBackgroundRunningOperationParcel appBrandBackgroundRunningOperationParcel, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onBackgroundRunningAppChanged, operation:%s, change:%s", appBrandBackgroundRunningOperationParcel, Integer.valueOf(i16));
        if (i16 == 0) {
            return;
        }
        int i17 = appBrandBackgroundRunningOperationParcel.f72518g;
        if (i17 != 2 && i17 != 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "onBackgroundRunningAppChanged, operation ignored", null);
            return;
        }
        if ((appBrandBackgroundRunningOperationParcel.f72517f & 2) > 0) {
            BallInfo ballInfo = new BallInfo(7, ji1.n.b(appBrandBackgroundRunningOperationParcel.f72515d, appBrandBackgroundRunningOperationParcel.f72516e), null);
            ballInfo.f87636f = 2;
            U0(ballInfo);
        }
        if ((appBrandBackgroundRunningOperationParcel.f72517f & 4) > 0) {
            BallInfo ballInfo2 = new BallInfo(17, String.format(Locale.US, "%s#%d", appBrandBackgroundRunningOperationParcel.f72515d, Integer.valueOf(appBrandBackgroundRunningOperationParcel.f72516e)), null);
            ballInfo2.f87636f = 2;
            U0(ballInfo2);
        }
        if ((appBrandBackgroundRunningOperationParcel.f72517f & 8) > 0) {
            BallInfo ballInfo3 = new BallInfo(18, ji1.n.a(appBrandBackgroundRunningOperationParcel.f72515d, appBrandBackgroundRunningOperationParcel.f72516e), null);
            ballInfo3.f87636f = 2;
            U0(ballInfo3);
        }
        if ((appBrandBackgroundRunningOperationParcel.f72517f & 16) > 0) {
            BallInfo ballInfo4 = new BallInfo(19, ji1.n.a(appBrandBackgroundRunningOperationParcel.f72515d, appBrandBackgroundRunningOperationParcel.f72516e), null);
            ballInfo4.f87636f = 2;
            U0(ballInfo4);
        }
        if ((appBrandBackgroundRunningOperationParcel.f72517f & 32) > 0) {
            BallInfo ballInfo5 = new BallInfo(33, ji1.n.a(appBrandBackgroundRunningOperationParcel.f72515d, appBrandBackgroundRunningOperationParcel.f72516e), null);
            ballInfo5.f87636f = 2;
            U0(ballInfo5);
        }
        if ((appBrandBackgroundRunningOperationParcel.f72517f & 64) > 0) {
            BallInfo ballInfo6 = new BallInfo(40, ji1.n.a(appBrandBackgroundRunningOperationParcel.f72515d, appBrandBackgroundRunningOperationParcel.f72516e), null);
            ballInfo6.f87636f = 3;
            U0(ballInfo6);
        }
    }

    @Override // zh1.x
    public void y0(BallInfo ballInfo, zh1.w wVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "initCustomViewInMMProcess", null);
        com.tencent.mm.sdk.platformtools.x3.h(new b0(this, ballInfo, wVar));
    }

    @Override // zh1.x
    public void z(boolean z16) {
        G0(z16, null);
    }

    @Override // zh1.x
    public void z0() {
        synchronized (this.f87802a) {
            List listD = ji1.w.d(this.f87802a);
            BallInfo ballInfo = null;
            if (ji1.w.a(listD)) {
                Iterator it = ((Vector) listD).iterator();
                while (it.hasNext()) {
                    BallInfo ballInfo2 = (BallInfo) it.next();
                    if (ballInfo == null || ballInfo2.B < ballInfo.B) {
                        ballInfo = ballInfo2;
                    }
                }
            }
            if (ballInfo != null) {
                P(ballInfo);
            }
        }
    }
}
