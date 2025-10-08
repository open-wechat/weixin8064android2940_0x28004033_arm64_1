package com.tencent.mm.plugin.finder.profile.uic;

import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.iy0;

/* loaded from: classes2.dex */
public final class i0 extends a6 implements com.tencent.mm.modelbase.u0 {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final int D;
    public final boolean E;
    public float F;
    public final ArgbEvaluator G;
    public int H;
    public oh5.l I;

    /* renamed from: J, reason: collision with root package name */
    public final int f116883J;
    public int K;
    public final oh5.g L;
    public int M;
    public boolean N;
    public com.tencent.mm.ui.widget.dialog.r3 P;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f116884e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f116885f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f116886g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f116887h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f116888i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116889m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f116890n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f116891o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f116892p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f116893q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f116894r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f116895s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f116896t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f116897u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f116898v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f116899w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f116900x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f116901y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f116902z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatActivity activity) throws Resources.NotFoundException {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f116884e = oh5.h.a(new h(this));
        this.f116885f = oh5.h.a(new a0(this));
        this.f116886g = oh5.h.a(new k(this));
        this.f116887h = oh5.h.a(new q(this));
        this.f116888i = oh5.h.a(new f(this));
        this.f116889m = oh5.h.a(new e(this));
        this.f116890n = oh5.h.a(new j(this));
        this.f116891o = oh5.h.a(new l(this));
        this.f116892p = oh5.h.a(new m(this));
        this.f116893q = oh5.h.a(new u(this));
        this.f116894r = oh5.h.a(new s(this));
        this.f116895s = oh5.h.a(new d0(this));
        this.f116896t = oh5.h.a(new t(this));
        this.f116897u = oh5.h.a(new h0(this));
        this.f116898v = oh5.h.a(new b(this));
        this.f116899w = oh5.h.a(new g(this));
        this.f116900x = oh5.h.a(new i(this));
        this.f116901y = oh5.h.a(new d(this));
        oh5.h.a(new z(this));
        this.f116902z = oh5.h.a(new c(this));
        this.A = oh5.h.a(new f0(this));
        this.B = oh5.h.a(new e0(this));
        this.C = oh5.h.a(new g0(this));
        int color = getActivity().getResources().getColor(R.color.f35335f);
        this.D = color;
        this.E = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        this.G = new ArgbEvaluator();
        this.H = color;
        int color2 = getActivity().getResources().getColor(R.color.f35335f);
        this.f116883J = color2;
        this.K = color2;
        this.L = oh5.h.a(new r(this));
        this.M = is4.a.b(getContext(), 80);
    }

    public static final void B3(i0 i0Var, float f16, float f17) {
        Activity context = i0Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf()) {
            return;
        }
        double d16 = f16;
        oh5.g gVar = i0Var.L;
        oh5.g gVar2 = i0Var.f116887h;
        if (d16 >= 0.5d) {
            i0Var.N = false;
            FrameLayout frameLayoutM3 = i0Var.M3();
            kotlin.jvm.internal.o.f(frameLayoutM3, "<get-moreBtn>(...)");
            i0Var.Q3(frameLayoutM3, 8);
            View view = (View) ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(view, "<get-marginView>(...)");
            i0Var.Q3(view, 8);
            LinearLayout linearLayout = (LinearLayout) ((oh5.n) gVar2).getValue();
            kotlin.jvm.internal.o.f(linearLayout, "<get-followContainer>(...)");
            i0Var.Q3(linearLayout, 0);
            WeImageView weImageViewN3 = i0Var.N3();
            kotlin.jvm.internal.o.f(weImageViewN3, "<get-searchBtn>(...)");
            i0Var.Q3(weImageViewN3, 8);
            ((LinearLayout) ((oh5.n) gVar2).getValue()).setAlpha(f17);
            return;
        }
        i0Var.N = true;
        FrameLayout frameLayoutM32 = i0Var.M3();
        kotlin.jvm.internal.o.f(frameLayoutM32, "<get-moreBtn>(...)");
        i0Var.Q3(frameLayoutM32, 0);
        View view2 = (View) ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(view2, "<get-marginView>(...)");
        i0Var.Q3(view2, 0);
        LinearLayout linearLayout2 = (LinearLayout) ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(linearLayout2, "<get-followContainer>(...)");
        i0Var.Q3(linearLayout2, 8);
        if (i0Var.D3()) {
            WeImageView weImageViewN32 = i0Var.N3();
            kotlin.jvm.internal.o.f(weImageViewN32, "<get-searchBtn>(...)");
            i0Var.Q3(weImageViewN32, 0);
        }
        i0Var.M3().setAlpha(f17);
        i0Var.N3().setAlpha(f17);
    }

    public static final y32.y C3(i0 i0Var) {
        return (y32.y) i0Var.f116884e.getValue();
    }

    public final boolean D3() {
        rj.l lVar = n2.f117144s;
        j2 j2Var = (j2) n2.f117144s.get(getUsername());
        return (j2Var != null ? j2Var.E : null) != null || n2.f117145t;
    }

    public final void E3() {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.P;
        boolean z16 = false;
        if (r3Var != null && r3Var.isShowing()) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.P;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            this.P = null;
            rj.l lVar = n2.f117144s;
            j2 j2Var = (j2) n2.f117144s.get(getUsername());
            if ((j2Var != null ? j2Var.E : null) != null) {
                G3();
            }
        }
    }

    public final void F3() {
        iy0 iy0Var;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getActivity(), 1, true);
        rj.l lVar = n2.f117144s;
        j2 j2Var = (j2) n2.f117144s.get(getUsername());
        if (j2Var != null && (iy0Var = j2Var.B) != null) {
            long j16 = iy0Var.f401975g;
            if (j16 > 0) {
                i1Var.q(getResources().getString(R.string.f47816np4, qp4.m1.d(getContext().getString(R.string.ndx), j16)), 17, 0);
            }
        }
        i1Var.f198461i = new n(this);
        i1Var.f198469q = new o(this);
        i1Var.f198483x = new p(this);
        i1Var.u();
    }

    public final void G3() throws JSONException {
        String necessary_params;
        NativeInfo native_info;
        rj.l lVar = n2.f117144s;
        j2 j2Var = (j2) n2.f117144s.get(getUsername());
        FinderJumpInfo finderJumpInfo = j2Var != null ? j2Var.E : null;
        if (finderJumpInfo == null || (native_info = finderJumpInfo.getNative_info()) == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        try {
            JSONObject jSONObject = new JSONObject(necessary_params);
            try {
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e16);
            }
            String string = jSONObject.has("params") ? jSONObject.getString("params") : null;
            if (string != null) {
                String strI3 = I3();
                rj.l lVar2 = n2.f117144s;
                n2.f117146u = strI3;
                jSONObject.put("params", new JSONObject(string).put("profileKey", strI3).toString());
            }
            NativeInfo native_info2 = finderJumpInfo != null ? finderJumpInfo.getNative_info() : null;
            if (native_info2 != null) {
                native_info2.setNecessary_params(jSONObject.toString());
            }
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.JumperUtils", e17.getMessage(), null);
        }
        rj.l lVar3 = n2.f117144s;
        n2.f117147v = getUsername();
        if (finderJumpInfo != null) {
            y42.t2.g(y42.t2.f429717a, getContext(), new y42.l0(finderJumpInfo), 33562631, null, 8, null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.P;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.P = com.tencent.mm.ui.widget.dialog.r3.g(getContext(), getContext().getResources().getString(R.string.ggc), true, 0, null);
    }

    public final String I3() {
        List listR0 = ph5.n0.r0(ph5.n0.p0(new ji5.c('a', 'z'), new ji5.c('A', 'Z')), new ji5.c('0', '9'));
        ji5.k kVar = new ji5.k(1, 12);
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVar, 10));
        Iterator it = kVar.iterator();
        while (it.hasNext()) {
            ((ph5.x0) it).b();
            arrayList.add(Character.valueOf(((Character) ph5.n0.t0(listR0, hi5.e.f262034d)).charValue()));
        }
        return ph5.n0.e0(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public final FrameLayout J3() {
        return (FrameLayout) this.f116901y.getValue();
    }

    public final AppBarLayout K3() {
        return (AppBarLayout) this.f116890n.getValue();
    }

    public final FrameLayout L3() {
        return (FrameLayout) this.f116892p.getValue();
    }

    public final FrameLayout M3() {
        return (FrameLayout) this.f116894r.getValue();
    }

    public final WeImageView N3() {
        return (WeImageView) this.f116895s.getValue();
    }

    public final long O3() {
        return ((Number) this.A.getValue()).longValue();
    }

    public final void P3(boolean z16, int i16) {
        this.I = new oh5.l(Boolean.valueOf(z16), Integer.valueOf(i16));
        if (z16) {
            J3().setBackground(null);
        } else {
            J3().setBackgroundColor(this.D);
        }
    }

    public final void Q3(View view, int i16) {
        if (view.getVisibility() != i16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileActionBarUIC", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileActionBarUIC", "setVisibleStats", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final String getUsername() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        androidx.appcompat.app.b supportActionBar;
        com.tencent.mm.ui.y9 controller;
        rg0.j1.d().a(3736, this);
        if (!getFragmentMode()) {
            View decorView = getActivity().getWindow().getDecorView();
            kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
            decorView.setSystemUiVisibility(9472);
            androidx.appcompat.app.b supportActionBar2 = getActivity().getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.w(new ColorDrawable(0));
                supportActionBar2.o();
            }
        } else if (getFragment() == null && (supportActionBar = getActivity().getSupportActionBar()) != null) {
            supportActionBar.o();
        }
        if (!getFragmentMode()) {
            int iH = com.tencent.mm.ui.nk.h(getActivity());
            ViewGroup.LayoutParams layoutParams = J3().getLayoutParams();
            layoutParams.height += iH;
            J3().setLayoutParams(layoutParams);
            oh5.g gVar = this.f116893q;
            ViewGroup.LayoutParams layoutParams2 = ((LinearLayout) ((oh5.n) gVar).getValue()).getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams3.topMargin = iH;
            ((LinearLayout) ((oh5.n) gVar).getValue()).setLayoutParams(layoutParams3);
            ViewGroup.LayoutParams layoutParams4 = K3().getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) layoutParams4;
            ((ViewGroup.MarginLayoutParams) cVar).topMargin = iH;
            K3().setLayoutParams(cVar);
        }
        ((FrameLayout) ((oh5.n) this.f116897u).getValue()).setAlpha(0.0f);
        AppBarLayout appBarLayoutK3 = K3();
        a aVar = new a(this);
        AppBarLayout appBarLayoutK32 = K3();
        kotlin.jvm.internal.o.f(appBarLayoutK32, "<get-appBarLayout>(...)");
        aVar.a(appBarLayoutK32, 0);
        appBarLayoutK3.a(aVar);
        L3().setOnClickListener(new v(this));
        oh5.g gVar2 = this.f116886g;
        ((LinearLayout) ((oh5.n) gVar2).getValue()).setOnClickListener(new w(this));
        M3().setVisibility(8);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        lb lbVar = (lb) zVar.a((AppCompatActivity) context).e(lb.class);
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context2).a(n2.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        n2 n2Var = (n2) c1VarA;
        if (!(lbVar != null && lbVar.T3().f429071a.getVisibility() == 0)) {
            if (n2Var.isSelf() && n2Var.isSelfFlag()) {
                M3().setVisibility(0);
                this.N = true;
                if (lbVar != null) {
                    FrameLayout frameLayoutM3 = M3();
                    kotlin.jvm.internal.o.f(frameLayoutM3, "<get-moreBtn>(...)");
                    ImageView imageView = (ImageView) ((oh5.n) this.f116896t).getValue();
                    kotlin.jvm.internal.o.f(imageView, "<get-moreBtnRedDot>(...)");
                    ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.f99880r, lbVar.getActivity(), new l9(lbVar, imageView));
                    frameLayoutM3.setOnClickListener(new m9(lbVar));
                    lbVar.z4();
                }
            } else if (this.E) {
                LinearLayout linearLayout = (LinearLayout) ((oh5.n) this.f116887h).getValue();
                kotlin.jvm.internal.o.f(linearLayout, "<get-followContainer>(...)");
                Q3(linearLayout, 8);
                M3().setVisibility(0);
                this.N = true;
                M3().setOnClickListener(new x(this));
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else {
                M3().setVisibility(0);
                this.N = true;
                M3().setOnClickListener(new y(this));
            }
        }
        if (!getFragmentMode() && (getActivity() instanceof MMActivity)) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) activity).getController().W0(getActivity(), getResources().getColor(R.color.a9e));
            AppCompatActivity activity2 = getActivity();
            MMActivity mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
            if (mMActivity != null && (controller = mMActivity.getController()) != null) {
                controller.O0(com.tencent.mm.ui.oj.C());
            }
        }
        if (com.tencent.mm.ui.oj.C()) {
            L3().setBackgroundResource(R.drawable.f38608ad5);
        } else {
            L3().setBackgroundResource(R.drawable.ad6);
        }
        ((WeImageView) ((oh5.n) this.f116900x).getValue()).setVisibility(8);
        if (getFragmentMode()) {
            float dimension = getContext().getResources().getDimension(R.dimen.f36543dn);
            L3().setVisibility(0);
            ((LinearLayout) ((oh5.n) gVar2).getValue()).setVisibility(8);
            FrameLayout frameLayoutJ3 = J3();
            ViewGroup.LayoutParams layoutParams5 = J3().getLayoutParams();
            layoutParams5.height = (int) dimension;
            frameLayoutJ3.setLayoutParams(layoutParams5);
        } else {
            L3().setVisibility(8);
            ((LinearLayout) ((oh5.n) gVar2).getValue()).setVisibility(0);
        }
        if (getFragmentMode()) {
            J3().setVisibility(8);
        }
        N3().post(new c0(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.d().s(3736, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        if (i16 == 0 && i17 == 0 && (scene instanceof g32.r6)) {
            g32.r6 r6Var = (g32.r6) scene;
            if (kotlin.jvm.internal.o.b(r6Var.f235679g, getUsername())) {
                StringBuilder sb6 = new StringBuilder("username=");
                sb6.append(getUsername());
                sb6.append(", scene username=");
                FinderContact finderContactV = r6Var.V();
                sb6.append(finderContactV != null ? finderContactV.getUsername() : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.SelfProfileActionBarUIC", sb6.toString(), null);
                b32.s1 s1VarB = b32.h.f11556a.b(getUsername());
                if (s1VarB == null) {
                    return;
                }
                TextView textView = (TextView) ((oh5.n) this.f116899w).getValue();
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                AppCompatActivity activity = getActivity();
                String strJ0 = s1VarB.J0();
                ((w90.e) xVar).getClass();
                textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(activity, strJ0));
                oe2.p1 p1Var = oe2.p1.f319052a;
                fj0.d dVarA = p1Var.a();
                oe2.w wVar = new oe2.w(s1VarB.I0(), null, 2, null);
                ImageView imageView = (ImageView) ((oh5.n) this.f116898v).getValue();
                kotlin.jvm.internal.o.f(imageView, "<get-actionBarAvatarIv>(...)");
                dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(Fragment fragment) throws Resources.NotFoundException {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116884e = oh5.h.a(new h(this));
        this.f116885f = oh5.h.a(new a0(this));
        this.f116886g = oh5.h.a(new k(this));
        this.f116887h = oh5.h.a(new q(this));
        this.f116888i = oh5.h.a(new f(this));
        this.f116889m = oh5.h.a(new e(this));
        this.f116890n = oh5.h.a(new j(this));
        this.f116891o = oh5.h.a(new l(this));
        this.f116892p = oh5.h.a(new m(this));
        this.f116893q = oh5.h.a(new u(this));
        this.f116894r = oh5.h.a(new s(this));
        this.f116895s = oh5.h.a(new d0(this));
        this.f116896t = oh5.h.a(new t(this));
        this.f116897u = oh5.h.a(new h0(this));
        this.f116898v = oh5.h.a(new b(this));
        this.f116899w = oh5.h.a(new g(this));
        this.f116900x = oh5.h.a(new i(this));
        this.f116901y = oh5.h.a(new d(this));
        oh5.h.a(new z(this));
        this.f116902z = oh5.h.a(new c(this));
        this.A = oh5.h.a(new f0(this));
        this.B = oh5.h.a(new e0(this));
        this.C = oh5.h.a(new g0(this));
        int color = getActivity().getResources().getColor(R.color.f35335f);
        this.D = color;
        this.E = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        this.G = new ArgbEvaluator();
        this.H = color;
        int color2 = getActivity().getResources().getColor(R.color.f35335f);
        this.f116883J = color2;
        this.K = color2;
        this.L = oh5.h.a(new r(this));
        this.M = is4.a.b(getContext(), 80);
    }
}
