package k83;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.widget.ScreenCastBigView;
import com.tencent.mm.plugin.multitalk.ui.widget.avatar_view.MultiTalkAvatarLayout;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.uf;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;

/* loaded from: classes12.dex */
public final class g3 {

    /* renamed from: a, reason: collision with root package name */
    public final MultiTalkMainUI f287392a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f287393b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f287394c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f287395d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f287396e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f287397f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f287398g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f287399h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f287400i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f287401j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f287402k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f287403l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f287404m;

    /* renamed from: n, reason: collision with root package name */
    public final l83.x f287405n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f287406o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f287407p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f287408q;

    /* renamed from: r, reason: collision with root package name */
    public String f287409r;

    /* renamed from: s, reason: collision with root package name */
    public final androidx.lifecycle.k0 f287410s;

    /* renamed from: t, reason: collision with root package name */
    public o83.a f287411t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f287412u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f287413v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f287414w;

    /* renamed from: x, reason: collision with root package name */
    public final androidx.lifecycle.k0 f287415x;

    public g3(MultiTalkMainUI mainUI) {
        kotlin.jvm.internal.o.g(mainUI, "mainUI");
        this.f287392a = mainUI;
        this.f287393b = oh5.h.a(new f3(this));
        this.f287394c = oh5.h.a(new d2(this));
        this.f287395d = oh5.h.a(new z1(this));
        this.f287396e = oh5.h.a(new r2(this));
        this.f287397f = oh5.h.a(new y1(this));
        this.f287398g = oh5.h.a(new d3(this));
        this.f287399h = oh5.h.a(new e3(this));
        this.f287400i = oh5.h.a(new o2(this));
        this.f287401j = oh5.h.a(new a3(this));
        this.f287402k = oh5.h.a(new p2(this));
        this.f287403l = oh5.h.a(new q2(this));
        this.f287404m = oh5.h.a(new f2(this));
        this.f287405n = new l83.x(this);
        this.f287406o = oh5.h.a(new z2(this));
        this.f287407p = oh5.h.a(new c3(this));
        this.f287408q = oh5.h.a(new a2(this));
        this.f287409r = "";
        this.f287410s = new b3(this);
        this.f287412u = true;
        this.f287414w = oh5.h.a(new y2(this));
        this.f287415x = new b2(this);
    }

