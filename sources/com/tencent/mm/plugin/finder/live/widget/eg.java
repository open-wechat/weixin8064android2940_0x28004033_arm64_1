package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.jp1;
import wq4.oj1;
import wq4.ql1;

/* loaded from: classes.dex */
public final class eg extends z7 implements View.OnClickListener {
    public static final /* synthetic */ int U = 0;
    public final RecyclerView A;
    public final View B;
    public final View C;
    public final View D;
    public final View E;
    public final View F;
    public final TextView G;
    public final TextView H;
    public final View I;

    /* renamed from: J, reason: collision with root package name */
    public final RoundCornerRelativeLayout f111683J;
    public int K;
    public int L;
    public hh M;
    public uh N;
    public kotlinx.coroutines.q2 P;
    public final od2.o3 Q;
    public ql1 R;
    public boolean S;
    public boolean T;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f111684h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.v1 f111685i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f111686m;

    /* renamed from: n, reason: collision with root package name */
    public final int f111687n;

    /* renamed from: o, reason: collision with root package name */
    public final View f111688o;

    /* renamed from: p, reason: collision with root package name */
    public final View f111689p;

    /* renamed from: q, reason: collision with root package name */
    public final LiveBottomSheetPanel f111690q;

    /* renamed from: r, reason: collision with root package name */
    public final View f111691r;

    /* renamed from: s, reason: collision with root package name */
    public final View f111692s;

    /* renamed from: t, reason: collision with root package name */
    public final View f111693t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f111694u;

    /* renamed from: v, reason: collision with root package name */
    public final View f111695v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f111696w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f111697x;

