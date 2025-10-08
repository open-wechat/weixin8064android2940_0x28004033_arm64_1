package jd;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import bv4.n0;
import cb1.d3;
import com.tencent.luggage.game.page.WAGamePageViewContainerLayout;
import com.tencent.luggage.sdk.jsapi.component.service.z;
import com.tencent.magicbrush.MBRuntime;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.page.cb;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.s9;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.platform.window.activity.r0;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.n9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import rd5.t0;
import rd5.u0;

/* loaded from: classes8.dex */
public class o extends yd.a implements g, d {

    /* renamed from: f */
    public WAGamePageViewContainerLayout f279265f;

    /* renamed from: g */
    public MagicBrushView f279266g;

    /* renamed from: h */
    public ba f279267h;

    /* renamed from: i */
    public e f279268i;

    /* renamed from: m */
    public final AtomicBoolean f279269m;

    /* renamed from: n */
    public final AtomicBoolean f279270n;

    /* renamed from: o */
    public Bitmap f279271o;

    /* renamed from: p */
    public Bitmap f279272p;

    /* renamed from: q */
    public ImageView f279273q;

    /* renamed from: r */
    public final a f279274r;

    /* renamed from: s */
    public final AtomicBoolean f279275s;

    /* renamed from: t */
    public final ArrayList f279276t;

    /* renamed from: u */
    public volatile y f279277u;

    /* renamed from: v */
    public final View.OnAttachStateChangeListener f279278v;

    /* renamed from: w */
    public FrameLayout f279279w;

