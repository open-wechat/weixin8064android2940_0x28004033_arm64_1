package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.NoMeasuredTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class e1 implements s44.i0, View.OnClickListener, com.tencent.mm.modelbase.u0 {
    public final View A;
    public final ViewGroup B;
    public final View C;
    public final TextView D;
    public final View E;
    public boolean F;
    public final View G;
    public final TextView H;
    public final ViewGroup I;

    /* renamed from: J */
    public final View f163889J;
    public final TextView K;
    public final View L;
    public final WeImageView M;
    public final ImageView N;
    public final LinearLayout P;
    public final View Q;
    public final TextView R;
    public final LinearLayout S;
    public final r54.g1 T;
    public String U;
    public boolean V;
    public boolean W;
    public s0 X;
    public String Y;
    public String Z;

    /* renamed from: d */
    public final RelativeLayout f163890d;

    /* renamed from: e */
    public final LinearLayout f163891e;

    /* renamed from: f */
    public final String f163892f;

    /* renamed from: g */
    public final View f163893g;

    /* renamed from: h */
    public final TextView f163894h;

    /* renamed from: i */
    public final Context f163895i;

    /* renamed from: l1 */
    public String f163896l1;

    /* renamed from: m */
    public String f163897m;

    /* renamed from: n */
    public final TextView f163898n;

    /* renamed from: o */
    public final ImageView f163899o;

    /* renamed from: p */
    public final RelativeLayout f163900p;

    /* renamed from: p0 */
    public String f163901p0;

    /* renamed from: p1 */
    public long f163902p1;

    /* renamed from: q */
    public final View f163903q;

    /* renamed from: q1 */
    public final s44.m0 f163904q1;

    /* renamed from: r */
    public final View f163905r;

    /* renamed from: r1 */
    public s44.q1 f163906r1;

    /* renamed from: s */
    public final TextView f163907s;

    /* renamed from: s1 */
    public final Rect f163908s1;

    /* renamed from: t */
    public View f163909t;

    /* renamed from: t1 */
    public long f163910t1;

    /* renamed from: u */
    public TextView f163911u;

    /* renamed from: u1 */
    public long f163912u1;

    /* renamed from: v */
    public final View f163913v;

    /* renamed from: w */
    public final WeImageView f163914w;

    /* renamed from: x */
    public final ImageView f163915x;

    /* renamed from: x0 */
    public String f163916x0;

    /* renamed from: y */
    public final ViewGroup f163917y;

    /* renamed from: y0 */
    public String f163918y0;

    /* renamed from: z */
    public b64.f f163919z;

    public e1(Context context, RelativeLayout relativeLayout, LinearLayout linearLayout, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f163890d = relativeLayout;
        this.f163891e = linearLayout;
        StringBuilder sb6 = new StringBuilder("MicroMsg.TextStatus.MoreTabCardView@");
        sb6.append(relativeLayout != null ? relativeLayout.hashCode() : 0);
        this.f163892f = sb6.toString();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.czt, (ViewGroup) null, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f163893g = viewInflate;
        this.f163895i = context;
        new HashMap();
        s44.f1 f1Var = new s44.f1();
        f1Var.i(true);
        f1Var.r(true);
        f1Var.f351827h = false;
        f1Var.f351828i = true;
        f1Var.j(true);
        f1Var.f351826g = 5;
        r54.a0 a0Var = new r54.a0(f1Var);
        this.T = a0Var;
        a0Var.n(viewInflate);
        a0Var.f342502r1 = new n0(this);
        this.f163894h = (TextView) viewInflate.findViewById(R.id.oq8);
        this.f163898n = (TextView) viewInflate.findViewById(R.id.opk);
        View viewFindViewById = viewInflate.findViewById(R.id.b0s);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f163903q = viewInflate.findViewById(R.id.hx6);
        this.f163905r = viewInflate.findViewById(R.id.hw3);
        this.f163907s = (TextView) viewInflate.findViewById(R.id.opx);
        View viewFindViewById2 = viewInflate.findViewById(R.id.h5z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.om8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = viewInflate.findViewById(R.id.hxj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = viewInflate.findViewById(R.id.h60);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.om9);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        ((TextView) viewFindViewById6).setTextSize(0, is4.a.f(context, R.dimen.b3));
        View viewFindViewById7 = viewInflate.findViewById(R.id.hxm);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.A = viewInflate.findViewById(R.id.hxn);
        this.G = viewInflate.findViewById(R.id.hxo);
        this.B = (ViewGroup) viewInflate.findViewById(R.id.hxp);
        this.C = viewInflate.findViewById(R.id.owb);
        this.D = (TextView) viewInflate.findViewById(R.id.ooj);
        this.E = viewInflate.findViewById(R.id.owa);
        this.I = (ViewGroup) viewInflate.findViewById(R.id.hyp);
        this.H = (TextView) viewInflate.findViewById(R.id.ooi);
        View viewFindViewById8 = viewInflate.findViewById(R.id.onw);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        View viewFindViewById9 = viewInflate.findViewById(R.id.ooc);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.K = (TextView) viewFindViewById9;
        this.f163889J = viewInflate.findViewById(R.id.ow_);
        this.f163899o = (ImageView) viewInflate.findViewById(R.id.ovl);
        this.f163900p = (RelativeLayout) viewInflate.findViewById(R.id.hvz);
        View viewFindViewById10 = viewInflate.findViewById(R.id.hxi);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f163909t = viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R.id.oku);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f163911u = (TextView) viewFindViewById11;
        n().setTextSize(0, is4.a.f(context, R.dimen.b3));
        View viewFindViewById12 = viewInflate.findViewById(R.id.hvg);
        this.f163913v = viewFindViewById12;
        this.f163914w = (WeImageView) viewInflate.findViewById(R.id.hls);
        this.f163915x = (ImageView) viewInflate.findViewById(R.id.ho2);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.b0y);
        this.f163917y = viewGroup;
        View viewFindViewById13 = viewGroup != null ? viewGroup.findViewById(R.id.re_) : null;
        u44.c cVar = u44.c.f369894a;
        androidx.lifecycle.j0 j0Var = u44.c.f369895b;
        if (kotlin.jvm.internal.o.b(j0Var.getValue(), Boolean.TRUE)) {
            j0Var.observeForever(new o0(viewFindViewById13));
            Boolean bool = (Boolean) j0Var.getValue();
            if (bool != null) {
                bool.booleanValue();
                j0Var.postValue(bool);
            }
        }
        if (viewGroup != null) {
            p64.f1.b(viewGroup, 0L, null, new p0(this, context), 3, null);
        }
        if (vs4.c.a() && viewGroup != null) {
            viewGroup.setOnLongClickListener(new q0(context));
        }
        u();
        this.M = (WeImageView) viewInflate.findViewById(R.id.ho_);
        this.N = (ImageView) viewInflate.findViewById(R.id.hoa);
        this.P = (LinearLayout) viewInflate.findViewById(R.id.hy5);
        this.Q = viewInflate.findViewById(R.id.owc);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.hyo);
        this.S = linearLayout2;
        TextView textView = (TextView) viewInflate.findViewById(R.id.oqo);
        this.R = textView;
        if (textView != null) {
            textView.setTextSize(0, is4.a.f(context, R.dimen.b3));
        }
        View viewFindViewById14 = viewInflate.findViewById(R.id.hwc);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.L = viewFindViewById14;
        imageView.setOutlineProvider(new p64.z1(true, true, is4.a.a(context, 10.0f)));
        imageView.setClipToOutline(true);
        imageView2.setOutlineProvider(new p64.z1(true, true, is4.a.a(context, 10.0f)));
        imageView2.setClipToOutline(true);
        viewInflate.setOnClickListener(this);
        t0 t0Var = new t0(this);
        if (viewFindViewById12 != null) {
            p64.f1.b(viewFindViewById12, 0L, t0Var, null, 5, null);
        }
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new r0(this, context));
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        j64.e eVar = (j64.e) zVar.a((AppCompatActivity) context).e(j64.e.class);
        if (eVar != null) {
            eVar.f277660e = new WeakReference(this);
        }
        this.X = s0.f164305d;
        this.Y = "";
        this.Z = "";
        this.f163901p0 = "";
        this.f163916x0 = "";
        this.f163918y0 = "";
        this.f163896l1 = "";
        this.f163902p1 = 12L;
        this.f163904q1 = new a1(this);
        this.f163906r1 = new s44.q1();
        this.f163908s1 = new Rect();
    }

    @Override // s44.i0
    public void C(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f163892f, "forceHideCardView: " + z16, null);
        this.W = z16;
        if (z16) {
            View view = this.f163893g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f163893g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "forceHideCardView", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // s44.n0
    public void X2(boolean z16) {
    }

    @Override // s44.n0
    public void Z1(boolean z16) {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void a(int i16) {
        this.T.getClass();
    }

    @Override // s44.q0
    public void b() {
        o2(this.f163897m);
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void c() {
        this.T.getClass();
    }

    @Override // s44.q0
    public void d() {
        s();
        RelativeLayout relativeLayout = this.f163890d;
        if (relativeLayout != null) {
            relativeLayout.removeView(this.f163893g);
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        LinearLayout linearLayout = this.f163891e;
        if (linearLayout != null) {
            linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), is4.a.b(this.f163895i, 40));
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void e(int i16) {
        this.T.getClass();
    }

    @Override // s44.q0
    public void f() {
    }

    @Override // s44.s0
    public void f3(String str) {
        View view = this.f163893g;
        boolean z16 = true;
        Boolean boolValueOf = Boolean.valueOf(view.getWidth() > 0 ? view.getGlobalVisibleRect(this.f163908s1) : true);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(this.f163892f, "[updateByStatusId] statusId:%s %s %s", str, boolValueOf, new com.tencent.mm.sdk.platformtools.c4());
        if (str != null && !wk5.n0.K(str)) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        b64.f fVarR = r44.f0.f341985a.H().r(str);
        if (fVarR != null) {
            this.f163897m = fVarR.field_UserName;
        }
        p(fVarR);
        t();
        u();
        ((r54.e1) this.T).f342504s1 = this.f163904q1;
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void g() {
        this.T.getClass();
    }

    @Override // s44.n0
    public View getView() {
        return this.f163893g;
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void h(int i16) {
        this.T.getClass();
    }

    @Override // s44.b1
    public void i(float f16, float f17, float f18) {
        View view;
        ((r54.a0) this.T).i(f16, f17, f18);
        Float fValueOf = Float.valueOf(0.0f);
        View view2 = this.f163903q;
        if (view2 != null) {
            if (0.25f <= f16 && f16 <= 1.0f) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf((f16 - 0.25f) / (1 - 0.25f)));
                Collections.reverse(arrayList);
                view = view2;
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else {
                view = view2;
                if (f16 < 0.25f) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(fValueOf);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            }
            l(view);
        }
        View view3 = this.f163905r;
        if (view3 != null) {
            if (0.25f <= f16 && f16 <= 1.0f) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(Float.valueOf((f16 - 0.25f) / (1 - 0.25f)));
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else if (f16 < 0.25f) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(fValueOf);
                Collections.reverse(arrayList4);
                ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList4.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "onPullDownProgress", "(FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            l(view3);
        }
        ViewGroup viewGroup = this.f163917y;
        if (viewGroup != null) {
            viewGroup.setAlpha(f16 < 0.25f ? 1 - (f16 / 0.25f) : 0.0f);
            l(viewGroup);
        }
    }

    @Override // s44.n0
    public void j3(long j16) throws JSONException {
        long jC = nt0.kc.c();
        long j17 = this.f163910t1;
        long j18 = jC - j17;
        f64.o.g(f64.o.f226133a, this.f163895i, 2L, null, null, j16, (j18 < 0 || j17 == 0) ? 0L : j18, 0L, 0L, null, null, 0L, 1996, null);
    }

    public final void k() throws JSONException {
        s0 s0Var;
        if (!TextUtils.equals(this.f163897m, tf1.a.a()) || (s0Var = this.X) == s0.f164305d || (s0Var == s0.f164306e && this.V)) {
            Objects.toString(this.X);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f163912u1) < 1000) {
            return;
        }
        this.f163912u1 = jCurrentTimeMillis;
        Object obj = this.T;
        if (obj != null) {
            ((r54.e1) obj).T(this.f163895i, this.f163919z);
        }
        f64.o.g(f64.o.f226133a, this.f163895i, 31L, null, this.f163919z, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
    }

    public final void l(View view) {
        int i16 = view.getAlpha() <= 0.0f ? 4 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "changeVisibilityByAlpha", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "changeVisibilityByAlpha", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final String m() {
        return f64.b.f226103a.a(((r54.e1) this.T).u(6), s44.r1.d().f351854a, this.F);
    }

    public final TextView n() {
        TextView textView = this.f163911u;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.o.o("tvAddStatus");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:598:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0691 A[EDGE_INSN: B:649:0x0691->B:586:0x0691 BREAK  A[LOOP:0: B:438:0x02c0->B:653:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:653:? A[LOOP:0: B:438:0x02c0->B:653:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:659:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o() {
        /*
            Method dump skipped, instructions count: 1867
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.e1.o():void");
    }

    @Override // s44.s0
    public void o2(String str) {
        View view = this.f163893g;
        boolean z16 = true;
        Boolean boolValueOf = Boolean.valueOf(view.getWidth() > 0 ? view.getGlobalVisibleRect(this.f163908s1) : true);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j(this.f163892f, "[update] username:%s %s %s", str, boolValueOf, new com.tencent.mm.sdk.platformtools.c4());
        if (str != null && !wk5.n0.K(str)) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        this.f163897m = str;
        p(r44.f0.f341985a.M(str));
        t();
        u();
        ((r54.e1) this.T).f342504s1 = this.f163904q1;
    }

    @Override // s44.n0
    public void onBackPressed() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Objects.toString(view);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.o4w) {
            k();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostClose() throws JSONException {
        ((r54.a0) this.T).onPostClose();
        this.V = false;
        t();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostOpen(boolean z16) throws JSONException {
        ((r54.a0) this.T).onPostOpen(z16);
        this.V = true;
        t();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreClose() {
        View viewFindViewById;
        ((r54.a0) this.T).onPreClose();
        this.f163893g.setClickable(true);
        RelativeLayout relativeLayout = this.f163890d;
        if (relativeLayout != null && (viewFindViewById = relativeLayout.findViewById(R.id.ovx)) != null) {
            viewFindViewById.setOnTouchListener(null);
        }
        if (relativeLayout != null) {
            relativeLayout.setOnTouchListener(null);
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreOpen() {
        f64.o.f(f64.o.f226133a, 17L, "1", null, 0L, null, 0L, 60, null);
        ((r54.a0) this.T).onPreOpen();
        this.f163893g.setClickable(false);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:298:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0261  */
    /* JADX WARN: Type inference failed for: r11v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v61, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v69, types: [com.tencent.mm.storage.r2] */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r3v32, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v17, types: [android.view.View, android.widget.RelativeLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(b64.f r35) {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.e1.p(b64.f):void");
    }

    public boolean q(View view, View view2) {
        return (kotlin.jvm.internal.o.b(view, this.f163890d) || kotlin.jvm.internal.o.b(view2, this.f163891e)) ? false : true;
    }

    public final void r() {
        String strM = m();
        f64.o oVar = f64.o.f226133a;
        int i16 = this.f163906r1.f351854a;
        f64.o.f(oVar, 51L, strM, this.Y, i16 != 1 ? i16 == 2 ? 3 : 1 : 2, null, 0L, 48, null);
        this.f163906r1.getClass();
    }

    public final void s() {
        WeImageView weImageView;
        WeImageView weImageView2;
        TextView textView;
        NoMeasuredTextView noMeasuredTextView;
        Context context = this.f163895i;
        LinearLayout linearLayout = this.f163891e;
        if (linearLayout != null && (noMeasuredTextView = (NoMeasuredTextView) linearLayout.findViewById(R.id.kbb)) != null) {
            noMeasuredTextView.setTextColor(context.getResources().getColor(R.color.FG_0));
        }
        if (linearLayout != null && (textView = (TextView) linearLayout.findViewById(R.id.ouv)) != null) {
            textView.setTextColor(context.getResources().getColor(R.color.FG_1));
            textView.setAlpha(1.0f);
        }
        if (linearLayout != null && (weImageView2 = (WeImageView) linearLayout.findViewById(R.id.leo)) != null) {
            weImageView2.setIconColor(context.getResources().getColor(R.color.Link_100));
            weImageView2.post(new b1(weImageView2));
        }
        if (linearLayout == null || (weImageView = (WeImageView) linearLayout.findViewById(R.id.a4f)) == null) {
            return;
        }
        weImageView.setIconColor(context.getResources().getColor(R.color.FG_2));
    }

    public final void t() {
        boolean z16 = true;
        boolean z17 = r44.f0.f341985a.k().a() == 1;
        TextView textView = this.f163907s;
        TextView textView2 = this.f163898n;
        if (z17) {
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (textView2 != null && textView2.getVisibility() == 0) {
            CharSequence text = textView2 != null ? textView2.getText() : null;
            if (text != null && !wk5.n0.K(text)) {
                z16 = false;
            }
            if (!z16) {
                if (textView == null) {
                    return;
                }
                textView.setVisibility(8);
                return;
            }
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u() {
        /*
            r17 = this;
            r0 = r17
            p64.f r1 = p64.i.a()
            java.lang.String r4 = r1.e()
            r0.U = r4
            android.widget.ImageView r12 = r0.f163915x
            r13 = 8
            com.tencent.mm.ui.widget.imageview.WeImageView r14 = r0.f163914w
            android.content.Context r15 = r0.f163895i
            r11 = 0
            if (r4 == 0) goto L48
            if (r14 != 0) goto L1a
            goto L1d
        L1a:
            r14.setVisibility(r13)
        L1d:
            android.widget.TextView r2 = r17.n()
            r3 = 2131778043(0x7f1059fb, float:1.9187604E38)
            java.lang.String r3 = r15.getString(r3)
            r2.setText(r3)
            if (r12 == 0) goto L48
            r12.setVisibility(r11)
            p64.f r2 = p64.i.a()
            r5 = 0
            s44.b r6 = s44.b.FG_1
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 116(0x74, float:1.63E-43)
            r16 = 0
            r3 = r12
            r1 = r11
            r11 = r16
            p64.f.U(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            oh5.f0 r2 = oh5.f0.f319900a
            goto L4a
        L48:
            r1 = r11
            r2 = 0
        L4a:
            if (r2 != 0) goto L66
            if (r14 != 0) goto L4f
            goto L52
        L4f:
            r14.setVisibility(r1)
        L52:
            if (r12 != 0) goto L55
            goto L58
        L55:
            r12.setVisibility(r13)
        L58:
            android.widget.TextView r2 = r17.n()
            r3 = 2131778045(0x7f1059fd, float:1.9187608E38)
            java.lang.String r3 = r15.getString(r3)
            r2.setText(r3)
        L66:
            java.lang.Class<lq1.v> r2 = lq1.v.class
            bv4.m r2 = bv4.n0.c(r2)
            lq1.v r2 = (lq1.v) r2
            android.widget.TextView r3 = r17.n()
            kq1.a r2 = (kq1.a) r2
            java.lang.String r4 = "more_tab_add_status_text"
            r2.pe(r3, r4)
            android.widget.TextView r3 = r17.n()
            com.tencent.mm.plugin.textstatus.ui.c1 r4 = new com.tencent.mm.plugin.textstatus.ui.c1
            r4.<init>(r0)
            r5 = 32
            r2.Cd(r3, r5, r4)
            p64.f r2 = p64.i.a()
            boolean r2 = r2.v()
            if (r2 == 0) goto Ld7
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_LAST_CLIENT_VERSION_FOR_EMOJI_APPBRAND_PANEL_INT
            int r2 = r2.r(r3, r1)
            int r3 = tq4.lf.f366626g
            if (r2 == r3) goto La6
            r11 = 1
            goto La7
        La6:
            r11 = r1
        La7:
            boolean r1 = r15 instanceof com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity
            if (r1 == 0) goto Lae
            com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity r15 = (com.tencent.mm.plugin.mvvmbase.BaseMvvmFragmentActivity) r15
            goto Laf
        Lae:
            r15 = 0
        Laf:
            if (r15 == 0) goto Lc6
            d05.z r1 = d05.z.f207384a
            d05.v r1 = r1.a(r15)
            java.lang.Class<mb3.b> r3 = mb3.b.class
            androidx.lifecycle.c1 r1 = r1.a(r3)
            mb3.b r1 = (mb3.b) r1
            com.tencent.mm.sdk.coroutines.LifecycleScope r1 = r1.B3()
            if (r1 == 0) goto Lc6
            goto Lc8
        Lc6:
            kotlinx.coroutines.x0 r1 = us4.m.f375432a
        Lc8:
            r3 = r1
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293216c
            r5 = 0
            com.tencent.mm.plugin.textstatus.ui.d1 r6 = new com.tencent.mm.plugin.textstatus.ui.d1
            r1 = 0
            r6.<init>(r0, r2, r11, r1)
            r7 = 2
            r8 = 0
            kotlinx.coroutines.l.d(r3, r4, r5, r6, r7, r8)
        Ld7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.e1.u():void");
    }
}
