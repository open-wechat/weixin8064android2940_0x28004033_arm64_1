package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveAfterPluginRecommendLiveView;
import com.tencent.mm.plugin.finder.live.view.FinderLiveAfterRecommendPanelView;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.base.RequestDisallowScrollView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.al2;
import wq4.p22;

/* loaded from: classes3.dex */
public final class uc0 extends i implements el0 {
    public final TextView A;
    public final ImageView B;
    public final View C;
    public final ImageView D;
    public final FinderLiveAfterPluginRecommendLiveView E;
    public final View F;
    public final com.tencent.mm.plugin.finder.live.widget.f3 G;
    public final com.tencent.mm.plugin.finder.live.widget.pt H;
    public final com.tencent.mm.plugin.finder.live.widget.z2 I;

    /* renamed from: J, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.widget.o3 f108518J;
    public boolean K;
    public boolean L;
    public final ViewGroup M;
    public final ProgressBar N;
    public boolean P;

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108519p;

    /* renamed from: q, reason: collision with root package name */
    public final RequestDisallowScrollView f108520q;

    /* renamed from: r, reason: collision with root package name */
    public final TextView f108521r;

    /* renamed from: s, reason: collision with root package name */
    public final TextView f108522s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f108523t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f108524u;

    /* renamed from: v, reason: collision with root package name */
    public final View f108525v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f108526w;

    /* renamed from: x, reason: collision with root package name */
    public final RelativeLayout f108527x;