    public o(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        super(bVar);
        this.f279269m = new AtomicBoolean(false);
        this.f279270n = new AtomicBoolean(true);
        this.f279275s = new AtomicBoolean(false);
        ArrayList arrayList = new ArrayList(3);
        this.f279276t = arrayList;
        this.f279277u = null;
        this.f279278v = new q(this);
        this.f279274r = new a();
        T();
        arrayList.add(0, new kd.d());
        z zVar = ((h7) bVar).c1().L;
        synchronized (this.f28861e) {
            ((HashMap) this.f28861e).putAll(zVar.f28861e);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public void A(View view) {
        hd.p pVar = (hd.p) s(hd.p.class);
        int iC = 0;
        if (pVar == null) {
            m2.n("Luggage.Game.WAGamePageViewRenderer", new hd.r(), "hy: not on game service!", new Object[0]);
            return;
        }
        this.f279279w = new FrameLayout(view.getContext());
        Context context = a3.f181960a;
        MagicBrushView magicBrushViewO = O(context);
        this.f279266g = magicBrushViewO;
        magicBrushViewO.setId(R.id.xb);
        MagicBrush magicBrushY = ((hd.a) pVar).y();
        this.f279266g.setMagicBrush(magicBrushY);
        magicBrushY.f30028l.a(new fg.y() { // from class: jd.o$$g
            @Override // fg.y
            public final void b(int i16) {
                this.f279297a.V();
            }
        });
        this.f279265f.addView(this.f279266g, 0, new FrameLayout.LayoutParams(-1, -1));
        e eVar = new e(context);
        this.f279268i = eVar;
        eVar.setNativeWidgetAddedCallback(this);
        this.f279265f.addView(this.f279268i, -1, new ViewGroup.LayoutParams(-1, -1));
        f fVar = new f(this.f279268i);
        this.f279267h = fVar;
        nb1.k kVarQ0 = ((com.tencent.luggage.sdk.jsapi.component.b) F()).Q0();
        fVar.f81398h = kVarQ0;
        kVarQ0.d(new s9(fVar));
        this.f279267h.v(new r(this));
        ba baVar = this.f279267h;
        s sVar = new s(this);
        baVar.getClass();
        m2.j("MicroMsg.AppBrandWebViewCustomViewContainer", "setUnderViewAttacher notnull:%b", Boolean.TRUE);
        baVar.f81403m = sVar;
        FrameLayout frameLayout = baVar.f81402l;
        if (frameLayout != null && frameLayout.getParent() == null) {
            this.f279265f.addView(frameLayout, 0, new ViewGroup.LayoutParams(-1, -1));
        }
        boolean z16 = ((com.tencent.luggage.sdk.jsapi.component.b) F()).T1().i0().f28828w;
        boolean z17 = ((com.tencent.luggage.sdk.jsapi.component.b) F()).T1().i0().f28828w;
        if (z16 || z17) {
            hd.p pVar2 = (hd.p) ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().H0(hd.p.class);
            if (pVar2 != null) {
                hd.a aVar = (hd.a) pVar2;
                fd.t tVarC0 = aVar.C0();
                c0 c0Var = (c0) F();
                MagicBrush magicBrushY2 = aVar.y();
                WAGamePageViewContainerLayout wAGamePageViewContainerLayout = this.f279265f;
                t tVar = new t(this, pVar2);
                tVarC0.getClass();
                tVarC0.f227855f = magicBrushY2;
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    throw new IllegalStateException("You can only init GameInspector in main thread.");
                }
                if (tVarC0.f227853d == 0) {
                    tVarC0.f227850a = wAGamePageViewContainerLayout.getContext();
                    if (z16) {
                        fd.n nVar = new fd.n(tVarC0.f227850a);
                        tVarC0.f227851b = nVar;
                        nVar.f227842i = tVar;
                    }
                    if (z17) {
                        MagicBrush magicBrush = tVarC0.f227855f;
                        Context context2 = tVarC0.f227850a;
                        if (dd.h.f210129a == null) {
                            synchronized (dd.h.class) {
                                if (dd.h.f210129a == null) {
                                    dd.h.f210129a = new dd.h();
                                }
                            }
                        }
                        dd.h.f210129a.getClass();
                        fd.y hVar = (fd.y) n0.c(fd.y.class);
                        if (hVar == null) {
                            hVar = new fd.h();
                        }
                        tVarC0.f227852c = new fd.e(hVar, magicBrush, context2, c0Var);
                    }
                    wAGamePageViewContainerLayout.setClipChildren(false);
                    float f16 = tVarC0.f227850a.getResources().getDisplayMetrics().density;
                    if (tVarC0.f227852c != null) {
                        wAGamePageViewContainerLayout.addView(tVarC0.f227852c.f227825a.getView(), new FrameLayout.LayoutParams(-1, -1));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 8388693;
                        layoutParams.bottomMargin = (int) (55.0f * f16);
                        int i16 = (int) (15.0f * f16);
                        layoutParams.rightMargin = i16;
                        layoutParams.leftMargin = i16;
                        wAGamePageViewContainerLayout.addView(tVarC0.f227852c.f227829e, layoutParams);
                    }
                    if (tVarC0.f227851b != null) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                        Context context3 = tVarC0.f227850a;
                        if (context3 != null) {
                            ue.z zVar = ue.y.f372556b;
                            iC = zVar != null ? zVar.c(context3) : n9.b(context3);
                        }
                        layoutParams2.topMargin = iC;
                        layoutParams2.leftMargin = (int) (f16 * 16.0f);
                        wAGamePageViewContainerLayout.addView(tVarC0.f227851b, layoutParams2);
                    }
                    synchronized (tVarC0.f227854e) {
                        if (tVarC0.f227853d == 0) {
                            tVarC0.f227853d = 1;
                            if (z17 && tVarC0.f227852c != null) {
                                tVarC0.f227852c.f227825a.getView().post(new fd.o(tVarC0));
                            }
                        }
                    }
                }
            } else {
                m2.n("Luggage.Game.WAGamePageViewRenderer", new hd.r(), "hy: you're not on game service!", new Object[0]);
            }
        }
        ImageView imageView = new ImageView(context);
        this.f279273q = imageView;
        imageView.setVisibility(8);
        this.f279265f.addView(this.f279273q, new FrameLayout.LayoutParams(-1, -1));
        this.f279265f.addOnAttachStateChangeListener(this.f279278v);
    }

    @Override // jd.d
    public void B(View view) {
        if (view.getVisibility() == 0 && this.f279275s.compareAndSet(false, true)) {
            ((com.tencent.luggage.sdk.jsapi.component.b) F()).v1("onNativeWidgetViewAdded");
        }
    }

    @Override // db1.d
    public za C(Context context) {
        return this.f279274r;
    }

    public final void K(final ArrayList arrayList, final di5.l lVar) {
        ge.n nVarJ = J();
        if (nVarJ == null) {
            m2.s("Luggage.Game.WAGamePageViewRenderer", "hy: runtime released. no screen canvas captured", null);
            lVar.invoke(null);
        } else if (!arrayList.isEmpty()) {
            ((kd.a) arrayList.remove(0)).a(nVarJ, new di5.l() { // from class: jd.o$$e
                @Override // di5.l
                public final Object invoke(Object obj) {
                    Bitmap bitmap = (Bitmap) obj;
                    o oVar = this.f279290d;
                    di5.l lVar2 = lVar;
                    if (bitmap == null) {
                        oVar.K(arrayList, lVar2);
                        return null;
                    }
                    oVar.getClass();
                    lVar2.invoke(bitmap);
                    return null;
                }
            });
        } else {
            m2.s("Luggage.Game.WAGamePageViewRenderer", "hy: ran through all the delegates and not found anyone can provide with capturing", null);
            lVar.invoke(null);
        }
    }

