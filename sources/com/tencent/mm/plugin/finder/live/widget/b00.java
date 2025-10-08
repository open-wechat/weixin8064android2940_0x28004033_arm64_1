package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import wq4.gk1;
import wq4.ok1;
import wq4.qx2;
import wq4.zx1;

/* loaded from: classes3.dex */
public final class b00 extends com.tencent.mm.ui.widget.dialog.d2 {

    /* renamed from: e, reason: collision with root package name */
    public View f111286e;

    /* renamed from: f, reason: collision with root package name */
    public View f111287f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f111288g;

    /* renamed from: h, reason: collision with root package name */
    public View f111289h;

    /* renamed from: i, reason: collision with root package name */
    public ViewGroup f111290i;

    /* renamed from: m, reason: collision with root package name */
    public ProgressBar f111291m;

    /* renamed from: n, reason: collision with root package name */
    public long f111292n;

    /* renamed from: o, reason: collision with root package name */
    public pz f111293o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f111294p;

    /* renamed from: q, reason: collision with root package name */
    public int f111295q;

    /* renamed from: r, reason: collision with root package name */
    public qb2.dd f111296r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.plugin.i f111297s;

    /* renamed from: t, reason: collision with root package name */
    public long f111298t;

    public static final void e(b00 b00Var) {
        Context context;
        qx2 qx2Var;
        if (b00Var.f111298t != 0) {
            return;
        }
        b00Var.f111298t = System.currentTimeMillis();
        qb2.dd ddVar = b00Var.f111296r;
        if (ddVar != null) {
            View view = b00Var.f111286e;
            if (view == null || (context = view.getContext()) == null) {
                context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            Context context2 = context;
            com.tencent.mm.plugin.finder.live.plugin.i iVar = b00Var.f111297s;
            if (iVar != null) {
                zd2.x0 x0Var = (zd2.x0) iVar.P0(zd2.x0.class);
                com.tencent.mm.plugin.finder.live.plugin.i iVar2 = b00Var.f111297s;
                if (iVar2 != null) {
                    zd2.v0 v0Var = (zd2.v0) iVar2.P0(zd2.v0.class);
                    zx1 zx1Var = new zx1();
                    ok1 ok1Var = v0Var.C2;
                    zx1Var.set(0, (ok1Var == null || (qx2Var = (qx2) ok1Var.getCustom(7)) == null) ? null : qx2Var.getString(1));
                    zx1Var.set(1, Integer.valueOf(b00Var.f111295q));
                    gk1 gk1Var = v0Var.f444216s2;
                    zx1Var.set(2, gk1Var != null ? gk1Var.getString(2) : null);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveVisitorGameTeamPaymentBottomPage", "doPayment " + v0Var.f444163i3 + ' ' + b00Var.f111295q + ' ' + zx1Var.getString(0) + ' ' + zx1Var.getString(2), null);
                    ProgressBar progressBar = b00Var.f111291m;
                    if (!(progressBar != null && progressBar.getVisibility() == 0) && v0Var.f444163i3 < b00Var.f111295q) {
                        b00Var.f111298t = 0L;
                        ah0.v.V(new zz(b00Var));
                        return;
                    }
                    md2.k4 k4Var = md2.k4.f304092a;
                    kotlin.jvm.internal.o.d(context2);
                    k4Var.g3(context2, true);
                    long j16 = x0Var.f444317q.getLong(0);
                    long j17 = x0Var.f444313m;
                    com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(zx1Var.toByteArray());
                    ph5.p0 p0Var = ph5.p0.f327427d;
                    com.tencent.mm.plugin.finder.live.plugin.i iVar3 = b00Var.f111297s;
                    String str = iVar3 != null ? ((zd2.x0) iVar3.P0(zd2.x0.class)).f444322v : null;
                    com.tencent.mm.plugin.finder.live.plugin.i iVar4 = b00Var.f111297s;
                    qb2.dd.c(ddVar, context2, j16, j17, null, 0, 0, null, "", 2, gVarB, p0Var, null, null, str, iVar4 != null ? ((zd2.x0) iVar4.P0(zd2.x0.class)).f444314n : null, new qz(context2, zx1Var, b00Var), 6144, null);
                }
            }
        }
    }

    public static final void f(b00 b00Var, boolean z16) {
        View view = b00Var.f111286e;
        Context context = view != null ? view.getContext() : null;
        if (context instanceof FragmentActivity) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var = b00Var.f198375d;
            if (v1Var != null) {
                v1Var.p(true);
            }
            qb2.dd ddVar = b00Var.f111296r;
            if (ddVar != null) {
                af4.k kVarH = qb2.dd.h(ddVar, (FragmentActivity) context, z16 ? 12 : 11, 0, new wz(b00Var), 4, null);
                if (kVarH != null) {
                    ((ef4.s) kVarH).f221090m = new xz(b00Var);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.da9, (ViewGroup) null, false);
        viewInflate.findViewById(R.id.enx).setOnClickListener(new rz(this));
        TextView textView = (TextView) viewInflate.findViewById(R.id.kso);
        if (textView != null) {
            j42.n.b(textView, true);
        }
        View viewFindViewById = viewInflate.findViewById(R.id.eyz);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new tz(this, context));
        }
        this.f111287f = viewInflate.findViewById(R.id.f1m);
        this.f111289h = viewInflate.findViewById(R.id.f1k);
        this.f111288g = (TextView) viewInflate.findViewById(R.id.f1o);
        this.f111290i = (ViewGroup) viewInflate.findViewById(R.id.f1l);
        this.f111291m = (ProgressBar) viewInflate.findViewById(R.id.f1n);
        viewInflate.findViewById(R.id.f1l).setOnClickListener(new uz(this));
        this.f111286e = viewInflate;
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void c() {
        this.f111298t = 0L;
        View view = this.f111286e;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.kso) : null;
        if (textView != null) {
            textView.setText(String.valueOf(this.f111295q));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f111292n = jCurrentTimeMillis;
        qb2.dd ddVar = this.f111296r;
        if (ddVar != null) {
            ((qb2.e4) ddVar).P(jCurrentTimeMillis, new a00(this));
        }
    }
}