    /* renamed from: y, reason: collision with root package name */
    public final TextView f111698y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f111699z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(Context context) {
        float height;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f111686m = oh5.h.a(new tf(this));
        boolean z16 = context.getResources().getConfiguration().orientation == 2;
        if (z16) {
            float height2 = getHEIGHT();
            float width = getWIDTH();
            height = (height2 > width ? width : height2) - com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36518cz);
        } else {
            height = getHEIGHT() * (x52.nl.f420402a.n() / 100.0f);
        }
        int i16 = (int) height;
        this.f111687n = i16;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aqh, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f111688o = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.drq);
        this.f111689p = viewFindViewById;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) viewInflate.findViewById(R.id.drr);
        this.f111690q = liveBottomSheetPanel;
        this.f111691r = liveBottomSheetPanel.findViewById(R.id.f40889ds0);
        this.f111692s = liveBottomSheetPanel.findViewById(R.id.drv);
        View viewFindViewById2 = liveBottomSheetPanel.findViewById(R.id.dru);
        this.f111693t = viewFindViewById2;
        this.f111694u = (TextView) liveBottomSheetPanel.findViewById(R.id.f40890ds1);
        this.f111695v = liveBottomSheetPanel.findViewById(R.id.qix);
        this.f111696w = (TextView) liveBottomSheetPanel.findViewById(R.id.qpx);
        TextView textView = (TextView) liveBottomSheetPanel.findViewById(R.id.drx);
        this.f111697x = textView;
        this.f111698y = (TextView) liveBottomSheetPanel.findViewById(R.id.dry);
        this.f111699z = (TextView) liveBottomSheetPanel.findViewById(R.id.drt);
        RecyclerView recyclerView = (RecyclerView) liveBottomSheetPanel.findViewById(R.id.drs);
        this.A = recyclerView;
        View viewFindViewById3 = liveBottomSheetPanel.findViewById(R.id.qie);
        this.B = viewFindViewById3;
        this.C = liveBottomSheetPanel.findViewById(R.id.qre);
        this.D = liveBottomSheetPanel.findViewById(R.id.fcz);
        this.E = liveBottomSheetPanel.findViewById(R.id.f40965qj0);
        this.F = liveBottomSheetPanel.findViewById(R.id.qpl);
        this.G = (TextView) liveBottomSheetPanel.findViewById(R.id.f40966qj1);
        this.H = (TextView) liveBottomSheetPanel.findViewById(R.id.qpm);
        this.I = liveBottomSheetPanel.findViewById(R.id.qiz);
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) liveBottomSheetPanel.findViewById(R.id.qpt);
        float fA = com.tencent.mm.ui.lk.a(context, 12);
        roundCornerRelativeLayout.c(fA, fA, 0.0f, 0.0f);
        this.f111683J = roundCornerRelativeLayout;
        this.K = 1;
        this.L = 1;
        od2.o3 o3Var = new od2.o3();
        o3Var.f318436h = of.f112708d;
        this.Q = o3Var;
        liveBottomSheetPanel.getLayoutParams().height = i16;
        liveBottomSheetPanel.setOnVisibilityListener(new pf(this));
        recyclerView.setLayoutManager(new LinearLayoutManager(viewInflate.getContext()));
        recyclerView.setAdapter(o3Var);
        recyclerView.f(new qf(this));
        viewFindViewById.setOnClickListener(this);
        liveBottomSheetPanel.setOnClickListener(this);
        viewFindViewById2.setOnClickListener(this);
        textView.setOnClickListener(this);
        viewFindViewById3.setOnClickListener(this);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansListWidget", "init isLand:" + z16 + ", DEFAULT_PANEL_HEIGHT:" + i16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(com.tencent.mm.plugin.finder.live.widget.eg r29, wq4.ql1 r30) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.eg.e(com.tencent.mm.plugin.finder.live.widget.eg, wq4.ql1):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAllFansCntDesc() {
        Context context = getContext();
        Object[] objArr = new Object[1];
        ql1 ql1Var = this.R;
        objArr[0] = String.valueOf(ql1Var != null ? ql1Var.getInteger(3) : 0);
        String string = context.getString(R.string.f47426lu0, objArr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    private final kf getListBottomPage() {
        return (kf) ((oh5.n) this.f111686m).getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSuperFansCntDesc() {
        Context context = getContext();
        Object[] objArr = new Object[1];
        ql1 ql1Var = this.R;
        objArr[0] = String.valueOf(ql1Var != null ? ql1Var.getInteger(7) : 0);
        String string = context.getString(R.string.f47435lu3, objArr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResp(ql1 ql1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansListWidget", String.valueOf(ah0.b0.g(ql1Var == null ? "" : ql1Var)), null);
        this.R = ql1Var;
    }

    private final void setShowModify(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansListWidget", "showModify:" + z16, null);
        this.S = z16;
    }

    public final void f() {
        if (this.f111685i == null) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f111684h;
            if (v1Var != null) {
                v1Var.o();
            }
            this.f111684h = null;
        } else {
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = getListBottomPage().f198375d;
            if (v1Var2 != null) {
                v1Var2.o();
            }
            this.f111685i = null;
        }
        this.f111690q.setTranslationY(0.0f);
    }

    public final void g(boolean z16, di5.l lVar) {
        com.tencent.mm.protobuf.g byteString;
        jp1 jp1Var;
        int i16 = md2.k4.f304092a.A1() ? 1 : 2;
        qb2.nc ncVar = qb2.nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(x0Var != null ? x0Var.f444314n : null);
        zd2.x0 x0Var2 = (zd2.x0) ncVar.i(zd2.x0.class);
        long j16 = (x0Var2 == null || (jp1Var = x0Var2.f444317q) == null) ? 0L : jp1Var.getLong(0);
        zd2.x0 x0Var3 = (zd2.x0) ncVar.i(zd2.x0.class);
        long j17 = x0Var3 != null ? x0Var3.f444313m : 0L;
        if (!z16) {
            ql1 ql1Var = this.R;
            if (ql1Var != null) {
                byteString = ql1Var.getByteString(1);
            }
            i62.n nVar = new i62.n(gVarB, j16, j17, byteString, i16, null, this.K, this.L);
            View view = this.f111688o;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            nVar.q(context, view.getContext().getResources().getString(R.string.f9y), 1000L);
            nVar.j().K(new uf(lVar));
        }
        setResp(null);
        byteString = null;
        i62.n nVar2 = new i62.n(gVarB, j16, j17, byteString, i16, null, this.K, this.L);
        View view2 = this.f111688o;
        Context context2 = view2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        nVar2.q(context2, view2.getContext().getResources().getString(R.string.f9y), 1000L);
        nVar2.j().K(new uf(lVar));
    }

    public final void h(com.tencent.mm.ui.widget.dialog.v1 v1Var, boolean z16) {
        int iA;
        List list;
        setShowModify(z16);
        this.f111685i = v1Var;
        kotlinx.coroutines.q2 q2Var = this.P;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        boolean z17 = this.S;
        TextView textView = this.f111697x;
        if (z17) {
            textView.setVisibility(0);
            View view = this.f111692s;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f111695v;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView.setText("");
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.f2 f2Var = (zd2.f2) ncVar.i(zd2.f2.class);
            if (f2Var != null && (list = f2Var.f443771n) != null) {
                ((ArrayList) list).clear();
            }
            zd2.f2 f2Var2 = (zd2.f2) ncVar.i(zd2.f2.class);
            if (f2Var2 != null) {
                f2Var2.f443772o = null;
            }
            this.P = kotlinx.coroutines.l.d(getScope(), null, null, new nf(this, null), 3, null);
        } else {
            textView.setVisibility(8);
            View view3 = this.f111692s;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f111695v;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "adjustShowModifyView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup.LayoutParams layoutParams = this.f111691r.getLayoutParams();
        int dimensionPixelOffset = layoutParams != null ? layoutParams.height : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36543dn);
        View view5 = this.f111688o;
        int iC = com.tencent.mm.ui.nk.c(view5.getContext());
        View view6 = this.f111692s;
        if (view6.getVisibility() == 0) {
            ViewGroup.LayoutParams layoutParams2 = view6.getLayoutParams();
            iA = layoutParams2 != null ? layoutParams2.height : s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 150.0f);
        } else {
            iA = 0;
        }
        RecyclerView recyclerView = this.A;
        recyclerView.getLayoutParams().height = ((this.f111687n - iC) - dimensionPixelOffset) - iA;
        ViewGroup.LayoutParams layoutParams3 = recyclerView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin += iC;
        j();
        if (v1Var == null) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = new com.tencent.mm.ui.widget.dialog.v1(view5.getContext());
            md2.k4 k4Var = md2.k4.f304092a;
            k4Var.Q2(view5);
            v1Var2.B.addView(view5, 0, new FrameLayout.LayoutParams(-1, -1));
            v1Var2.a();
            Context context = view5.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (k4Var.Z1(context)) {
                v1Var2.l(Boolean.TRUE);
                v1Var2.G = true;
            }
            v1Var2.q();
            this.f111684h = v1Var2;
        } else {
            md2.k4.f304092a.Q2(this);
            v1Var.h(getListBottomPage());
        }
        if (md2.k4.f304092a.A1()) {
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            if (v0Var != null && v0Var.W4()) {
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).Mb(yc2.i4.Q, "4", null);
                return;
            }
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            yc2.a1 a1Var = yc2.a1.f433727e;
            h0Var.Na(27L, "4", null);
        }
    }

    public void i() {
        this.f113775f = null;
        f();
        hh hhVar = this.M;
        if (hhVar != null) {
            hhVar.f113775f = null;
        }
        uh uhVar = this.N;
        if (uhVar != null) {
            uhVar.f113775f = null;
            hh hhVar2 = uhVar.f113312o;
            if (hhVar2 != null) {
                hhVar2.f113775f = null;
            }
        }
        this.f111690q.setOnVisibilityListener(null);
        kotlinx.coroutines.q2 q2Var = this.P;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }

    public final void j() {
        g(true, new dg(this));
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f111685i;
        View view = this.f111693t;
        if (v1Var == null) {
            view.setRotation(90.0f);
        } else {
            view.setRotation(180.0f);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String string;
        oj1 oj1Var;
        uh uhVar;
        uh uhVar2;
        hh hhVar;
        hh hhVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oh5.f0 f0Var = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.drq) {
            f();
        } else if (numValueOf == null || numValueOf.intValue() != R.id.dru) {
            if (numValueOf != null && numValueOf.intValue() == R.id.drx) {
                qb2.nc ncVar = qb2.nc.f334681a;
                zd2.f2 f2Var = (zd2.f2) ncVar.i(zd2.f2.class);
                List list = f2Var != null ? f2Var.f443771n : null;
                boolean z16 = list == null || list.isEmpty();
                oh5.f0 f0Var2 = oh5.f0.f319900a;
                if (z16) {
                    if (this.M == null) {
                        Context context = getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        hh hhVar3 = new hh(context);
                        hhVar3.setBackClickListener(new vf(this));
                        this.M = hhVar3;
                    }
                    com.tencent.mm.plugin.finder.live.plugin.i basePlugin = getBasePlugin();
                    if (basePlugin == null || (hhVar2 = this.M) == null) {
                        f0Var2 = null;
                    } else {
                        hhVar2.a(basePlugin);
                    }
                    if (f0Var2 == null && (hhVar = this.M) != null) {
                        hhVar.setScope(getScope());
                    }
                    hh hhVar4 = this.M;
                    if (hhVar4 != null) {
                        hhVar4.c(this.f111684h);
                    }
                    zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
                    if (v0Var != null && v0Var.W4()) {
                        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Mb(yc2.i4.Q, "5", null);
                    } else {
                        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
                        yc2.a1 a1Var = yc2.a1.f433727e;
                        h0Var.Na(27L, "5", null);
                    }
                } else {
                    if (this.N == null) {
                        Context context2 = getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        uh uhVar3 = new uh(context2);
                        uhVar3.setBackClickListener(new wf(this));
                        this.N = uhVar3;
                    }
                    com.tencent.mm.plugin.finder.live.plugin.i basePlugin2 = getBasePlugin();
                    if (basePlugin2 != null && (uhVar2 = this.N) != null) {
                        uhVar2.a(basePlugin2);
                        f0Var = f0Var2;
                    }
                    if (f0Var == null && (uhVar = this.N) != null) {
                        uhVar.setScope(getScope());
                    }
                    uh uhVar4 = this.N;
                    if (uhVar4 != null) {
                        uhVar4.c(this.f111684h);
                    }
                }
            } else if (numValueOf != null && numValueOf.intValue() == R.id.qie) {
                zd2.f2 f2Var2 = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
                if (f2Var2 == null || (oj1Var = f2Var2.f443767g) == null || (string = oj1Var.getString(12)) == null) {
                    string = "";
                }
                String strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(getContext());
                Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                builderBuildUpon.appendQueryParameter("finder_username", strSa);
                String string2 = builderBuildUpon.build().toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                Intent intent = new Intent();
                intent.putExtra("rawUrl", string2);
                intent.putExtra("convertActivityFromTranslucent", true);
                oq4.l.j(getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
            }
        } else if (this.f111685i == null) {
            f();
        } else {
            getListBottomPage().d();
            this.f111685i = null;
            this.f111690q.setTranslationY(0.0f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveFansListWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
