package wd2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.dl0;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveAfterPluginRecommendLiveView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveAfterRecommendPanelView;
import com.tencent.mm.plugin.finder.live.viewmodel.q9;
import com.tencent.mm.plugin.finder.live.widget.pt;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.RequestDisallowScrollView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import pp2.ia;
import pp2.s8;
import wq4.p22;

/* loaded from: classes3.dex */
public final class t5 extends dl0 implements el0 {
    public final com.tencent.mm.plugin.finder.live.widget.z2 A;
    public final com.tencent.mm.plugin.finder.live.widget.o3 B;
    public final ViewGroup C;
    public final ProgressBar D;
    public boolean E;

    /* renamed from: e */
    public final LifecycleScope f391094e;

    /* renamed from: f */
    public final RequestDisallowScrollView f391095f;

    /* renamed from: g */
    public final TextView f391096g;

    /* renamed from: h */
    public final TextView f391097h;

    /* renamed from: i */
    public final ImageView f391098i;

    /* renamed from: m */
    public final TextView f391099m;

    /* renamed from: n */
    public final View f391100n;

    /* renamed from: o */
    public final TextView f391101o;

    /* renamed from: p */
    public final RelativeLayout f391102p;

    /* renamed from: q */
    public final LinearLayout f391103q;

    /* renamed from: r */
    public final TextView f391104r;

    /* renamed from: s */
    public final TextView f391105s;

    /* renamed from: t */
    public final ImageView f391106t;

    /* renamed from: u */
    public final View f391107u;

    /* renamed from: v */
    public final ImageView f391108v;

    /* renamed from: w */
    public final FinderLiveAfterPluginRecommendLiveView f391109w;

    /* renamed from: x */
    public final View f391110x;

    /* renamed from: y */
    public final com.tencent.mm.plugin.finder.live.widget.f3 f391111y;