    /* renamed from: y, reason: collision with root package name */
    public final LinearLayout f108528y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f108529z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc0(ViewGroup root, aj0.c statueMonitor, al2 al2Var) {
        super(root, statueMonitor, al2Var);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statueMonitor, "statueMonitor");
        this.f108519p = statueMonitor;
        View viewFindViewById = root.findViewById(R.id.j8n);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f108520q = (RequestDisallowScrollView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.j8j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = root.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f108521r = textView;
        View viewFindViewById4 = root.findViewById(R.id.f40666cu2);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f108522s = (TextView) viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.f39724tm);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.f108523t = imageView;
        View viewFindViewById6 = root.findViewById(R.id.f39757ui);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById6;
        this.f108524u = textView2;
        View viewFindViewById7 = root.findViewById(R.id.p3r);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f108525v = viewFindViewById7;
        View viewFindViewById8 = root.findViewById(R.id.p3t);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById8;
        this.f108526w = textView3;
        View viewFindViewById9 = root.findViewById(R.id.i66);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById9;
        this.f108527x = relativeLayout;
        View viewFindViewById10 = root.findViewById(R.id.f39736ty);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f108528y = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.f39734tw);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f108529z = (TextView) viewFindViewById11;
        View viewFindViewById12 = root.findViewById(R.id.f39735tx);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.A = (TextView) viewFindViewById12;
        View viewFindViewById13 = root.findViewById(R.id.f39723tl);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.B = (ImageView) viewFindViewById13;
        View viewFindViewById14 = root.findViewById(R.id.aac);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        View viewFindViewById15 = root.findViewById(R.id.aaa);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.C = viewFindViewById15;
        View viewFindViewById16 = root.findViewById(R.id.fus);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        View viewFindViewById17 = root.findViewById(R.id.f41983i64);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.D = (ImageView) viewFindViewById17;
        View viewFindViewById18 = root.findViewById(R.id.mww);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.E = (FinderLiveAfterPluginRecommendLiveView) viewFindViewById18;
        View viewFindViewById19 = root.findViewById(R.id.lo5);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        View viewFindViewById20 = root.findViewById(R.id.loc);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        View viewFindViewById21 = root.findViewById(R.id.exw);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.F = viewFindViewById21;
        this.G = new com.tencent.mm.plugin.finder.live.widget.f3((ViewGroup) viewFindViewById19, this);
        this.H = new com.tencent.mm.plugin.finder.live.widget.pt((FinderLiveAfterRecommendPanelView) viewFindViewById20, this);
        this.I = new com.tencent.mm.plugin.finder.live.widget.z2((ViewGroup) viewFindViewById16, this);
        this.f108518J = new com.tencent.mm.plugin.finder.live.widget.o3(viewFindViewById21, this);
        this.K = true;
        View viewFindViewById22 = root.findViewById(R.id.auu);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.M = (ViewGroup) viewFindViewById22;
        View viewFindViewById23 = root.findViewById(R.id.ilt);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewFindViewById23;
        this.N = progressBar;
        textView3.setOnClickListener(new yb0(this));
        imageView.setOnClickListener(new zb0(this));
        imageView.setContentDescription(root.getContext().getString(R.string.ka9));
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        relativeLayout.setVisibility(8);
        progressBar.setVisibility(8);
        ((ImageView) viewFindViewById14).setImageDrawable(com.tencent.mm.ui.gk.e(root.getContext(), R.raw.icons_filled_back, -1));
        viewFindViewById15.setOnClickListener(new ac0(this));
        root.setTranslationX(com.tencent.mm.ui.nk.b(root.getContext()).x);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s1(com.tencent.mm.plugin.finder.live.plugin.uc0 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.uc0.s1(com.tencent.mm.plugin.finder.live.plugin.uc0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object t1(com.tencent.mm.plugin.finder.live.plugin.uc0 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.uc0.t1(com.tencent.mm.plugin.finder.live.plugin.uc0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // aj0.a
    public void I0() {
        y00.i0 i0Var = this.E.f109395t;
        if (i0Var != null) {
            com.tencent.mm.plugin.finder.live.view.t0 t0Var = com.tencent.mm.plugin.finder.live.view.t0.f110284d;
            fg2.i0 i0Var2 = (fg2.i0) i0Var;
            i0Var2.m();
            i0Var2.K(t0Var);
        }
        com.tencent.mm.plugin.finder.live.widget.z2 z2Var = this.I;
        y00.i0 i0Var3 = z2Var.f113755g;
        if (i0Var3 != null) {
            com.tencent.mm.plugin.finder.live.widget.l2 l2Var = new com.tencent.mm.plugin.finder.live.widget.l2(z2Var);
            fg2.i0 i0Var4 = (fg2.i0) i0Var3;
            i0Var4.m();
            i0Var4.K(l2Var);
        }
        this.f108518J.d();
        if (u0() == 0) {
            yc2.z0.a(yc2.z0.f434729a, String.valueOf(hashCode()), null, 2, null);
        }
    }

    @Override // aj0.a
    public void J0() throws JSONException {
        EasySimpleLivingCardView easySimpleLivingCardView;
        if (this.f3734d.getVisibility() == 0) {
            FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.E;
            finderLiveAfterPluginRecommendLiveView.getClass();
            finderLiveAfterPluginRecommendLiveView.post(new com.tencent.mm.plugin.finder.live.view.u0(finderLiveAfterPluginRecommendLiveView));
            com.tencent.mm.plugin.finder.live.widget.z2 z2Var = this.I;
            View view = z2Var.f113753e;
            if (view.isShown() && (easySimpleLivingCardView = (EasySimpleLivingCardView) view.findViewById(R.id.ryi)) != null) {
                easySimpleLivingCardView.post(new com.tencent.mm.plugin.finder.live.widget.o2(z2Var.f113756h, easySimpleLivingCardView, z2Var));
            }
            this.f108518J.g();
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).qc(String.valueOf(hashCode()), ((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        ViewGroup viewGroup = this.f3734d;
        View viewFindViewById = viewGroup.findViewById(R.id.mwd);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
            viewFindViewById.setClickable(false);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin", "hideSidebarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin", "hideSidebarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (viewGroup.getVisibility() == 0) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", "show after maskview", null);
                View viewFindViewById2 = viewGroup.findViewById(R.id.mwd);
                if (viewFindViewById2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin", "showSidebarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin", "showSidebarMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setOnClickListener(new kc0(this, viewFindViewById2));
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", "hide after maskview", null);
    }

    @Override // aj0.a
    public void N0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.E;
        y00.i0 i0Var = finderLiveAfterPluginRecommendLiveView.f109395t;
        if (i0Var != null) {
            ((fg2.i0) i0Var).o();
        }
        finderLiveAfterPluginRecommendLiveView.f109395t = null;
        com.tencent.mm.plugin.finder.live.widget.o3 o3Var = this.f108518J;
        o3Var.f();
        o3Var.f112674j = null;
        if (this.L) {
            yc2.z0.a(yc2.z0.f434729a, String.valueOf(hashCode()), null, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.el0
    public sf2.s2 X() {
        sf2.s2 s2Var = new sf2.s2();
        s2Var.a(S0(), null, null, null);
        return s2Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.el0
    public kotlinx.coroutines.e1 o0(th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return ld2.u.g(this, context, start, block);
    }

    public final void u1(String str, int i16, FinderAuthInfo finderAuthInfo) throws Resources.NotFoundException {
        boolean z16 = X().f355584i;
        TextView textView = this.f108526w;
        ViewGroup viewGroup = this.f3734d;
        if (z16) {
            textView.setText(viewGroup.getContext().getString(R.string.e2a, X().f355586k));
        } else {
            textView.setText(viewGroup.getContext().getString(R.string.ehi));
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        LinearLayout linearLayout = this.f108528y;
        if ((!zK0 || i16 > 0) && !X().f355584i) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorAfterPlugin", "authProfession:" + str + ", friendFollowCount:" + i16, null);
            linearLayout.setVisibility(0);
            boolean zK02 = com.tencent.mm.sdk.platformtools.x8.K0(str);
            TextView textView2 = this.f108529z;
            if (zK02) {
                textView2.setVisibility(8);
            } else {
                String string = viewGroup.getContext().getResources().getString(R.string.cq9, str);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                textView2.setText(string);
                textView2.setVisibility(0);
            }
            TextView textView3 = this.A;
            if (i16 > 0) {
                String string2 = viewGroup.getContext().getResources().getString(R.string.f47310cy4, com.tencent.mm.plugin.finder.assist.w2.o(i16, false));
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
            b32.g1.f11555a.b(this.B, finderAuthInfo, 0);
        }
    }

    public final void v1(p22 p22Var, float f16) {
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.E;
        if (finderLiveAfterPluginRecommendLiveView.getVisibility() == 0) {
            return;
        }
        finderLiveAfterPluginRecommendLiveView.setReportObj(this.f106921h);
        if (p22Var == null) {
            finderLiveAfterPluginRecommendLiveView.setVisibility(8);
        } else {
            finderLiveAfterPluginRecommendLiveView.setVisibility(0);
            finderLiveAfterPluginRecommendLiveView.b(p22Var, X(), f16);
        }
    }

    public final Object w1(String str, String str2, Continuation continuation) {
        FinderContact contact;
        FinderContact contact2;
        String username;
        String nickname = null;
        ld2.f.f297606a.b(str2, X().f355580e, this.D, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.a().c(new oe2.w(str, null, 2, null), this.f108523t, p1Var.h(oe2.o1.f319029h));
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
        ViewGroup viewGroup = this.f3734d;
        Context context = viewGroup.getContext();
        ((w90.e) xVar).getClass();
        this.f108524u.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strP));
        this.f108527x.setVisibility(0);
        this.N.setVisibility(8);
        String string = X().f355582g;
        if (string == null) {
            string = viewGroup.getContext().getString(R.string.gbo);
        }
        this.f108521r.setText(string);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(X().f355583h);
        TextView textView = this.f108522s;
        if (zK0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(X().f355583h);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(X().f355582g) || !com.tencent.mm.sdk.platformtools.x8.K0(X().f355583h)) {
            this.P = true;
        }
        return oh5.f0.f319900a;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.el0
    public kotlinx.coroutines.q2 x(th5.l context, kotlinx.coroutines.z0 start, di5.p block) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(start, "start");
        kotlin.jvm.internal.o.g(block, "block");
        return ld2.u.k(this, context, start, block);
    }

    public final void x1() {
        String str;
        boolean z16 = X().f355584i;
        ViewGroup viewGroup = this.f3734d;
        if (z16) {
            str = X().f355585j;
            md2.j4 j4Var = md2.j4.f304079a;
            String str2 = X().f355576a;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            j4Var.G(str, str2, context, X().f355587l, String.valueOf(X().f355588m.getLong(0)), 3);
        } else {
            str = X().f355576a;
            Intent intent = new Intent();
            intent.putExtra("finder_username", str);
            intent.putExtra("key_enter_profile_type", 11);
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a((AppCompatActivity) context2).c(pp2.s8.class))).E3(intent);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            Context context3 = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            a1Var.t(context3, intent);
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).ke(str);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        this.E.a();
        this.f108520q.setOnScrollChangeListener(new ec0(this));
    }
}
