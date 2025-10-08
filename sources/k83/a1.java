package k83;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.transition.AutoTransition;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionSet;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class a1 implements View.OnClickListener {

    /* renamed from: J */
    public static int f287264J = 1;
    public de5.c A;
    public androidx.lifecycle.k0 B;
    public androidx.lifecycle.k0 C;
    public androidx.lifecycle.k0 D;
    public androidx.lifecycle.k0 E;
    public androidx.lifecycle.k0 F;
    public boolean G;
    public final o55.r H;
    public boolean I;

    /* renamed from: d */
    public final MultiTalkMainUI f287265d;

    /* renamed from: e */
    public final oh5.g f287266e;

    /* renamed from: f */
    public final oh5.g f287267f;

    /* renamed from: g */
    public final oh5.g f287268g;

    /* renamed from: h */
    public final oh5.g f287269h;

    /* renamed from: i */
    public final oh5.g f287270i;

    /* renamed from: m */
    public final oh5.g f287271m;

    /* renamed from: n */
    public final oh5.g f287272n;

    /* renamed from: o */
    public boolean f287273o;

    /* renamed from: p */
    public int f287274p;

    /* renamed from: q */
    public di5.l f287275q;

    /* renamed from: r */
    public int f287276r;

    /* renamed from: s */
    public boolean f287277s;

    /* renamed from: t */
    public View f287278t;

    /* renamed from: u */
    public boolean f287279u;

    /* renamed from: v */
    public final oh5.g f287280v;

    /* renamed from: w */
    public final oh5.g f287281w;

    /* renamed from: x */
    public int f287282x;

    /* renamed from: y */
    public Boolean f287283y;

    /* renamed from: z */
    public boolean f287284z;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a1(com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI r3) {
        /*
            r2 = this;
            java.lang.String r0 = "mainUI"
            kotlin.jvm.internal.o.g(r3, r0)
            r2.<init>()
            r2.f287265d = r3
            k83.z0 r0 = new k83.z0
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287266e = r0
            k83.v r0 = new k83.v
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287267f = r0
            k83.v0 r0 = new k83.v0
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287268g = r0
            k83.u0 r0 = new k83.u0
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287269h = r0
            k83.r0 r0 = new k83.r0
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287270i = r0
            k83.b0 r0 = new k83.b0
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287271m = r0
            k83.u r0 = new k83.u
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287272n = r0
            com.tencent.mm.plugin.multitalk.model.v0 r0 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            java.util.Map r0 = r0.V
            java.lang.String r1 = "panel_mini_info"
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L76
            boolean r1 = r0 instanceof java.lang.Boolean
            if (r1 == 0) goto L6e
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L6f
        L6e:
            r0 = 0
        L6f:
            if (r0 == 0) goto L76
            boolean r0 = r0.booleanValue()
            goto L77
        L76:
            r0 = 0
        L77:
            r2.f287273o = r0
            r0 = 2147483647(0x7fffffff, float:NaN)
            r2.f287274p = r0
            k83.t0 r0 = k83.t0.f287616d
            r2.f287275q = r0
            r0 = 1
            r2.f287279u = r0
            k83.w0 r0 = new k83.w0
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287280v = r0
            k83.w r0 = new k83.w
            r0.<init>(r2)
            oh5.g r0 = oh5.h.a(r0)
            r2.f287281w = r0
            o55.r r0 = new o55.r
            androidx.appcompat.app.AppCompatActivity r3 = r3.getContext()
            r0.<init>(r3)
            r2.H = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.a1.<init>(com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI):void");
    }

    public static final void a(a1 a1Var, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "setCurrentY: from " + a1Var.f287274p + " to " + i16, null);
        if (a1Var.f287274p == i16) {
            return;
        }
        a1Var.f287274p = i16;
        a1Var.b(a1Var.f287276r, false);
    }

    public final void b(int i16, boolean z16) {
        StringBuilder sb6 = new StringBuilder("checkNeedFold: ");
        sb6.append(i16);
        sb6.append(", expandedPanelHeight: ");
        oh5.g gVar = this.f287281w;
        sb6.append(((Number) ((oh5.n) gVar).getValue()).floatValue());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", sb6.toString(), null);
        this.f287276r = i16;
        if (this.f287273o) {
            if (z16) {
                h(((float) i16) < ((Number) ((oh5.n) gVar).getValue()).floatValue(), false);
            }
        } else if (i16 > this.f287274p) {
            this.f287273o = true;
            Map miniInfoHolder = com.tencent.mm.plugin.multitalk.model.e3.sa().V;
            kotlin.jvm.internal.o.f(miniInfoHolder, "miniInfoHolder");
            ((HashMap) miniInfoHolder).put("panel_mini_info", Boolean.TRUE);
            h(((float) i16) < ((Number) ((oh5.n) gVar).getValue()).floatValue(), false);
        }
    }

    public final View c() {
        return (View) this.f287272n.getValue();
    }

    public final FrameLayout d() {
        return (FrameLayout) ((oh5.n) this.f287267f).getValue();
    }

    public final n5.j0 e() {
        return (n5.j0) ((oh5.n) this.f287269h).getValue();
    }

    public final com.tencent.mm.plugin.multitalk.ui.b0 f() {
        return (com.tencent.mm.plugin.multitalk.ui.b0) ((oh5.n) this.f287266e).getValue();
    }

    public final void g(int i16, int i17, int i18) {
        if (!this.f287273o) {
            if (this.f287284z) {
                return;
            }
            View viewFindViewById = this.f287265d.findViewById(R.id.k6o);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new x(this, i16));
            }
            ImageView imageView = (ImageView) this.f287265d.findViewById(R.id.i2s);
            if (imageView != null) {
                imageView.setVisibility(0);
                imageView.setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_arrow, -1));
            }
            TextView textView = (TextView) this.f287265d.findViewById(R.id.p80);
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(i18);
            }
            this.f287284z = true;
            rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
            t0Var.getClass();
            t0Var.z(new y(this), i17 * 1000, false);
            return;
        }
        if (this.f287284z) {
            return;
        }
        ViewGroup viewGroup = e().f308804c;
        kotlin.jvm.internal.o.f(viewGroup, "getSceneRoot(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "handleBadNetworkLogic: showView", null);
        View viewFindViewById2 = viewGroup.findViewById(R.id.k6o);
        if (viewFindViewById2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "handleBadNetworkLogic$initNetView", "(ILcom/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic;ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "handleBadNetworkLogic$initNetView", "(ILcom/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic;ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new a0(this, i16));
        }
        ((TextView) viewGroup.findViewById(R.id.p80)).setText(i18);
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.i2s);
        if (imageView2 != null) {
            imageView2.setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_arrow, -1));
        }
        View viewFindViewById3 = viewGroup.findViewById(R.id.v3);
        ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
        layoutParams.height += viewGroup.getResources().getDimensionPixelSize(R.dimen.a70);
        viewFindViewById3.setLayoutParams(layoutParams);
        this.f287284z = true;
        de5.c cVar = this.A;
        if (cVar != null) {
            cVar.cancel(false);
        }
        rd5.t0 t0Var2 = (rd5.t0) rd5.t0.f344539d;
        t0Var2.getClass();
        this.A = t0Var2.z(new z(this), i17 * 1000, false);
    }

    public final void h(boolean z16, boolean z17) {
        if (z17) {
            this.f287273o = true;
            Map miniInfoHolder = com.tencent.mm.plugin.multitalk.model.e3.sa().V;
            kotlin.jvm.internal.o.f(miniInfoHolder, "miniInfoHolder");
            ((HashMap) miniInfoHolder).put("panel_mini_info", Boolean.TRUE);
        }
        boolean z18 = this.f287273o;
        MultiTalkMainUI multiTalkMainUI = this.f287265d;
        if (z18) {
            View viewC = c();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewC, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            d().setVisibility(0);
            View viewFindViewById = multiTalkMainUI.findViewById(R.id.k6o);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            this.f287277s = z16;
            d().setVisibility(0);
            TransitionSet transitionSet = new TransitionSet();
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.b(R.id.v3);
            changeBounds.b(R.id.jwo);
            changeBounds.b(R.id.jwb);
            changeBounds.b(R.id.jxe);
            changeBounds.b(R.id.nye);
            changeBounds.f8065f = 300L;
            transitionSet.Y(changeBounds);
            AutoTransition autoTransition = new AutoTransition();
            autoTransition.W(R.id.jwp);
            autoTransition.W(R.id.jwc);
            autoTransition.W(R.id.jxf);
            autoTransition.W(R.id.k6o);
            autoTransition.Z(150L);
            autoTransition.f8064e = z16 ? 150L : 0L;
            transitionSet.Y(autoTransition);
            transitionSet.U(new c0(this));
            if (z16) {
                n5.g1.c(e(), transitionSet);
                ViewGroup viewGroup = e().f308804c;
                kotlin.jvm.internal.o.f(viewGroup, "getSceneRoot(...)");
                i(viewGroup);
                f287264J = 2;
                return;
            }
            oh5.g gVar = this.f287268g;
            n5.g1.c((n5.j0) ((oh5.n) gVar).getValue(), transitionSet);
            ViewGroup viewGroup2 = ((n5.j0) ((oh5.n) gVar).getValue()).f308804c;
            kotlin.jvm.internal.o.f(viewGroup2, "getSceneRoot(...)");
            i(viewGroup2);
            f287264J = 3;
            return;
        }
        View viewC2 = c();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewC2, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewC2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewC2, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        d().setVisibility(8);
        RelativeLayout relativeLayout = (RelativeLayout) multiTalkMainUI.findViewById(R.id.gwx);
        relativeLayout.removeAllViews();
        RelativeLayout relativeLayout2 = (RelativeLayout) multiTalkMainUI.findViewById(R.id.cib);
        relativeLayout2.removeAllViews();
        if (c() != null) {
            ViewGroup.LayoutParams layoutParams = c().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.bottomMargin = ((int) ((is4.a.k(multiTalkMainUI) * 3.6d) / 100)) + this.f287282x;
            c().setLayoutParams(layoutParams2);
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(13);
        relativeLayout2.addView((ConstraintLayout) ((oh5.n) this.f287270i).getValue(), layoutParams3);
        relativeLayout.addView((RelativeLayout) ((oh5.n) this.f287271m).getValue());
        c().findViewById(R.id.nye).setOnClickListener(this);
        View viewFindViewById2 = c().findViewById(R.id.jw9);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "initNormalControl", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "initNormalControl", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MultiTalkControlIconLayout multiTalkControlIconLayout = (MultiTalkControlIconLayout) c().findViewById(R.id.jwo);
        multiTalkControlIconLayout.setOnClickListener(new i0(this, multiTalkControlIconLayout));
        androidx.lifecycle.k0 k0Var = this.C;
        if (k0Var != null) {
            f().f141448e.removeObserver(k0Var);
        }
        j0 j0Var = new j0(multiTalkControlIconLayout);
        f().f141448e.observe(multiTalkMainUI, j0Var);
        this.C = j0Var;
        this.G = ((jk.g) ((jt.s0) bv4.n0.c(jt.s0.class))).ga(com.tencent.mm.plugin.multitalk.model.e3.ga().f342963o.a());
        MultiTalkControlIconLayout multiTalkControlIconLayout2 = (MultiTalkControlIconLayout) c().findViewById(R.id.jwb);
        multiTalkControlIconLayout2.setOnClickListener(new k0(this, multiTalkControlIconLayout2));
        androidx.lifecycle.k0 k0Var2 = this.D;
        if (k0Var2 != null) {
            f().f141450g.removeObserver(k0Var2);
        }
        l0 l0Var = new l0(this, multiTalkControlIconLayout2);
        f().f141450g.observe(multiTalkMainUI, l0Var);
        this.D = l0Var;
        androidx.lifecycle.k0 k0Var3 = this.F;
        if (k0Var3 != null) {
            f().f141452i.removeObserver(k0Var3);
        }
        d0 d0Var = new d0(this, multiTalkControlIconLayout2);
        f().f141452i.observe(multiTalkMainUI, d0Var);
        this.F = d0Var;
        MultiTalkControlIconLayout multiTalkControlIconLayout3 = (MultiTalkControlIconLayout) c().findViewById(R.id.jxe);
        multiTalkControlIconLayout3.setOnClickListener(new e0(this, multiTalkControlIconLayout3));
        androidx.lifecycle.k0 k0Var4 = this.B;
        if (k0Var4 != null) {
            f().f141454n.removeObserver(k0Var4);
        }
        f0 f0Var = new f0(multiTalkControlIconLayout3);
        f().f141454n.observe(multiTalkMainUI, f0Var);
        this.B = f0Var;
        androidx.lifecycle.k0 k0Var5 = this.E;
        if (k0Var5 != null) {
            f().f141465y.removeObserver(k0Var5);
        }
        g0 g0Var = new g0(multiTalkControlIconLayout3);
        f().f141465y.observe(multiTalkMainUI, g0Var);
        this.E = g0Var;
        c().post(new h0(this));
        f287264J = 1;
    }

    public final void i(ViewGroup viewGroup) {
        de5.c cVar = this.A;
        if (cVar != null) {
            cVar.cancel(false);
        }
        View viewFindViewById = e().f308804c.findViewById(R.id.k6o);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "resetNetTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "resetNetTip", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f287284z = false;
        this.f287278t = viewGroup;
        viewGroup.post(new o0(this, viewGroup));
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.jqo);
        MultiTalkMainUI multiTalkMainUI = this.f287265d;
        imageView.setBackground(gk.e(multiTalkMainUI, R.raw.icons_filled_arrow, -1));
        if (!this.I) {
            com.tencent.mm.plugin.multitalk.model.u0.h(true, false);
            this.I = true;
        }
        viewGroup.findViewById(R.id.nye).setOnClickListener(this);
        viewGroup.findViewById(R.id.jqn).setOnClickListener(this);
        ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id.jxe);
        TextView textView = (TextView) viewGroup.findViewById(R.id.jxf);
        androidx.lifecycle.k0 k0Var = this.B;
        if (k0Var != null) {
            f().f141454n.removeObserver(k0Var);
        }
        p0 p0Var = new p0(imageView2, textView, this);
        f().f141454n.observe(multiTalkMainUI, p0Var);
        this.B = p0Var;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) viewGroup.findViewById(R.id.jwo);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.jwp);
        androidx.lifecycle.k0 k0Var2 = this.C;
        if (k0Var2 != null) {
            f().f141448e.removeObserver(k0Var2);
        }
        q0 q0Var = new q0(imageView3, textView2, this);
        f().f141448e.observe(multiTalkMainUI, q0Var);
        this.C = q0Var;
        imageView3.setOnClickListener(this);
        ImageView imageView4 = (ImageView) viewGroup.findViewById(R.id.jwb);
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.jwc);
        androidx.lifecycle.k0 k0Var3 = this.D;
        if (k0Var3 != null) {
            f().f141450g.removeObserver(k0Var3);
        }
        m0 m0Var = new m0(this, imageView4, textView3);
        f().f141450g.observe(multiTalkMainUI, m0Var);
        this.D = m0Var;
        imageView4.setOnClickListener(this);
        androidx.lifecycle.k0 k0Var4 = this.E;
        if (k0Var4 != null) {
            f().f141465y.removeObserver(k0Var4);
        }
        n0 n0Var = new n0(imageView2, textView);
        f().f141465y.observe(multiTalkMainUI, n0Var);
        this.E = n0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "checkNaviHeight() called with: h = " + this.f287282x + ' ' + this.f287283y + ' ' + this.f287277s + ' ', null);
        this.f287283y = Boolean.valueOf(this.f287277s);
        int i16 = this.f287282x;
        ViewGroup viewGroup2 = e().f308804c;
        View viewFindViewById2 = viewGroup2.findViewById(R.id.cif);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
        layoutParams.height = layoutParams.height + i16;
        viewFindViewById2.setLayoutParams(layoutParams);
        View viewFindViewById3 = viewGroup2.findViewById(R.id.v3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById3.getLayoutParams();
        layoutParams2.height += i16;
        viewFindViewById3.setLayoutParams(layoutParams2);
        View viewFindViewById4 = viewGroup2.findViewById(R.id.nye);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams3 = viewFindViewById4.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin += i16;
            viewFindViewById4.setLayoutParams(marginLayoutParams);
        }
        View viewFindViewById5 = viewGroup2.findViewById(R.id.jqn);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams4 = viewFindViewById5.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.bottomMargin += i16;
            viewFindViewById5.setLayoutParams(marginLayoutParams2);
        }
        Guideline guideline = (Guideline) viewGroup2.findViewById(R.id.cid);
        if (guideline != null) {
            guideline.setGuidelineEnd((int) (guideline.getResources().getDimension(R.dimen.a71) + i16));
        }
        Guideline guideline2 = (Guideline) viewGroup2.findViewById(R.id.cie);
        if (guideline2 != null) {
            guideline2.setGuidelineEnd(i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x019f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(android.view.View r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.a1.onClick(android.view.View):void");
    }
}