    /* renamed from: z */
    public final pt f391112z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(AppCompatActivity activity, View root) {
        super(root);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(root, "root");
        this.f391094e = new LifecycleScope("FinderLiveVisitorAfterPagePlugin", activity, 0, 4, null);
        View viewFindViewById = root.findViewById(R.id.j8n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391095f = (RequestDisallowScrollView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.j8j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = root.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f391096g = textView;
        View viewFindViewById4 = root.findViewById(R.id.cu2);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f391097h = (TextView) viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.tm);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.f391098i = imageView;
        View viewFindViewById6 = root.findViewById(R.id.ui);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById6;
        this.f391099m = textView2;
        View viewFindViewById7 = root.findViewById(R.id.p3r);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f391100n = viewFindViewById7;
        View viewFindViewById8 = root.findViewById(R.id.p3t);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById8;
        this.f391101o = textView3;
        View viewFindViewById9 = root.findViewById(R.id.i66);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById9;
        this.f391102p = relativeLayout;
        View viewFindViewById10 = root.findViewById(R.id.ty);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f391103q = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.tw);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f391104r = (TextView) viewFindViewById11;
        View viewFindViewById12 = root.findViewById(R.id.tx);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f391105s = (TextView) viewFindViewById12;
        View viewFindViewById13 = root.findViewById(R.id.tl);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f391106t = (ImageView) viewFindViewById13;
        View viewFindViewById14 = root.findViewById(R.id.aac);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        View viewFindViewById15 = root.findViewById(R.id.aaa);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f391107u = viewFindViewById15;
        View viewFindViewById16 = root.findViewById(R.id.fus);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        View viewFindViewById17 = root.findViewById(R.id.i64);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.f391108v = (ImageView) viewFindViewById17;
        View viewFindViewById18 = root.findViewById(R.id.mww);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.f391109w = (FinderLiveAfterPluginRecommendLiveView) viewFindViewById18;
        View viewFindViewById19 = root.findViewById(R.id.lo5);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        View viewFindViewById20 = root.findViewById(R.id.loc);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        View viewFindViewById21 = root.findViewById(R.id.exw);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.f391110x = viewFindViewById21;
        this.f391111y = new com.tencent.mm.plugin.finder.live.widget.f3((ViewGroup) viewFindViewById19, this);
        this.f391112z = new pt((FinderLiveAfterRecommendPanelView) viewFindViewById20, this);
        this.A = new com.tencent.mm.plugin.finder.live.widget.z2((ViewGroup) viewFindViewById16, this);
        this.B = new com.tencent.mm.plugin.finder.live.widget.o3(viewFindViewById21, this);
        View viewFindViewById22 = root.findViewById(R.id.auu);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.C = (ViewGroup) viewFindViewById22;
        View viewFindViewById23 = root.findViewById(R.id.ilt);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewFindViewById23;
        this.D = progressBar;
        textView3.setOnClickListener(new x4(this));
        imageView.setOnClickListener(new y4(this));
        imageView.setContentDescription(root.getContext().getString(R.string.ka9));
        oj.o0(textView.getPaint(), 0.8f);
        oj.o0(textView2.getPaint(), 0.8f);
        relativeLayout.setVisibility(8);
        progressBar.setVisibility(8);
        ((ImageView) viewFindViewById14).setImageDrawable(gk.e(root.getContext(), R.raw.icons_filled_back, -1));
        viewFindViewById15.setOnClickListener(new z4(root));
        root.setTranslationX(nk.b(root.getContext()).x);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object f(wd2.t5 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.t5.f(wd2.t5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object g(wd2.t5 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.t5.g(wd2.t5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.el0
    public sf2.s2 X() {
        Context context = this.f106398d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((u5) zVar.a((AppCompatActivity) context).a(u5.class)).f391123e;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.dl0
    public void a() {
        View decorView;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        el0.D(this, kotlinx.coroutines.internal.b0.f293133a, null, new d5(this, null), 2, null);
        boolean zIsTeenMode = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        j(0);
        View view = this.f106398d;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((z5) zVar.a((AppCompatActivity) context).a(z5.class)).f391217o) {
            view.animate().translationX(0.0f).setDuration(200L).withStartAction(new j5(this));
        } else {
            view.setTranslationX(0.0f);
            j(0);
        }
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
        Window window = ((Activity) context2).getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setBackgroundColor(-16777216);
        }
        System.currentTimeMillis();
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).le(X().f355584i ? X().f355585j : X().f355576a);
        if (zIsTeenMode) {
            this.C.setVisibility(8);
            View view2 = this.f391100n;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveVisitorAfterPagePlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveVisitorAfterPagePlugin", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f391109w.a();
        this.f391095f.setOnScrollChangeListener(new e5(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.dl0
    public void c() {
        y00.i0 i0Var = this.f391109w.f109395t;
        if (i0Var != null) {
            com.tencent.mm.plugin.finder.live.view.t0 t0Var = com.tencent.mm.plugin.finder.live.view.t0.f110284d;
            fg2.i0 i0Var2 = (fg2.i0) i0Var;
            i0Var2.m();
            i0Var2.K(t0Var);
        }
        com.tencent.mm.plugin.finder.live.widget.z2 z2Var = this.A;
        y00.i0 i0Var3 = z2Var.f113755g;
        if (i0Var3 != null) {
            com.tencent.mm.plugin.finder.live.widget.l2 l2Var = new com.tencent.mm.plugin.finder.live.widget.l2(z2Var);
            fg2.i0 i0Var4 = (fg2.i0) i0Var3;
            i0Var4.m();
            i0Var4.K(l2Var);
        }
        this.B.d();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.dl0
    public void d() {
        EasySimpleLivingCardView easySimpleLivingCardView;
        if (this.f106398d.getVisibility() == 0) {
            FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f391109w;
            finderLiveAfterPluginRecommendLiveView.getClass();
            finderLiveAfterPluginRecommendLiveView.post(new com.tencent.mm.plugin.finder.live.view.u0(finderLiveAfterPluginRecommendLiveView));
            com.tencent.mm.plugin.finder.live.widget.z2 z2Var = this.A;
            View view = z2Var.f113753e;
            if (view.isShown() && (easySimpleLivingCardView = (EasySimpleLivingCardView) view.findViewById(R.id.ryi)) != null) {
                easySimpleLivingCardView.post(new com.tencent.mm.plugin.finder.live.widget.o2(z2Var.f113756h, easySimpleLivingCardView, z2Var));
            }
            this.B.g();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.dl0
    public void e() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPagePlugin", "unmount", null);
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f391109w;
        y00.i0 i0Var = finderLiveAfterPluginRecommendLiveView.f109395t;
        if (i0Var != null) {
            ((fg2.i0) i0Var).o();
        }
        finderLiveAfterPluginRecommendLiveView.f109395t = null;
        com.tencent.mm.plugin.finder.live.widget.o3 o3Var = this.B;
        o3Var.f();
        o3Var.f112674j = null;
    }

    public final void h(String str, int i16, FinderAuthInfo finderAuthInfo) throws Resources.NotFoundException {
        boolean z16 = X().f355584i;
        TextView textView = this.f391101o;
        View view = this.f106398d;
        if (z16) {
            textView.setText(view.getContext().getString(R.string.e2a, X().f355586k));
        } else {
            textView.setText(view.getContext().getString(R.string.ehi));
        }
        boolean zK0 = x8.K0(str);
        LinearLayout linearLayout = this.f391103q;
        if ((!zK0 || i16 > 0) && !X().f355584i) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPagePlugin", "authProfession:" + str + ", friendFollowCount:" + i16, null);
            linearLayout.setVisibility(0);
            boolean zK02 = x8.K0(str);
            TextView textView2 = this.f391104r;
            if (zK02) {
                textView2.setVisibility(8);
            } else {
                String string = view.getContext().getResources().getString(R.string.cq9, str);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                textView2.setText(string);
                textView2.setVisibility(0);
            }
            TextView textView3 = this.f391105s;
            if (i16 > 0) {
                String string2 = view.getContext().getResources().getString(R.string.cy4, com.tencent.mm.plugin.finder.assist.w2.o(i16, false));
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                textView3.setText(string2);
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
        } else {
            linearLayout.setVisibility(8);
        }
        if (finderAuthInfo != null) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.g1.f11555a.b(this.f391106t, finderAuthInfo, 0);
        }
    }

    public final void i(p22 p22Var, float f16) {
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f391109w;
        if (finderLiveAfterPluginRecommendLiveView.getVisibility() == 0) {
            return;
        }
        finderLiveAfterPluginRecommendLiveView.setReportObj(X().f355593r);
        if (p22Var == null) {
            finderLiveAfterPluginRecommendLiveView.setVisibility(8);
        } else {
            finderLiveAfterPluginRecommendLiveView.setVisibility(0);
            finderLiveAfterPluginRecommendLiveView.b(p22Var, X(), f16);
        }
    }

    public final void j(int i16) {
        View view = this.f106398d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveVisitorAfterPagePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveVisitorAfterPagePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final Object k(String str, String str2, Continuation continuation) {
        FinderContact contact;
        FinderContact contact2;
        String username;
        String nickname = null;
        ld2.f.f297606a.b(str2, X().f355580e, this.f391108v, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.a().c(new oe2.w(str, null, 2, null), this.f391098i, p1Var.h(oe2.o1.f319029h));
        md2.j4 j4Var = md2.j4.f304079a;
        FinderObject finderObject = X().f355581f;
        if (finderObject != null && (contact2 = finderObject.getContact()) != null && (username = contact2.getUsername()) != null) {
            str2 = username;
        }
        FinderObject finderObject2 = X().f355581f;
        if (finderObject2 != null && (contact = finderObject2.getContact()) != null) {
            nickname = contact.getNickname();
        }
        String strP = j4Var.p(str2, nickname, false);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        View view = this.f106398d;
        Context context = view.getContext();
        ((w90.e) xVar).getClass();
        this.f391099m.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strP));
        this.f391102p.setVisibility(0);
        this.D.setVisibility(8);
        String string = X().f355582g;
        if (string == null) {
            string = view.getContext().getString(R.string.gbo);
        }
        this.f391096g.setText(string);
        boolean zK0 = x8.K0(X().f355583h);
        TextView textView = this.f391097h;
        if (zK0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(X().f355583h);
        }
        if (!x8.K0(X().f355582g) || !x8.K0(X().f355583h)) {
            this.E = true;
        }
        return oh5.f0.f319900a;
    }

    public final void l() {
        String str;
        boolean z16 = X().f355584i;
        View view = this.f106398d;
        if (z16) {
            str = X().f355585j;
            md2.j4 j4Var = md2.j4.f304079a;
            String str2 = X().f355576a;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j4Var.G(str, str2, context, X().f355587l, String.valueOf(X().f355588m.getLong(0)), 3);
        } else {
            str = X().f355576a;
            Intent intent = new Intent();
            intent.putExtra("finder_username", str);
            intent.putExtra("key_enter_profile_type", 11);
            Context context2 = view.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((q9) ((s8) zVar.a((AppCompatActivity) context2).c(s8.class))).E3(intent);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            Context context3 = view.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            a1Var.t(context3, intent);
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).ke(str);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.el0
    public kotlinx.coroutines.e1 o0(th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return kotlinx.coroutines.l.a(this.f391094e, context, start, block);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.el0
    public kotlinx.coroutines.q2 x(th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return this.f391094e.a(start, block);
    }
}
