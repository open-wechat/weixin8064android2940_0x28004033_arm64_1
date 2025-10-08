package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.model.danmakuitem.LiveFreeFloatMsgConvert;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.view.MMPAGView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import wq4.by3;
import wq4.cy3;
import wq4.ku1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class ks implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final nr f107218d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f107219e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f107220f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f107221g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f107222h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f107223i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f107224m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f107225n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f107226o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f107227p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f107228q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f107229r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f107230s;

    /* renamed from: t, reason: collision with root package name */
    public int f107231t;

    /* renamed from: u, reason: collision with root package name */
    public int f107232u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f107233v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f107234w;

    public ks(nr plugin) {
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f107218d = plugin;
        this.f107219e = oh5.h.a(new yr(this));
        this.f107220f = oh5.h.a(new xr(this));
        this.f107221g = oh5.h.a(new zr(this));
        this.f107222h = oh5.h.a(new js(this));
        this.f107223i = oh5.h.a(new gs(this));
        this.f107224m = oh5.h.a(new wr(this));
        this.f107225n = oh5.h.a(new es(this));
        this.f107226o = oh5.h.a(new vr(this));
        this.f107228q = new ArrayList();
        this.f107229r = oh5.h.a(new ds(this));
        this.f107230s = oh5.h.a(new cs(this));
        this.f107232u = plugin.f3734d.getContext().getResources().getDimensionPixelOffset(R.dimen.f36487c6);
        this.f107233v = oh5.h.a(new as(this));
        this.f107234w = oh5.h.a(new fs(this));
    }

    public final void a(String source, String clientMsgId, int i16, int i17) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(clientMsgId, "clientMsgId");
        if ((i16 != 0 && i16 != 4) || (i16 == 4 && (i17 == -200018 || i17 == -200014 || i17 == -200017 || i17 == -100075))) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveInputPluginDanmaku", "afterPostMsg: don't consume coin, source=" + source + ", errType=" + i16 + ", errCode=" + i17 + ", clientMsgId=" + clientMsgId, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveInputPluginDanmaku", "afterPostMsg: source=" + source + ", errType=" + i16 + ", errCode=" + i17 + ", clientMsgId=" + clientMsgId, null);
        ah0.v.V(new pr(this, source, clientMsgId));
    }

    public final void b() throws Resources.NotFoundException, IOException {
        Object next;
        String string;
        FrameLayout.LayoutParams layoutParams;
        if (g().getVisibility() != 0 || g().getParent() == null) {
            return;
        }
        Iterator it = this.f107228q.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((ub2.k) next).f371842e) {
                    break;
                }
            }
        }
        ub2.k kVar = (ub2.k) next;
        if (kVar == null) {
            return;
        }
        rb2.i0 i0Var = rb2.j0.f343977y;
        by3 by3Var = kVar.f371841d;
        int integer = by3Var.getInteger(0);
        cy3 cy3Var = (cy3) by3Var.getCustom(4);
        if (cy3Var == null || (string = cy3Var.getString(0)) == null) {
            string = "";
        }
        ku1 ku1VarA = i0Var.a("", 1, integer, string);
        th1 th1Var = new th1();
        nr nrVar = this.f107218d;
        th1Var.set(11, ((zd2.v0) nrVar.S0().a(zd2.v0.class)).f444155h);
        md2.k4 k4Var = md2.k4.f304092a;
        th1Var.set(7, Integer.valueOf(k4Var.h0()));
        th1Var.set(0, k4Var.o0(nrVar.S0()));
        ku1VarA.set(8, th1Var);
        String strH = com.tencent.mm.ui.tools.q3.h(nrVar.f107632y.getText().toString(), 30);
        ub2.s sVar = ub2.s.f371850a;
        tb2.e eVarS0 = nrVar.S0();
        View viewG = g();
        kotlin.jvm.internal.o.f(viewG, "<get-danmakuSampleLayout>(...)");
        qb2.vc vcVar = new qb2.vc(ku1VarA);
        if (strH.length() == 0) {
            strH = g().getContext().getResources().getString(R.string.h99);
        }
        String str = strH;
        kotlin.jvm.internal.o.f(str, "ifEmpty(...)");
        sVar.a(eVarS0, viewG, vcVar, str, true);
        View viewFindViewById = g().findViewById(R.id.c7g);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPluginDanmaku", "changeSampleText", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPluginDanmaku", "changeSampleText", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById2 = g().findViewById(R.id.ev_);
        if (viewFindViewById2 != null) {
            oh5.g gVar = this.f107230s;
            viewFindViewById2.measure(View.MeasureSpec.makeMeasureSpec(((Number) ((oh5.n) gVar).getValue()).intValue(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(((Number) ((oh5.n) gVar).getValue()).intValue(), Integer.MIN_VALUE));
            if (viewFindViewById2.getMeasuredWidth() > ((Number) ((oh5.n) this.f107229r).getValue()).intValue()) {
                viewFindViewById2.getLayoutParams().width = viewFindViewById2.getMeasuredWidth();
                ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
                layoutParams = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
                if (layoutParams != null) {
                    layoutParams.gravity = 3;
                }
                viewFindViewById2.setTag(R.id.kat, Boolean.TRUE);
                m();
                return;
            }
            viewFindViewById2.setTag(R.id.kat, Boolean.FALSE);
            viewFindViewById2.animate().cancel();
            viewFindViewById2.getLayoutParams().width = -2;
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
            layoutParams = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams != null) {
                layoutParams.gravity = 1;
            }
            if (g().findViewById(R.id.lti) != null) {
                viewFindViewById2.setTranslationX((r1.getPaddingRight() - r1.getPaddingLeft()) / 2.0f);
            }
        }
    }

    public final void c() {
        d72.c0 c0Var;
        ViewGroup viewGroup;
        d72.c0 c0Var2;
        ViewGroup viewGroup2;
        nr nrVar = this.f107218d;
        boolean z16 = ((zd2.b2) nrVar.P0(zd2.b2.class)).f443599u;
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        RecyclerView recyclerView = nrVar.K;
        MMEditText mMEditText = nrVar.f107632y;
        if (!z16) {
            nrVar.f107621t = 120;
            nrVar.T1(120);
            a45.f fVarB = a45.f.b(mMEditText);
            fVarB.f1004f = 1;
            fVarB.f1003e = 120;
            fVarB.f1005g = o3Var;
            fVarB.f999a = true;
            fVarB.d(new tp(nrVar, 120));
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
            WxRecyclerView wxRecyclerViewJ = j();
            if (wxRecyclerViewJ != null) {
                wxRecyclerViewJ.setVisibility(8);
            }
            if (this.f107227p) {
                vf vfVarF = f();
                if (vfVarF != null) {
                    vfVarF.K0(0);
                }
                vf vfVarF2 = f();
                if (vfVarF2 != null && (viewGroup = vfVarF2.f3734d) != null) {
                    viewGroup.postDelayed(new sr(this), 200L);
                }
                this.f107227p = false;
            }
            y62.xd xdVar = (y62.xd) nrVar.T0(y62.xd.class);
            if (xdVar != null && (c0Var = xdVar.f432149p) != null) {
                c0Var.c(0);
            }
            l();
            return;
        }
        k(this.f107231t, true);
        nrVar.f107621t = 30;
        nrVar.T1(30);
        a45.f fVarB2 = a45.f.b(mMEditText);
        fVarB2.f1004f = 1;
        fVarB2.f1003e = 30;
        fVarB2.f1005g = o3Var;
        fVarB2.f999a = true;
        fVarB2.d(new tp(nrVar, 30));
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        if (j() != null) {
            j().setVisibility(0);
            if (j().getAdapter() == null) {
                WxRecyclerView wxRecyclerViewJ2 = j();
                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(j().getContext());
                linearLayoutManager.Q(0);
                wxRecyclerViewJ2.setLayoutManager(linearLayoutManager);
                WxRecyclerView wxRecyclerViewJ3 = j();
                WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.plugin.FinderLiveInputPluginDanmaku$showSelectDanmakuRv$2
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        int i16 = ub2.n.f371845a;
                        tb2.e buContext = this.this$0.f107218d.S0();
                        kotlin.jvm.internal.o.g(buContext, "buContext");
                        try {
                            return type == 7 ? new LiveFreeFloatMsgConvert(buContext) : new ub2.l(buContext);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("LiveFloatMsgTypeConvertDelegate", "getConvert fail " + e16, null);
                            return new ub2.l(buContext);
                        }
                    }
                }, this.f107228q, false);
                wxRecyclerAdapter.f20416o = new hs(this);
                wxRecyclerViewJ3.setAdapter(wxRecyclerAdapter);
            }
            e();
            j().getLayoutParams().width = (int) (((Number) ((oh5.n) this.f107229r).getValue()).intValue() / 0.7f);
            j().setPivotX(0.0f);
            j().setPivotY(is4.a.a(nrVar.f3734d.getContext(), 114.0f));
            j().setScaleX(0.7f);
            j().setScaleY(0.7f);
        }
        vf vfVarF3 = f();
        this.f107227p = (vfVarF3 == null || (viewGroup2 = vfVarF3.f3734d) == null || viewGroup2.getVisibility() != 0) ? false : true;
        ah0.v.T(0L, new rr(this));
        y62.xd xdVar2 = (y62.xd) nrVar.T0(y62.xd.class);
        if (xdVar2 == null || (c0Var2 = xdVar2.f432149p) == null) {
            return;
        }
        c0Var2.c(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.ks.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e() {
        if (g().getParent() == null) {
            this.f107218d.f3734d.addView(g(), 0, new ViewGroup.LayoutParams(-1, -1));
        }
        g().setPadding(0, this.f107232u, 0, 0);
        b();
        MMPAGView mMPAGView = (MMPAGView) g().findViewById(R.id.prg);
        if (mMPAGView != null && mMPAGView.getVisibility() == 0) {
            mMPAGView.d();
            mMPAGView.g();
        }
        MMPAGView mMPAGView2 = (MMPAGView) g().findViewById(R.id.f41290pu4);
        if (mMPAGView2 == null || mMPAGView2.getVisibility() != 0) {
            return;
        }
        mMPAGView2.d();
        mMPAGView2.g();
    }

    public final vf f() {
        return (vf) ((oh5.n) this.f107226o).getValue();
    }

    public final View g() {
        return (View) ((oh5.n) this.f107224m).getValue();
    }

    public final CheckBox h() {
        return (CheckBox) ((oh5.n) this.f107220f).getValue();
    }

    public final View i() {
        return (View) ((oh5.n) this.f107219e).getValue();
    }

    public final WxRecyclerView j() {
        return (WxRecyclerView) ((oh5.n) this.f107223i).getValue();
    }

    public final void k(int i16, boolean z16) {
        if (i16 != this.f107231t || z16) {
            this.f107231t = i16;
            View view = (View) ((oh5.n) this.f107221g).getValue();
            kotlin.jvm.internal.o.f(view, "<get-inputTextLayout>(...)");
            int i17 = ah0.v.s(view)[1];
            this.f107232u = (((i17 - ((Number) ((oh5.n) this.f107233v).getValue()).intValue()) + ((Number) ((oh5.n) this.f107222h).getValue()).intValue()) / 2) - (((Number) ((oh5.n) this.f107234w).getValue()).intValue() / 2);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveInputPluginDanmaku", "layoutView: forceLayout=" + z16 + ", keyboardHeight=" + i16 + ", currSamplePaddingHeight=" + this.f107232u + " inputLayoutPosY=" + i17, null);
            g().setPadding(0, this.f107232u, 0, 0);
        }
    }

    public final void l() {
        View viewFindViewById = g().findViewById(R.id.ev_);
        if (viewFindViewById != null) {
            viewFindViewById.setTag(R.id.kat, Boolean.FALSE);
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewFindViewById.animate();
            if (viewPropertyAnimatorAnimate != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
        }
        ViewParent parent = g().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(g());
        }
    }

    public final void m() {
        View viewFindViewById = g().findViewById(R.id.ev_);
        if (viewFindViewById == null || !kotlin.jvm.internal.o.b(viewFindViewById.getTag(R.id.kat), Boolean.TRUE) || g().getParent() == null) {
            return;
        }
        viewFindViewById.setTranslationX(viewFindViewById.getMeasuredWidth());
        viewFindViewById.animate().translationX(-viewFindViewById.getMeasuredWidth()).setListener(new is(this)).setDuration(6500L).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        y62.xd xdVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPluginDanmaku", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if ((view != null && view.getId() == R.id.cq7) != false) {
            CheckBox checkBoxH = h();
            if ((checkBoxH != null && checkBoxH.getVisibility() == 0) != false) {
                CheckBox checkBoxH2 = h();
                boolean z16 = !(checkBoxH2 != null ? checkBoxH2.isChecked() : false);
                CheckBox checkBoxH3 = h();
                if (checkBoxH3 != null) {
                    checkBoxH3.setChecked(z16);
                }
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jd(2, 3, ph5.b1.d(new oh5.l("status", String.valueOf(z16 ? 1 : 0))));
                nr nrVar = this.f107218d;
                zd2.b2 b2Var = (zd2.b2) nrVar.P0(zd2.b2.class);
                CheckBox checkBoxH4 = h();
                b2Var.f443599u = checkBoxH4 != null ? checkBoxH4.isChecked() : false;
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((yc2.p0) mVarC).Qb(23, null);
                c();
                if (nrVar.v0() && z16 && (xdVar = (y62.xd) nrVar.T0(y62.xd.class)) != null) {
                    xdVar.K3(new bs(xdVar));
                }
                View view2 = (View) ((oh5.n) this.f107225n).getValue();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPluginDanmaku", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPluginDanmaku", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_FREE_FLOAT_RED_POINT_TIP_BOOLEAN_SYNC, Boolean.TRUE);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPluginDanmaku", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