    public final void L() {
        if (this.f279272p != null) {
            try {
                m2.j("Luggage.Game.WAGamePageViewRenderer", "hy: cleanupCanvasSecurityGuard", null);
                this.f279272p.recycle();
            } catch (Exception e16) {
                m2.n("Luggage.Game.WAGamePageViewRenderer", e16, "hy: cleanupCanvasSecurityGuard error!", new Object[0]);
            }
            this.f279272p = null;
        }
    }

    public final void M() throws ExecutionException, InterruptedException {
        if (this.f279273q != null) {
            u uVar = new u(this);
            if (Looper.getMainLooper() == Looper.myLooper()) {
                uVar.run();
            } else {
                try {
                    ((t0) t0.f344539d).B(uVar).get();
                } catch (InterruptedException | ExecutionException e16) {
                    m2.e("Luggage.Game.WAGamePageViewRenderer", "cleanupCoverScreenshot await ui get exception %s", e16);
                }
            }
        }
        Bitmap bitmap = this.f279271o;
        if (bitmap != null) {
            try {
                bitmap.recycle();
            } catch (Exception e17) {
                m2.n("Luggage.Game.WAGamePageViewRenderer", e17, "hy: cleanupCoverScreenshot error!", new Object[0]);
            }
            this.f279271o = null;
        }
    }

    public final void N(boolean z16, boolean z17) {
        if (!this.f279269m.get()) {
            m2.s("Luggage.Game.WAGamePageViewRenderer", "hy: should not show cover", null);
            return;
        }
        if (!ym5.a.b(new nb1.m[]{nb1.m.LANDSCAPE_SENSOR, nb1.m.LANDSCAPE_LOCKED, nb1.m.LANDSCAPE_LEFT, nb1.m.LANDSCAPE_RIGHT}, ((com.tencent.luggage.sdk.jsapi.component.b) F()).Y.getOrientationHandler().a())) {
            if (z16) {
                x3.h(new x(this));
            }
        } else {
            m2.j("Luggage.Game.WAGamePageViewRenderer", "hy:deal with landscape games", null);
            if (this.f279273q == null) {
                m2.s("Luggage.Game.WAGamePageViewRenderer", "markBeforeStartToTransparent coverImage is NULL, return", null);
            } else {
                this.f279265f.setOnConfigurationChangedListener(new w(this, z17));
            }
        }
    }

    public MagicBrushView O(Context context) {
        return new MagicBrushView(context, ng.y.SurfaceView);
    }

    public Bitmap P(int i16, boolean z16) {
        Bitmap bitmapA;
        m2.j("Luggage.Game.WAGamePageViewRenderer", "got message doGetCanvasBitmap", null);
        if (i16 == -1) {
            m2.e("Luggage.Game.WAGamePageViewRenderer", "got message doGetCanvasBitmap canvasId is illegal", null);
            return null;
        }
        m2.j("Luggage.Game.WAGamePageViewRenderer", "got message doGetCanvasBitmap canvasId:%d,sync:%b", Integer.valueOf(i16), Boolean.valueOf(z16));
        MagicBrushView magicBrushView = this.f279266g;
        if (magicBrushView == null) {
            m2.e("Luggage.Game.WAGamePageViewRenderer", "captureCanvas with [%d], view == null", Integer.valueOf(i16));
            bitmapA = null;
        } else {
            bitmapA = magicBrushView.getMagicBrush().f30030n.a(this.f279266g.getVirtualElementId(), i16, false);
        }
        m2.j("Luggage.Game.WAGamePageViewRenderer", "got message doGetCanvasBitmap end", null);
        return bitmapA;
    }

    public final f0 Q() {
        if (J() == null || J().g0().getF139120e() == null) {
            return null;
        }
        return (f0) J().g0().getF139120e().r0(f0.class);
    }

    public MagicBrushView R() {
        return this.f279266g;
    }

