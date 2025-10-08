package qi0;

import ah0.v;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.PowerManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.live.core.mini.AbsLiveMiniView;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import vt.i0;
import wt.e0;
import xh0.x;

/* loaded from: classes13.dex */
public final class n implements x {

    /* renamed from: a */
    public final a f337205a;

    /* renamed from: b */
    public final oh5.g f337206b;

    /* renamed from: c */
    public final PowerManager.WakeLock f337207c;

    /* renamed from: d */
    public final Intent f337208d;

    /* renamed from: e */
    public AbsLiveMiniView f337209e;

    /* renamed from: f */
    public final FrameLayout f337210f;

    /* renamed from: g */
    public q f337211g;

    /* renamed from: h */
    public View f337212h;

    /* renamed from: i */
    public boolean f337213i;

    /* renamed from: j */
    public View f337214j;

    /* renamed from: k */
    public boolean f337215k;

    /* renamed from: l */
    public Bitmap f337216l;

    /* renamed from: m */
    public final j f337217m;

    public n(a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f337205a = callback;
        this.f337206b = oh5.h.a(i.f337198d);
        this.f337208d = new Intent();
        this.f337210f = new FrameLayout(a3.f181960a);
        m2.o("MicroMsg.LiveCoreMini", "dl: LiveMiniManager acquire wake lock", new Object[0]);
        Object systemService = a3.f181960a.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(536870922, "MicroMsg.LiveCoreMini");
        kotlin.jvm.internal.o.f(wakeLockNewWakeLock, "newWakeLock(...)");
        this.f337207c = wakeLockNewWakeLock;
        if (!wakeLockNewWakeLock.isHeld()) {
            m2.j("MicroMsg.LiveCoreMini", "acquire wakeLock", null);
            ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/live/core/mini/LiveMiniManager", "<init>", "(Lcom/tencent/mm/live/core/mini/IliveMiniCallback;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLockNewWakeLock.acquire();
            ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/live/core/mini/LiveMiniManager", "<init>", "(Lcom/tencent/mm/live/core/mini/IliveMiniCallback;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        }
        this.f337217m = new j(this);
    }

    public static final void c(n nVar) {
        AbsLiveMiniView absLiveMiniView = nVar.f337209e;
        int f109665f = absLiveMiniView != null ? absLiveMiniView.getF109665f() : 0;
        if (v.y(f109665f, 4) || v.y(f109665f, 2) || v.y(f109665f, 1) || v.y(f109665f, 8)) {
            zh1.x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
            c.f337183a.getClass();
            BallInfo ballInfo = ((com.tencent.mm.plugin.ball.service.d) c.f337184b.f337192a).f87720d;
            BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
            ballButtonInfo.f87657d = false;
            ballButtonInfo.f87659f = false;
            ballButtonInfo.f87660g = a3.f181960a.getResources().getColor(R.color.w_);
            xVarDa.b(ballInfo);
            return;
        }
        zh1.x xVarDa2 = ((i0) ((e0) n0.c(e0.class))).da();
        c.f337183a.getClass();
        BallInfo ballInfo2 = ((com.tencent.mm.plugin.ball.service.d) c.f337184b.f337192a).f87720d;
        BallInfo.BallButtonInfo ballButtonInfo2 = ballInfo2.f87642o;
        ballButtonInfo2.f87657d = true;
        ballButtonInfo2.f87659f = true;
        ballButtonInfo2.f87660g = -1;
        xVarDa2.b(ballInfo2);
    }

    @Override // xh0.x
    public void a() {
        zh1.x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        c.f337183a.getClass();
        BallInfo ballInfo = ((com.tencent.mm.plugin.ball.service.d) c.f337184b.f337192a).f87720d;
        BallInfo.BallButtonInfo ballButtonInfo = ballInfo.f87642o;
        ballButtonInfo.f87657d = true;
        ballButtonInfo.f87659f = true;
        ballButtonInfo.f87660g = -1;
        xVarDa.b(ballInfo);
    }

    @Override // xh0.x
    public void b() {
        zh1.x xVarDa = ((i0) ((e0) n0.c(e0.class))).da();
        c.f337183a.getClass();
        BallInfo ballInfo = ((com.tencent.mm.plugin.ball.service.d) c.f337184b.f337192a).f87720d;
        ballInfo.f87642o.f87657d = false;
        xVarDa.b(ballInfo);
    }

    public final void d(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f337214j = view;
        view.setClipToOutline(true);
        view.setOutlineProvider(new p(is4.a.b(a3.f181960a, 8)));
        FrameLayout frameLayout = this.f337210f;
        frameLayout.removeView(this.f337214j);
        frameLayout.addView(view, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void e(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f337212h = view;
        view.setClipToOutline(true);
        view.setOutlineProvider(new p(is4.a.b(a3.f181960a, 8)));
        FrameLayout frameLayout = this.f337210f;
        frameLayout.removeAllViews();
        frameLayout.addView(view, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void f(Point point, long j16, boolean z16, int i16, int i17, s ballInfo) {
        Point size = point;
        kotlin.jvm.internal.o.g(size, "size");
        kotlin.jvm.internal.o.g(ballInfo, "ballInfo");
        boolean z17 = this.f337213i;
        AbsLiveMiniView absLiveMiniView = this.f337209e;
        t tVar = new t(z17, j16, z16, i16, absLiveMiniView != null ? absLiveMiniView.c() : 0, i17);
        a aVar = this.f337205a;
        b bVarH = aVar.h();
        ballInfo.f337231f = bVarH != null ? bVarH.d1() : null;
        b bVarH2 = aVar.h();
        ballInfo.f337232g = bVarH2 != null ? bVarH2.e1() : null;
        AbsLiveMiniView absLiveMiniView2 = this.f337209e;
        if (absLiveMiniView2 != null) {
            int i18 = AbsLiveMiniView.f64575d;
            absLiveMiniView2.b(ballInfo.f337233h, true);
        }
        q qVar = this.f337211g;
        if (qVar != null) {
            View view = qVar.f337221a;
            if (view != null) {
                FrameLayout frameLayout = this.f337210f;
                if (!(frameLayout.indexOfChild(view) != -1)) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(view);
                    }
                    frameLayout.removeAllViews();
                    frameLayout.addView(view, new RelativeLayout.LayoutParams(-1, -1));
                    frameLayout.setBackground(null);
                    ViewParent parent2 = frameLayout.getParent();
                    ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    if (viewGroup2 != null) {
                        viewGroup2.setBackground(null);
                    }
                    AbsLiveMiniView absLiveMiniView3 = this.f337209e;
                    if (absLiveMiniView3 != null) {
                        absLiveMiniView3.setLiveFloatUpperView(8);
                    }
                }
            }
            Point point2 = qVar.f337222b;
            if (point2 != null) {
                size = point2;
            }
        }
        c.f337183a.getClass();
        f fVar = c.f337184b;
        AbsLiveMiniView absLiveMiniView4 = this.f337209e;
        q qVar2 = this.f337211g;
        Integer num = qVar2 != null ? qVar2.f337223c : null;
        Integer num2 = qVar2 != null ? qVar2.f337224d : null;
        fVar.getClass();
        fVar.b();
        if (absLiveMiniView4 != null) {
            zh1.t tVar2 = fVar.f337192a;
            com.tencent.mm.plugin.ball.service.d dVar = (com.tencent.mm.plugin.ball.service.d) tVar2;
            BallInfo ballInfo2 = dVar.f87720d;
            ballInfo2.f87646s = false;
            ballInfo2.f87641n = num != null ? num.intValue() : 1;
            BallInfo ballInfo3 = dVar.f87720d;
            BallInfo.BallButtonInfo ballButtonInfo = ballInfo3.f87642o;
            ballButtonInfo.f87660g = ballInfo.f337227b;
            ballButtonInfo.f87659f = ballInfo.f337228c;
            ballButtonInfo.f87657d = ballInfo.f337226a;
            ballButtonInfo.f87658e = ballInfo.f337229d;
            ballButtonInfo.f87661h = ballInfo.f337230e;
            BallInfo.BallBlurInfo ballBlurInfo = ballInfo3.f87643p;
            Bitmap bitmap = ballInfo.f337232g;
            ballBlurInfo.f87655e = bitmap;
            ballBlurInfo.f87654d = (bitmap == null || bitmap.isRecycled()) ? ballInfo.f337231f : "";
            if (num2 == null) {
                num2 = ballBlurInfo.f87656f;
            }
            ballBlurInfo.f87656f = num2;
            if (dVar.B1()) {
                if (dVar.f87720d.f87638h != absLiveMiniView4) {
                    m2.j("MicroMsg.LiveFloatBallHelper", "addVoipView, has ball, but view is different, state:%s, view:%s, ballInfo.customView:%s", 4, absLiveMiniView4, dVar.f87720d.f87638h);
                    BallInfo ballInfo4 = dVar.f87720d;
                    ballInfo4.I = true;
                    ballInfo4.H = 4;
                    ballInfo4.f87638h = absLiveMiniView4;
                    ballInfo4.f87633J = false;
                    ballInfo4.F = true;
                    ballInfo4.L = z17;
                    fVar.f(tVar);
                    fVar.e(size);
                    tVar2.c1();
                } else {
                    m2.j("MicroMsg.LiveFloatBallHelper", "addVoipView, has ball, state:%s, view:%s", 4, absLiveMiniView4);
                }
                dVar.W1(dVar.f87720d.f87642o);
                dVar.V1(dVar.f87720d.f87643p);
            } else {
                d dVar2 = new d(4, absLiveMiniView4, fVar, z17, tVar, size);
                long j17 = fVar.f337193b + 200;
                boolean z18 = x8.f182599a;
                long jCurrentTimeMillis = j17 - System.currentTimeMillis();
                if (jCurrentTimeMillis <= 0) {
                    dVar2.run();
                } else {
                    m2.j("MicroMsg.LiveFloatBallHelper", "addVoipView, no ball, add delayed:%s", Long.valueOf(jCurrentTimeMillis));
                    x3.i(dVar2, jCurrentTimeMillis);
                }
            }
        }
        ((i0) ((e0) n0.c(e0.class))).da().a0(21, this.f337217m);
        this.f337213i = true;
    }

    public final void g() {
        c cVar = c.f337183a;
        boolean z16 = ((com.tencent.mm.plugin.ball.service.d) c.f337184b.f337192a).f87720d.G.getBoolean("is_pause_replace_state") && ((i0) ((e0) n0.c(e0.class))).da().U();
        StringBuilder sb6 = new StringBuilder("dl: LiveMiniManager release ");
        PowerManager.WakeLock wakeLock = this.f337207c;
        sb6.append(wakeLock.isHeld());
        sb6.append(", enableRemoveAllViewsWhenRelease:");
        oh5.g gVar = this.f337206b;
        sb6.append(((Boolean) ((oh5.n) gVar).getValue()).booleanValue());
        sb6.append(" floatReplaceState: ");
        sb6.append(z16);
        m2.j("MicroMsg.LiveCoreMini", sb6.toString(), null);
        if (((Boolean) ((oh5.n) gVar).getValue()).booleanValue() && !z16) {
            this.f337210f.removeAllViews();
        }
        if (wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLock2 = this.f337207c;
            ie0.a.c(wakeLock2, "com/tencent/mm/live/core/mini/LiveMiniManager", "release", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLock2.release();
            ie0.a.f(wakeLock2, "com/tencent/mm/live/core/mini/LiveMiniManager", "release", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        }
    }

    public final void h() {
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(46);
        c cVar = c.f337183a;
        f fVar = c.f337184b;
        if (!((com.tencent.mm.plugin.ball.service.d) fVar.f337192a).f87720d.G.getBoolean("is_pause_replace_state") || !((i0) ((e0) n0.c(e0.class))).da().U()) {
            fVar.d(this.f337209e);
            this.f337210f.removeView(this.f337214j);
        }
        ((i0) ((e0) n0.c(e0.class))).da().n0(21, this.f337217m);
    }

    public final void i(AbsLiveMiniView absLiveMiniView) {
        p pVar = new p(is4.a.b(a3.f181960a, 8));
        this.f337209e = absLiveMiniView;
        if (absLiveMiniView != null) {
            absLiveMiniView.setClipToOutline(true);
        }
        AbsLiveMiniView absLiveMiniView2 = this.f337209e;
        if (absLiveMiniView2 != null) {
            absLiveMiniView2.setOutlineProvider(pVar);
        }
        FrameLayout frameLayout = this.f337210f;
        frameLayout.setClipToOutline(true);
        frameLayout.setOutlineProvider(pVar);
        if (frameLayout.getParent() != null && (frameLayout.getParent() instanceof ViewGroup)) {
            ViewParent parent = frameLayout.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(frameLayout);
        }
        AbsLiveMiniView absLiveMiniView3 = this.f337209e;
        if (absLiveMiniView3 != null) {
            absLiveMiniView3.addView(frameLayout, 0);
        }
    }
}
