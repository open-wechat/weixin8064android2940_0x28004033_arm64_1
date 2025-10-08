package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class rv implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f108176d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f108177e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f108178f;

    /* renamed from: g, reason: collision with root package name */
    public final qd2.t f108179g;

    /* renamed from: h, reason: collision with root package name */
    public final String f108180h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f108181i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f108182m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f108183n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f108184o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f108185p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f108186q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f108187r;

    public rv(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108176d = context;
        this.f108177e = buContext;
        this.f108178f = lVar;
        this.f108179g = tVar;
        this.f108180h = "FinderLiveMemberBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.aub, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f108181i = (ViewGroup) viewInflate;
        this.f108182m = oh5.h.a(new pv(this));
        this.f108183n = oh5.h.a(new qv(this));
        this.f108184o = oh5.h.a(new lv(this));
        this.f108185p = oh5.h.a(new jv(this));
        this.f108186q = oh5.h.a(new kv(this));
        this.f108187r = oh5.h.a(new mv(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f108179g;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a(qd2.a0 a0Var) {
        ((ImageView) ((oh5.n) this.f108182m).getValue()).setImageDrawable(com.tencent.mm.ui.gk.e(this.f108176d, R.raw.vip_filled_new, Color.parseColor("#C4A364")));
        ((TextView) ((oh5.n) this.f108183n).getValue()).setText(a0Var.f335567v.getString(0));
        ((TextView) ((oh5.n) this.f108184o).getValue()).setText(a0Var.f335567v.getString(1));
        ((View) ((oh5.n) this.f108186q).getValue()).setOnClickListener(new nv(this, a0Var));
        boolean zC1 = md2.k4.f304092a.C1(this.f108177e);
        oh5.g gVar = this.f108187r;
        oh5.g gVar2 = this.f108185p;
        if (zC1) {
            View view = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteMemberItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteMemberItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) ((oh5.n) gVar).getValue()).setVisibility(8);
            return;
        }
        View view2 = (View) ((oh5.n) gVar2).getValue();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteMemberItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMemberBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteMemberItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((TextView) ((oh5.n) gVar).getValue()).setVisibility(0);
        ((View) ((oh5.n) gVar2).getValue()).setOnClickListener(new ov(this, a0Var));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.a0) {
            a((qd2.a0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        return this.f108181i;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.a0) {
            qd2.a0 a0Var = (qd2.a0) data;
            a(a0Var);
            w62.c.c(w62.c.f389175a, this.f108177e, 1, 10, String.valueOf(a0Var.f335623d), 0, null, 0, 0, null, 0, 1008, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