    public static final void a(g3 g3Var) {
        g3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "onMiniMultitalkClicked", null);
        com.tencent.mm.plugin.multitalk.model.u0.f141335a++;
        com.tencent.mm.plugin.multitalk.model.e3.sa().C(true);
        com.tencent.mm.plugin.multitalk.model.u0.a(8);
    }

    public final void b() {
        if (kotlin.jvm.internal.o.b(l().f141454n.getValue(), Boolean.TRUE)) {
            MultiTalkMainUI multiTalkMainUI = this.f287392a;
            u7.m(multiTalkMainUI, multiTalkMainUI.getResources().getString(R.string.ibf));
        }
        l().B3(Boolean.FALSE);
    }

    public final void c() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "dismissView viewShowing: " + this.f287413v, null);
        this.f287413v = false;
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f287394c).getValue();
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            d().setOnMaxYChanged(g2.f287391d);
            d().setLayoutAdapter(null);
        }
        e().f287283y = null;
        m();
        l().f141458r.removeObserver(this.f287410s);
        l().f141454n.removeObserver(this.f287415x);
    }

    public final MultiTalkAvatarLayout d() {
        return (MultiTalkAvatarLayout) ((oh5.n) this.f287395d).getValue();
    }

    public final a1 e() {
        return (a1) ((oh5.n) this.f287404m).getValue();
    }

    public final WeImageButton f() {
        return (WeImageButton) ((oh5.n) this.f287400i).getValue();
    }

    public final View g() {
        return (View) ((oh5.n) this.f287402k).getValue();
    }

    public final View h() {
        return (View) ((oh5.n) this.f287396e).getValue();
    }

    public final ScreenCastBigView i() {
        return (ScreenCastBigView) ((oh5.n) this.f287401j).getValue();
    }

    public final View j() {
        return (View) ((oh5.n) this.f287398g).getValue();
    }

    public final View k() {
        return (View) ((oh5.n) this.f287399h).getValue();
    }

    public final com.tencent.mm.plugin.multitalk.ui.b0 l() {
        return (com.tencent.mm.plugin.multitalk.ui.b0) ((oh5.n) this.f287393b).getValue();
    }

    public final void m() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "hidePageElement: ", null);
        if (this.f287412u) {
            this.f287412u = false;
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(150L);
            View viewK = k();
            if (viewK != null) {
                viewK.setAnimation(alphaAnimation);
            }
            View viewK2 = k();
            if (viewK2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(viewK2, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "hidePageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewK2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewK2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "hidePageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewJ = j();
            if (viewJ != null) {
                viewJ.setAnimation(alphaAnimation);
            }
            View viewJ2 = j();
            if (viewJ2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(viewJ2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "hidePageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewJ2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewJ2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "hidePageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            a1 a1VarE = e();
            a1VarE.getClass();
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setDuration(150L);
            View view = a1VarE.f287278t;
            if (view != null) {
                view.setAnimation(alphaAnimation2);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "hidePanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "hidePanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    public final void n() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "inflateView viewShowing: " + this.f287413v, null);
        this.f287413v = true;
        MultiTalkMainUI multiTalkMainUI = this.f287392a;
        View viewFindViewById = multiTalkMainUI.findViewById(R.id.nyf);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "inflateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "inflateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((FrameLayout) ((oh5.n) this.f287394c).getValue()).setVisibility(0);
        View view = (View) ((oh5.n) this.f287397f).getValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "inflateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "inflateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        d().setLayoutAdapter(this.f287405n);
        d().setOnMaxYChanged(new i2(e()));
        e().h(false, false);
        l().f141456p.observe(multiTalkMainUI, new j2(this));
        View viewFindViewById2 = multiTalkMainUI.findViewById(R.id.nyg);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "inflateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "inflateView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f().setOnClickListener(new k2(this));
        if (oj.y() || uf.d(multiTalkMainUI.getTaskId())) {
            oh5.g gVar = this.f287408q;
            ((WeImageView) ((oh5.n) gVar).getValue()).setVisibility(0);
            f().setVisibility(8);
            ((WeImageView) ((oh5.n) gVar).getValue()).setOnClickListener(new n2(this));
        }
        if (com.tencent.mm.sdk.platformtools.z.f182626k) {
            View viewH = h();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewH, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewH, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            h().setBackground(gk.e(multiTalkMainUI, R.raw.icons_outlined_board, multiTalkMainUI.getResources().getColor(R.color.f35393an)));
            if (r83.j.a()) {
                View viewG = g();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewG, arrayList5.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewG.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewG, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
                jc3.i.ga().k((j83.a) ((oh5.n) this.f287403l).getValue());
            }
            h().setOnClickListener(new c2(this));
        } else {
            View viewH2 = h();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(viewH2, arrayList6.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewH2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewG2 = g();
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewG2, arrayList7.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewG2.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewG2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "checkScreenProjector", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        q();
        androidx.lifecycle.g0 g0Var = l().f141454n;
        androidx.lifecycle.k0 k0Var = this.f287415x;
        g0Var.removeObserver(k0Var);
        l().f141454n.observe(multiTalkMainUI, k0Var);
        l().f141458r.observe(multiTalkMainUI, this.f287410s);
    }

    public final void o(int i16) {
        MMKV mmkvMmkvWithID;
        try {
            mmkvMmkvWithID = MMKV.mmkvWithID("com.tecent.wx.voip.voipHasShownChangeToCelluarTipHistoryMultiTalk");
            kotlin.jvm.internal.o.f(mmkvMmkvWithID, "mmkvWithID(...)");
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MT.MultiTalkNewTalkingUILogic", e16.toString(), new Object[0]);
        }
        if (mmkvMmkvWithID.getBoolean("voipHasShownChangeToCelluarTipHistory", false)) {
            return;
        }
        mmkvMmkvWithID.encode("voipHasShownChangeToCelluarTipHistory", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "showNetWorkChangeMobileNet: " + i16, null);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        MultiTalkMainUI multiTalkMainUI = this.f287392a;
        Object systemService = multiTalkMainUI.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        if (displayMetrics.heightPixels / displayMetrics.density <= 540.0f) {
            u7.n(multiTalkMainUI, multiTalkMainUI.getString(R.string.k_y));
            return;
        }
        a1 a1VarE = e();
        a1VarE.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "showNetWorkChangeMobileNet: " + i16, null);
        a1VarE.g(1, i16, R.string.k_y);
    }

    public final void p(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "showNetWorkCostMax: " + i16, null);
        if (com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.s()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "showNetWorkCostMax: real show " + i16, null);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            MultiTalkMainUI multiTalkMainUI = this.f287392a;
            Object systemService = multiTalkMainUI.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            if (displayMetrics.heightPixels / displayMetrics.density <= 540.0f) {
                u7.n(multiTalkMainUI, multiTalkMainUI.getString(R.string.k_x));
                return;
            }
            a1 a1VarE = e();
            a1VarE.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "showNetWorkCostMax: " + i16, null);
            a1VarE.g(2, i16, R.string.k_x);
        }
    }

    public final void q() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkNewTalkingUILogic", "showPageElement: ", null);
        if (this.f287412u) {
            return;
        }
        this.f287412u = true;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(150L);
        k().setAnimation(alphaAnimation);
        View viewK = k();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewK, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "showPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewK.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewK, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "showPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        j().setAnimation(alphaAnimation);
        View viewJ = j();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewJ, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "showPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewJ.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewJ, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "showPageElement", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        a1 a1VarE = e();
        a1VarE.getClass();
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(150L);
        View view = a1VarE.f287278t;
        if (view != null) {
            view.setAnimation(alphaAnimation2);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "showPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/ControlPanelLogic", "showPanel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void r(boolean z16) {
        oh5.g gVar = this.f287408q;
        oh5.g gVar2 = this.f287397f;
        MultiTalkMainUI multiTalkMainUI = this.f287392a;
        if (z16) {
            f().setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_back, -1));
            f().setIconColor(-1);
            k().getLayoutParams().height = is4.a.b(multiTalkMainUI, 52) + oj.p(multiTalkMainUI);
            k().setBackgroundColor(multiTalkMainUI.getResources().getColor(R.color.f35702jg));
            View viewH = h();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewH, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((WeImageView) ((oh5.n) gVar).getValue()).setVisibility(8);
            f().setVisibility(0);
            return;
        }
        f().setImageDrawable(gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_outlined_mini_windows_new, -1));
        f().setIconColor(-1);
        k().getLayoutParams().height = is4.a.a(multiTalkMainUI, multiTalkMainUI.getResources().getDimension(R.dimen.a5n));
        k().setBackground(multiTalkMainUI.getResources().getDrawable(R.drawable.aqk));
        View viewH2 = h();
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewH2, arrayList3.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewH2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewH2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = (View) ((oh5.n) gVar2).getValue();
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkNewTalkingUILogic", "switchTopControlStyle", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (oj.y() || uf.d(multiTalkMainUI.getTaskId())) {
            ((WeImageView) ((oh5.n) gVar).getValue()).setVisibility(0);
            f().setVisibility(8);
        }
    }
}
