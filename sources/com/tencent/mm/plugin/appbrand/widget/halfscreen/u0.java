package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.config.HeightInfo;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;
import com.tencent.mm.plugin.appbrand.page.ea;
import com.tencent.mm.plugin.appbrand.page.f7;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.l5;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.za;
import com.tencent.mm.plugin.appbrand.report.f2;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.skyline.SkylineRuntime;
import h21.w2;
import java.util.Set;
import ph5.c1;

/* loaded from: classes8.dex */
public final class u0 implements com.tencent.mm.plugin.appbrand.widget.f0, ea {
    public boolean A;
    public com.tencent.mm.plugin.appbrand.widget.e0 B;
    public final f2 C;
    public volatile boolean D;
    public Animator E;
    public ValueAnimator F;

    /* renamed from: a, reason: collision with root package name */
    public final k6 f85968a;

    /* renamed from: b, reason: collision with root package name */
    public MotionEvent f85969b;

    /* renamed from: c, reason: collision with root package name */
    public MotionEvent f85970c;

    /* renamed from: d, reason: collision with root package name */
    public final int f85971d;

    /* renamed from: e, reason: collision with root package name */
    public l f85972e;

    /* renamed from: f, reason: collision with root package name */
    public int f85973f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.widget.q f85974g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f85975h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f85976i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f85977j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f85978k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f85979l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f85980m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f85981n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f85982o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f85983p;

    /* renamed from: q, reason: collision with root package name */
    public int f85984q;

    /* renamed from: r, reason: collision with root package name */
    public int f85985r;

    /* renamed from: s, reason: collision with root package name */
    public VelocityTracker f85986s;

    /* renamed from: t, reason: collision with root package name */
    public final float f85987t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f85988u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f85989v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.widget.o0 f85990w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.widget.o0 f85991x;