    public void S(final boolean z16, final boolean z17, final kd.a aVar) throws ExecutionException, InterruptedException {
        M();
        this.f279270n.set(z17);
        this.f279269m.set(true);
        if (Q() == null || Q().h()) {
            m2.j("Luggage.Game.WAGamePageViewRenderer", "hy:markBeforeStartToTransparent", null);
            final di5.l lVar = new di5.l() { // from class: jd.o$$a
                @Override // di5.l
                public final Object invoke(Object obj) {
                    kd.a aVar2;
                    Bitmap bitmap = (Bitmap) obj;
                    final o oVar = this.f279280d;
                    oVar.f279271o = bitmap;
                    final boolean z18 = z16;
                    final boolean z19 = z17;
                    if (bitmap != null || (aVar2 = aVar) == null) {
                        oVar.N(z18, z19);
                        return null;
                    }
                    aVar2.a(oVar.J(), new di5.l() { // from class: jd.o$$c
                        @Override // di5.l
                        public final Object invoke(Object obj2) {
                            final Bitmap bitmap2 = (Bitmap) obj2;
                            final o oVar2 = oVar;
                            oVar2.getClass();
                            final boolean z26 = z18;
                            final boolean z27 = z19;
                            ((com.tencent.luggage.sdk.jsapi.component.b) oVar2.F()).v0(new Runnable() { // from class: jd.o$$f
                                @Override // java.lang.Runnable
                                public final void run() {
                                    o oVar3 = oVar2;
                                    oVar3.f279271o = bitmap2;
                                    oVar3.f279273q.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                    oVar3.N(z26, z27);
                                }
                            });
                            return null;
                        }
                    });
                    return null;
                }
            };
            f0 f0VarQ = Q();
            if (f0VarQ != null) {
                f0VarQ.post(new Runnable() { // from class: jd.o$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        o oVar = this.f279284d;
                        oVar.getClass();
                        oVar.K(new ArrayList(oVar.f279276t), lVar);
                    }
                });
            } else {
                m2.s("Luggage.Game.WAGamePageViewRenderer", "hy: js thread handler is empty", null);
                lVar.invoke(null);
            }
        }
    }

    public void T() {
        G(g.class, this);
    }

    public void U(MBRuntime mBRuntime, List list) {
        fg.a aVar;
        if (mBRuntime == null) {
            m2.e("Luggage.Game.WAGamePageViewRenderer", "hy: can not retrieve runtime!", null);
            return;
        }
        fg.h hVar = mBRuntime.f30024h;
        synchronized (hVar.f228814a) {
            aVar = hVar.f228816c;
        }
        list.add(new fd.u("RT-FPS", "" + Math.round(aVar.f228768a)));
        list.add(new fd.u("EX-FPS", "" + Math.round(aVar.f228769b)));
        list.add(new fd.u("Jank", "" + aVar.f228770c));
        list.add(new fd.u("BigJank", "" + aVar.f228771d));
        list.add(new fd.u("Stutter", String.format(Locale.ENGLISH, "%.2f%%", Float.valueOf(aVar.f228772e * 100.0f))));
    }

    public void V() {
        if (this.f279275s.compareAndSet(false, true)) {
            ((com.tencent.luggage.sdk.jsapi.component.b) F()).v1("onFirstFrame");
            com.tencent.mm.plugin.appbrand.keylogger.w.e(H(), KSProcessWeAppLaunch.stepPageReady_Game);
            com.tencent.mm.plugin.appbrand.keylogger.w.e(H(), KSProcessWeAppLaunch.stepPageInit_Game);
        }
    }

    public void W(boolean z16) {
        fd.n nVar;
        WAGamePageViewContainerLayout wAGamePageViewContainerLayout = this.f279265f;
        if (wAGamePageViewContainerLayout == null) {
            m2.e("Luggage.Game.WAGamePageViewRenderer", "WVA.switchToWVAContainer: mRootView is null", null);
            return;
        }
        if (z16) {
            if (this.f279266g.getParent() == null) {
                this.f279265f.addView(this.f279266g, 0, new ViewGroup.LayoutParams(-1, -1));
            }
            if (this.f279279w.getParent() == null) {
                this.f279265f.addView(this.f279279w, 0, new ViewGroup.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        wAGamePageViewContainerLayout.removeView(this.f279266g);
        this.f279265f.removeView(this.f279279w);
        this.f279265f.addView(this.f279279w, 0, new ViewGroup.LayoutParams(-1, -1));
        hd.p pVar = (hd.p) ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().H0(hd.p.class);
        fd.t tVarC0 = pVar != null ? ((hd.a) pVar).C0() : null;
        if (tVarC0 == null || (nVar = tVarC0.f227851b) == null) {
            return;
        }
        e4 e4Var = nVar.f227843m;
        nVar.setVisibility(8);
        e4Var.d();
    }

    @Override // db1.d
    public boolean a(int i16, String str) {
        if (F() != null) {
            ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().a(i16, str);
            return true;
        }
        m2.s("Luggage.Game.WAGamePageViewRenderer", "callback: component is null, callbackId: %d", Integer.valueOf(i16));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public View c(LayoutInflater layoutInflater) {
        WAGamePageViewContainerLayout wAGamePageViewContainerLayout = new WAGamePageViewContainerLayout(layoutInflater.getContext(), null);
        this.f279265f = wAGamePageViewContainerLayout;
        return wAGamePageViewContainerLayout;
    }

    @Override // db1.d
    public boolean d(String str, String str2, int[] iArr) {
        if (F() != null) {
            ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().e(str, str2, 0);
            return true;
        }
        m2.s("Luggage.Game.WAGamePageViewRenderer", "publish: component is null, event: %s", str);
        return true;
    }

    @Override // db1.d
    public boolean e(String str, String str2, int i16) throws Throwable {
        if (F() != null) {
            ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().i0(str, str2, i16, 0);
            return true;
        }
        m2.s("Luggage.Game.WAGamePageViewRenderer", "dispatch: component is null, event: %s src:%d", str, Integer.valueOf(i16));
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public boolean f() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public ba getCustomViewContainer() {
        return this.f279267h;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public cb j() {
        return this.f279268i;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public boolean k(String str, qd qdVar) {
        return true;
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void l() {
        super.l();
        this.f279266g.getMagicBrush().e();
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void n() throws ExecutionException, InterruptedException {
        super.n();
        M();
        L();
        u0 u0Var = t0.f344539d;
        final ArrayList arrayList = this.f279276t;
        Objects.requireNonNull(arrayList);
        ((t0) u0Var).B(new Runnable() { // from class: jd.o$$d
            @Override // java.lang.Runnable
            public final void run() {
                arrayList.clear();
            }
        });
        if (F() != null && ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1() != null && ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().H0(hd.p.class) != null) {
            fd.t tVarC0 = ((hd.a) ((hd.p) ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) F())).c1().H0(hd.p.class))).C0();
            tVarC0.f227853d = 2;
            tVarC0.f227856g.f317953a.clear();
            tVarC0.f227855f = null;
            if (tVarC0.f227852c != null) {
                tVarC0.f227852c.f227825a.destroy();
                tVarC0.f227852c = null;
            }
            fd.n nVar = tVarC0.f227851b;
            if (nVar != null) {
                nVar.f227843m.d();
                nVar.f227842i = null;
                ((ArrayList) nVar.f227840g).clear();
                tVarC0.f227851b = null;
            }
        }
        WAGamePageViewContainerLayout wAGamePageViewContainerLayout = this.f279265f;
        if (wAGamePageViewContainerLayout == null || wAGamePageViewContainerLayout.f28790e == null) {
            return;
        }
        wAGamePageViewContainerLayout.f28790e = null;
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void o() throws ExecutionException, InterruptedException {
        super.o();
        this.f279269m.set(false);
        if (this.f279270n.get()) {
            M();
        }
        L();
        this.f279266g.getMagicBrush().f();
    }

    @Override // db1.d
    public Map p() {
        return Collections.emptyMap();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public void q(rd1.b bVar) {
        bVar.setFullscreenMode(true);
        boolean zY = F() != null ? ((com.tencent.luggage.sdk.jsapi.component.b) F()).y() : false;
        d3.c(bVar.getCapsuleView(), bVar.getContext(), zY);
        d3.b(bVar, zY);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public RelativeLayout.LayoutParams r(View view, View view2) {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public boolean u() {
        return false;
    }

    @Override // yd.a, com.tencent.mm.plugin.appbrand.page.w6
    public void x() {
        G(db1.j.class, new ld.d((p5) F()));
        G(db1.e.class, new n((p5) F(), J().P().f258356r.f258127a));
        if (((com.tencent.luggage.sdk.jsapi.component.b) F()).Y instanceof r0) {
            this.f279265f.f28790e = ((r0) ((com.tencent.luggage.sdk.jsapi.component.b) F()).Y).r();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.w6
    public void z() {
    }
}