    /* renamed from: y, reason: collision with root package name */
    public int f85992y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f85993z;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public u0(com.tencent.mm.plugin.appbrand.k6 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "runtime"
            kotlin.jvm.internal.o.g(r8, r0)
            r7.<init>()
            r7.f85968a = r8
            com.tencent.mm.plugin.appbrand.widget.halfscreen.l r0 = com.tencent.mm.plugin.appbrand.widget.halfscreen.l.f85944d
            r7.f85972e = r0
            com.tencent.mm.plugin.appbrand.widget.q r1 = r8.f70478r
            r7.f85974g = r1
            android.content.Context r1 = r1.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r7.f85975h = r1
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r2 = r8.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r2 = r2.D1
            java.lang.String r3 = "halfScreenConfig"
            kotlin.jvm.internal.o.f(r2, r3)
            boolean r4 = r2.c()
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L39
            h21.e2 r4 = h21.e2.f258156e
            h21.e2 r2 = r2.D
            if (r2 != r4) goto L39
            r2 = r5
            goto L3a
        L39:
            r2 = r6
        L3a:
            if (r2 == 0) goto L48
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r2 = r8.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r2 = r2.D1
            boolean r2 = r2.P
            if (r2 == 0) goto L48
            r2 = r5
            goto L49
        L48:
            r2 = r6
        L49:
            if (r2 == 0) goto L75
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r2 = r8.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r2 = r2.D1
            kotlin.jvm.internal.o.f(r2, r3)
            boolean r3 = r2.c()
            if (r3 == 0) goto L62
            h21.e2 r3 = h21.e2.f258156e
            h21.e2 r2 = r2.D
            if (r2 != r3) goto L62
            r2 = r5
            goto L63
        L62:
            r2 = r6
        L63:
            if (r2 == 0) goto L71
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r8 = r8.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r8 = r8.D1
            boolean r8 = r8.T
            if (r8 == 0) goto L71
            r8 = r5
            goto L72
        L71:
            r8 = r6
        L72:
            if (r8 != 0) goto L75
            goto L76
        L75:
            r5 = r6
        L76:
            r7.f85978k = r5
            r8 = -1
            r7.f85985r = r8
            com.tencent.mm.plugin.appbrand.widget.o0 r8 = com.tencent.mm.plugin.appbrand.widget.o0.f86515d
            r7.f85990w = r8
            r7.f85991x = r8
            com.tencent.mm.plugin.appbrand.report.f2 r8 = new com.tencent.mm.plugin.appbrand.report.f2
            r8.<init>()
            r7.C = r8
            android.view.ViewConfiguration r8 = android.view.ViewConfiguration.get(r1)
            int r1 = r8.getScaledTouchSlop()
            r7.f85971d = r1
            int r8 = r8.getScaledMaximumFlingVelocity()
            float r8 = (float) r8
            r7.f85987t = r8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "init: touchSlop["
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = "]  maxVelocity["
            r2.append(r1)
            r2.append(r8)
            r8 = 93
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.WxaHalfScreenGestureControllerImp"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r8, r1)
            r7.z(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.<init>(com.tencent.mm.plugin.appbrand.k6):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(int r11, int r12) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.A(int, int):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ea
    public void a(int i16, int i17, boolean z16, boolean z17) {
        m2.j("MicroMsg.WxaHalfScreenGestureControllerImp", "onOverScrolled   scrollX=" + i16 + "   scrollY=" + i17 + "    clampedX=" + z16 + "   clampedY=" + z17, null);
        if (this.f85988u) {
            return;
        }
        this.f85988u = z17;
    }

    public final int b() {
        int i16;
        int iE = e();
        return (!this.f85976i || this.f85977j || (i16 = this.f85984q) == 0) ? iE : i16;
    }

    public final boolean c() {
        l5 l5VarD0 = this.f85968a.d0();
        if (l5VarD0 == null) {
            return false;
        }
        if (!(this.f85980m && this.f85990w == com.tencent.mm.plugin.appbrand.widget.o0.f86517f) && this.f85979l) {
            return this.f85982o || l5VarD0.getPageCount() == 1;
        }
        return false;
    }

    public final void d(int i16) {
        int iF = ji5.p.f(i16, this.f85978k ? this.f85984q : 0, b());
        com.tencent.mm.plugin.appbrand.widget.q qVar = this.f85974g;
        if (iF != qVar.getLayoutParams().height) {
            if (iF == 0) {
                m2.j("MicroMsg.WxaHalfScreenGestureControllerImp", "[changeContainerHeight]container.layoutParams.height = 0", null);
            }
            qVar.getLayoutParams().height = iF;
            qVar.requestLayout();
            this.f85968a.f79175w2.x(this.f85984q - iF, f() - iF);
        }
    }

    public final int e() {
        int iF = f();
        int i16 = this.f85985r;
        return i16 != -1 ? Math.min(i16, iF) : iF;
    }

    public final int f() {
        Window window;
        View decorView;
        com.tencent.mm.plugin.appbrand.widget.q qVar = this.f85974g;
        ViewGroup.LayoutParams layoutParams = qVar.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i16 = marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
        Object parent = qVar.getParent();
        View view = parent instanceof View ? (View) parent : null;
        int height = view != null ? view.getHeight() - (view.getPaddingTop() + view.getPaddingBottom()) : 0;
        Activity activityU = this.f85968a.U();
        return Math.max(0, (height - i16) - ((((((activityU == null || (window = activityU.getWindow()) == null || (decorView = window.getDecorView()) == null) ? 0 : decorView.getSystemUiVisibility()) & 4) != 0) || this.f85983p) ? 0 : oj.p(this.f85975h)));
    }

    public final boolean g(MotionEvent motionEvent) {
        Rect rect = new Rect();
        com.tencent.mm.plugin.appbrand.widget.q qVar = this.f85968a.f70478r;
        if (qVar == null) {
            return false;
        }
        qVar.getHitRect(rect);
        return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY()) || h(motionEvent);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public com.tencent.mm.plugin.appbrand.widget.o0 getCurrentStatus() {
        return this.f85990w;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(android.view.MotionEvent r6) {
        /*
            r5 = this;
            com.tencent.mm.plugin.appbrand.k6 r0 = r5.f85968a
            com.tencent.mm.plugin.appbrand.widget.q r0 = r0.f70478r
            android.view.View r0 = r0.getRootView()
            r1 = 2131297337(0x7f090439, float:1.8212616E38)
            android.view.View r0 = r0.findViewById(r1)
            kotlin.jvm.internal.o.d(r0)
            boolean r1 = r0 instanceof yc1.e
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L45
            r1 = r0
            yc1.e r1 = (yc1.e) r1
            java.lang.String r4 = "ev"
            kotlin.jvm.internal.o.g(r6, r4)
            android.view.ViewGroup r4 = r1.f433706f
            if (r4 != 0) goto L26
            r6 = r3
            goto L41
        L26:
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            android.view.ViewGroup r1 = r1.f433706f
            kotlin.jvm.internal.o.d(r1)
            r1.getHitRect(r4)
            float r1 = r6.getX()
            int r1 = (int) r1
            float r6 = r6.getY()
            int r6 = (int) r6
            boolean r6 = r4.contains(r1, r6)
        L41:
            if (r6 == 0) goto L45
            r6 = r2
            goto L46
        L45:
            r6 = r3
        L46:
            if (r6 == 0) goto L49
            goto L4a
        L49:
            r0 = 0
        L4a:
            if (r0 == 0) goto L4d
            return r2
        L4d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.h(android.view.MotionEvent):boolean");
    }

    public final boolean i(MotionEvent motionEvent) {
        com.tencent.mm.plugin.appbrand.widget.e0 e0Var = this.B;
        if (e0Var == null) {
            return true;
        }
        n0 n0Var = (n0) e0Var;
        k6 k6Var = n0Var.f85952a;
        HalfScreenConfig halfScreenConfig = k6Var.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        if (!halfScreenConfig.c() || !halfScreenConfig.f72938f) {
            return true;
        }
        j0 j0Var = k6Var.f79175w2;
        com.tencent.mm.plugin.appbrand.widget.f0 f0Var = j0Var.f85928d;
        if (f0Var != null) {
            f0Var.u(null);
            f0Var.m(12);
        }
        m0 m0Var = new m0(n0Var);
        if (j0Var.p()) {
            k0 k0Var = new k0(m0Var);
            j0Var.getClass();
            j0Var.f85934j.add(k0Var);
        } else {
            m0Var.invoke();
        }
        if (k6Var.o0()) {
            k6Var.n();
            return true;
        }
        k6Var.O();
        return true;
    }

    public final void j(int i16, boolean z16) {
        j0 j0Var;
        WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener;
        h7 h7VarG2;
        rd1.b bVar;
        rd1.b bVar2;
        View viewA;
        Resources resources;
        DisplayMetrics displayMetrics;
        Context context;
        Resources resources2;
        DisplayMetrics displayMetrics2;
        if (!this.f85979l || (j0Var = this.f85968a.f79175w2) == null) {
            return;
        }
        int i17 = this.f85984q;
        boolean z17 = false;
        if ((j0Var.f85927c || z16) && (weAppHalfScreenStatusChangeListener = j0Var.e().f72945p) != null) {
            HeightInfo heightInfo = new HeightInfo(i16, i17);
            ResultReceiver resultReceiver = weAppHalfScreenStatusChangeListener.f72976e;
            if (resultReceiver != null) {
                Bundle bundle = new Bundle();
                w2[] w2VarArr = w2.f258406d;
                bundle.putInt("action", 1);
                bundle.putParcelable("height_info", heightInfo);
                resultReceiver.send(0, bundle);
            }
        }
        if (((com.tencent.mm.plugin.appbrand.service.c0) j0Var.f85925a.f70473p) != null) {
            zd1.c cVar = new zd1.c();
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) j0Var.f85925a.f70473p;
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("initialHeight", Integer.valueOf(zc1.z.e(i17)));
            lVarArr[1] = new oh5.l("height", Integer.valueOf(zc1.z.e(i16)));
            lVarArr[2] = new oh5.l("screenHeight", Integer.valueOf(zc1.z.e((c0Var == null || (context = c0Var.getContext()) == null || (resources2 = context.getResources()) == null || (displayMetrics2 = resources2.getDisplayMetrics()) == null) ? u4.a(c0Var)[1] : displayMetrics2.heightPixels)));
            cVar.t(c1.j(lVarArr));
            cVar.u(c0Var);
            cVar.m();
        }
        if (i16 < i17) {
            return;
        }
        boolean z18 = i16 == i17;
        int i18 = z18 ? 0 : 8;
        Activity activityU = j0Var.f85925a.U();
        int i19 = (activityU == null || (resources = activityU.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? u4.a((com.tencent.mm.plugin.appbrand.service.c0) j0Var.f85925a.f70473p)[1] : displayMetrics.heightPixels;
        s31.a aVar = s31.b.f351673a;
        boolean zB = aVar.b(j0Var.f85925a);
        m mVar = j0.f85924k;
        if (!zB) {
            yc1.e eVarA = mVar.a(j0Var.f85925a);
            if (eVarA != null) {
                eVarA.setExternalHeaderVisibilityWithAnimation(i18);
                return;
            }
            return;
        }
        k6 embedWxa = j0Var.f85925a;
        kotlin.jvm.internal.o.g(embedWxa, "embedWxa");
        if (aVar.b(embedWxa) && embedWxa.a0().D1.P) {
            k6 embedWxa2 = j0Var.f85925a;
            kotlin.jvm.internal.o.g(embedWxa2, "embedWxa");
            if (aVar.b(embedWxa2) && embedWxa2.a0().D1.T) {
                return;
            }
            yc1.e eVarA2 = mVar.a(j0Var.f85925a);
            if (eVarA2 != null) {
                eVarA2.setExternalHeaderVisibility(i18);
            }
            cb1.v vVar = j0Var.f85925a.f70493y;
            BaseAppBrandSingleCloseCapsuleBar baseAppBrandSingleCloseCapsuleBar = (vVar == null || (viewA = vVar.a(R.id.f39846wr)) == null || !(viewA instanceof BaseAppBrandSingleCloseCapsuleBar)) ? null : (BaseAppBrandSingleCloseCapsuleBar) viewA;
            if (baseAppBrandSingleCloseCapsuleBar != null) {
                baseAppBrandSingleCloseCapsuleBar.setVisibility(i18);
            }
            cb1.v vVar2 = j0Var.f85925a.f70493y;
            if (vVar2 != null) {
                float f16 = z18 ? 1.0f : (i16 - i17) / (i19 - i17);
                if (vVar2.f21684b != null) {
                    vVar2.c().setAlpha(f16);
                }
            }
            h7 h7VarG22 = j0Var.f85925a.g2();
            rd1.h0 h0Var = rd1.h0.HalfScreenConfig;
            if (h7VarG22 != null && (bVar2 = h7VarG22.H) != null) {
                if (!((bVar2.getCapsuleView().getVisibility() == 0 && z18) || (bVar2.getCapsuleView().getVisibility() == 4 && !z18))) {
                    bVar2 = null;
                }
                if (bVar2 != null) {
                    bVar2.l(!z18, h0Var);
                }
            }
            boolean z19 = z18 || j0Var.g();
            k6 k6VarA = aVar.a(j0Var.f85925a);
            if (k6VarA == null || (h7VarG2 = k6VarA.g2()) == null || (bVar = h7VarG2.H) == null) {
                return;
            }
            if ((bVar.getCapsuleView().getVisibility() == 0 && !z19) || (bVar.getCapsuleView().getVisibility() == 4 && z19)) {
                z17 = true;
            }
            rd1.b bVar3 = z17 ? bVar : null;
            if (bVar3 != null) {
                bVar3.l(z19, h0Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean k(android.view.MotionEvent r10) {
        /*
            r9 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.o.g(r10, r0)
            com.tencent.mm.plugin.appbrand.k6 r0 = r9.f85968a
            com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 r0 = r0.f79175w2
            r1 = 0
            if (r0 == 0) goto L5f
            com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar r2 = r0.c()
            r3 = 1
            if (r2 == 0) goto L51
            float r4 = r10.getRawX()
            float r10 = r10.getRawY()
            r5 = 2
            int[] r5 = new int[r5]
            android.view.View r2 = r2.getCloseButton()
            if (r2 != 0) goto L25
            goto L4c
        L25:
            r2.getLocationOnScreen(r5)
            r6 = r5[r1]
            r5 = r5[r3]
            int r7 = r2.getWidth()
            int r2 = r2.getHeight()
            float r8 = (float) r6
            int r8 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r8 < 0) goto L4c
            int r6 = r6 + r7
            float r6 = (float) r6
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 > 0) goto L4c
            float r4 = (float) r5
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 < 0) goto L4c
            int r5 = r5 + r2
            float r2 = (float) r5
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 > 0) goto L4c
            r10 = r3
            goto L4d
        L4c:
            r10 = r1
        L4d:
            if (r10 != r3) goto L51
            r10 = r3
            goto L52
        L51:
            r10 = r1
        L52:
            if (r10 == 0) goto L56
        L54:
            r1 = r3
            goto L5f
        L56:
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r10 = r0.e()
            boolean r10 = r10.A
            if (r10 != 0) goto L5f
            goto L54
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.k(android.view.MotionEvent):boolean");
    }

    public final boolean l() {
        boolean z16 = this.f85976i;
        com.tencent.mm.plugin.appbrand.widget.q qVar = this.f85974g;
        if (z16) {
            return qVar.getHeight() == this.f85984q;
        }
        boolean z17 = qVar.getHeight() == e();
        qVar.getHeight();
        return z17;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void m(int i16) {
        this.C.a(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0093 A[Catch: all -> 0x00ad, TryCatch #1 {all -> 0x00ad, blocks: (B:17:0x0035, B:21:0x003d, B:23:0x0046, B:25:0x004c, B:38:0x0067, B:40:0x006f, B:42:0x0075, B:44:0x007f, B:46:0x0087, B:47:0x008b, B:50:0x0095, B:49:0x0093), top: B:97:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean n(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.n(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cc  */
    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(int r11, int r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.o(int, int, int, int):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public boolean p(Animator.AnimatorListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        Animator animator = this.E;
        if (!(animator != null && animator.isRunning())) {
            return false;
        }
        Animator animator2 = this.E;
        kotlin.jvm.internal.o.d(animator2);
        animator2.addListener(listener);
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void q(int i16, int i17) {
        this.f85984q = i16;
        this.f85985r = i17;
        m2.j("MicroMsg.WxaHalfScreenGestureControllerImp", "defaultViewHeight=" + i16 + "  maxViewHeight=" + i17, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void r() {
        StringBuilder sb6 = new StringBuilder("[cancelAnimate] lastContainerAnimator isRuning:");
        Animator animator = this.E;
        sb6.append(animator != null ? Boolean.valueOf(animator.isRunning()) : null);
        m2.j("MicroMsg.WxaHalfScreenGestureControllerImp", sb6.toString(), null);
        Animator animator2 = this.E;
        boolean z16 = false;
        if (animator2 != null && animator2.isRunning()) {
            z16 = true;
        }
        if (z16) {
            Animator animator3 = this.E;
            if (animator3 != null) {
                animator3.cancel();
            }
            this.E = null;
            m2.j("MicroMsg.WxaHalfScreenGestureControllerImp", "[cancelAnimate] cancel last container animator", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0101  */
    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(com.tencent.mm.plugin.appbrand.widget.c0 r11, android.animation.AnimatorListenerAdapter r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.s(com.tencent.mm.plugin.appbrand.widget.c0, android.animation.AnimatorListenerAdapter, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f1, code lost:
    
        if (r1 != false) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0126 A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #1 {all -> 0x012d, blocks: (B:39:0x0079, B:41:0x0082, B:43:0x0088, B:45:0x0092, B:47:0x0098, B:52:0x00a4, B:57:0x00ae, B:60:0x00b6, B:62:0x00c0, B:64:0x00c6, B:75:0x00db, B:77:0x00f3, B:80:0x00fc, B:82:0x0104, B:84:0x010a, B:86:0x0112, B:88:0x011a, B:89:0x011e, B:91:0x0126), top: B:167:0x0079 }] */
    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean t(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.u0.t(android.view.MotionEvent):boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void u(com.tencent.mm.plugin.appbrand.widget.e0 e0Var) {
        this.B = e0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void v(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27) {
        this.f85976i = z17;
        this.f85979l = z16;
        this.f85980m = z18;
        this.f85981n = z19;
        this.f85982o = z26;
        this.f85983p = z27;
    }

    public final void x() {
        z(l.f85944d);
        MotionEvent motionEvent = this.f85969b;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.f85969b = null;
        VelocityTracker velocityTracker = this.f85986s;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f85986s = null;
        MotionEvent motionEvent2 = this.f85970c;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.f85970c = null;
        this.f85988u = false;
        this.f85989v = false;
        this.f85992y = 0;
        this.f85973f = 0;
        this.f85993z = false;
        this.A = false;
        p5 pageView = this.f85968a.d0().getPageView();
        if (pageView instanceof h7) {
            h7 h7Var = (h7) pageView;
            if (h7Var.Y0() instanceof f7) {
                ((f7) h7Var.Y0()).I.remove(this);
                return;
            }
            if (h7Var.Y0() instanceof ne.w) {
                if ("wxca8d4b8e8feedc2a".equals(h7Var.T1().f70470m)) {
                    m2.s("MicroMsg.AppBrandPageViewWC", "removeOverScrolledListener ignore, miniStore", null);
                    return;
                }
                ne.w wVar = (ne.w) h7Var.Y0();
                wVar.getClass();
                m2.j("Luggage.MPPageRendererSkylineImpl", "removeOverScrolledListener l:%s", this);
                Set set = wVar.H;
                set.remove(this);
                if (set.size() == 0) {
                    wVar.j0().listenRootScrollViewChange(wVar.M());
                    SkylineRuntime skylineRuntimeJ0 = wVar.j0();
                    if (skylineRuntimeJ0 != null) {
                        int iM = wVar.M();
                        m2.j("Luggage.MPPageRendererSkylineImpl", "skylineRuntime:%s componentId:%d", skylineRuntimeJ0, Integer.valueOf(iM));
                        skylineRuntimeJ0.removeSkylineScrollViewChange(iM, wVar.I);
                    }
                }
            }
        }
    }

    public final void y(MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.f85969b;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.f85969b = MotionEvent.obtain(motionEvent);
    }

    public final void z(l dragState) {
        if (this.f85972e == dragState) {
            return;
        }
        m2.j("MicroMsg.WxaHalfScreenGestureControllerImp", "setDragStatus " + this.f85972e + " -> " + dragState, null);
        this.f85972e = dragState;
        j0 j0Var = this.f85968a.f79175w2;
        if (j0Var != null) {
            kotlin.jvm.internal.o.g(dragState, "dragState");
            if (dragState == l.f85944d) {
                com.tencent.mm.plugin.appbrand.widget.f0 f0Var = j0Var.f85928d;
                if ((f0Var != null ? f0Var.getCurrentStatus() : null) == com.tencent.mm.plugin.appbrand.widget.o0.f86517f) {
                    j0Var.v();
                }
            }
            int iOrdinal = dragState.ordinal();
            if (iOrdinal == 0) {
                v vVar = new v(j0Var);
                com.tencent.mm.plugin.appbrand.widget.f0 f0Var2 = j0Var.f85928d;
                if (f0Var2 != null && f0Var2.p(vVar)) {
                    return;
                }
                j0Var.m();
                return;
            }
            if (iOrdinal != 1) {
                return;
            }
            h7 h7VarG2 = j0Var.f85925a.g2();
            za zaVarJ2 = h7VarG2 != null ? h7VarG2.j2() : null;
            com.tencent.mm.plugin.appbrand.page.x xVar = zaVarJ2 instanceof com.tencent.mm.plugin.appbrand.page.x ? (com.tencent.mm.plugin.appbrand.page.x) zaVarJ2 : null;
            if (xVar != null) {
                xVar.R0(true, ((Boolean) j0Var.f85932h.getValue()).booleanValue() ? gb1.b.f237071e : gb1.b.f237070d);
            }
        }
    }
}
