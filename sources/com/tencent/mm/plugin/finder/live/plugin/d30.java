package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import wq4.gx1;

/* loaded from: classes3.dex */
public final class d30 implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f106314d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f106315e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f106316f;

    /* renamed from: g, reason: collision with root package name */
    public final qd2.t f106317g;

    /* renamed from: h, reason: collision with root package name */
    public final String f106318h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f106319i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f106320m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f106321n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f106322o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f106323p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f106324q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f106325r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f106326s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f106327t;

    /* renamed from: u, reason: collision with root package name */
    public final String f106328u;

    /* renamed from: v, reason: collision with root package name */
    public final String f106329v;

    /* renamed from: w, reason: collision with root package name */
    public final long f106330w;

    /* renamed from: x, reason: collision with root package name */
    public kotlinx.coroutines.q2 f106331x;

    public d30(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106314d = context;
        this.f106315e = buContext;
        this.f106316f = statusMonitor;
        this.f106317g = tVar;
        this.f106318h = "FinderLivePlayListBubble";
        this.f106320m = oh5.h.a(new c30(this));
        this.f106321n = oh5.h.a(new b30(this));
        oh5.h.a(new p20(this));
        this.f106322o = oh5.h.a(new q20(this));
        this.f106323p = oh5.h.a(new r20(this));
        this.f106324q = oh5.h.a(new s20(this));
        this.f106325r = oh5.h.a(new m20(this));
        this.f106326s = oh5.h.a(new n20(this));
        this.f106327t = oh5.h.a(new o20(this));
        this.f106328u = "PORTRAIT_ACTION_FINDER_PLAY_LIST_CLICK";
        this.f106329v = "PORTRAIT_ACTION_BUNDLE_OPEN_PLAY_LIST";
        this.f106330w = 5000L;
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.f45039ax4, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f106319i = (ViewGroup) viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f106317g;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
        FinderJumpInfo finderJumpInfo = null;
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (string == null) {
            string = "";
        }
        if (kotlin.jvm.internal.o.b(string, this.f106328u)) {
            FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
            Bundle bundle2 = obj instanceof Bundle ? (Bundle) obj : null;
            byte[] byteArray = bundle2 != null ? bundle2.getByteArray(this.f106329v) : null;
            if (byteArray != null) {
                try {
                    finderJumpInfo2.parseFrom(byteArray);
                    finderJumpInfo = finderJumpInfo2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            if (finderJumpInfo != null) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                Context context = this.f106314d;
                kotlin.jvm.internal.o.g(context, "context");
                y42.t2 t2Var = y42.t2.f429717a;
                y42.l0 l0Var = new y42.l0(finderJumpInfo);
                l0Var.f429624n = 0;
                y42.t2.g(t2Var, context, l0Var, 0, null, 8, null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a(qd2.d0 d0Var) {
        ((TextView) ((oh5.n) this.f106320m).getValue()).setText(d0Var.f335573v.getString(1));
        TextView textView = (TextView) ((oh5.n) this.f106321n).getValue();
        ViewGroup viewGroup = this.f106319i;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        Context context = viewGroup.getContext();
        gx1 gx1Var = d0Var.f335573v;
        textView.setText(context.getString(R.string.e4r, qp4.m1.d("HH:mm", gx1Var.getInteger(2))));
        int integer = gx1Var.getInteger(4);
        oh5.g gVar = this.f106323p;
        oh5.g gVar2 = this.f106322o;
        tb2.e eVar = this.f106315e;
        if (integer == 0) {
            View view = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) ((oh5.n) gVar).getValue()).setText(viewGroup.getContext().getString(R.string.e4q));
            kotlinx.coroutines.q2 q2Var = this.f106331x;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        } else {
            View view2 = (View) ((oh5.n) gVar2).getValue();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) ((oh5.n) gVar).getValue()).setText(viewGroup.getContext().getString(R.string.e4s));
            n82.b bVar = eVar.f363005i;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(bVar, kotlinx.coroutines.internal.b0.f293133a, null, new u20(this, d0Var, null), 2, null);
        }
        boolean zC1 = md2.k4.f304092a.C1(eVar);
        oh5.g gVar3 = this.f106327t;
        oh5.g gVar4 = this.f106326s;
        oh5.g gVar5 = this.f106324q;
        if (zC1) {
            View view3 = (View) ((oh5.n) gVar5).getValue();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((View) ((oh5.n) gVar5).getValue()).setOnClickListener(null);
            ((TextView) ((oh5.n) gVar4).getValue()).setVisibility(0);
            ((TextView) ((oh5.n) gVar4).getValue()).setText(this.f106314d.getString(R.string.e8k, Long.valueOf(gx1Var.getLong(3))));
            View view4 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(4);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = (View) ((oh5.n) gVar5).getValue();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((TextView) ((oh5.n) gVar4).getValue()).setVisibility(8);
            View view6 = (View) ((oh5.n) gVar3).getValue();
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePlayListBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromotePlayListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((View) ((oh5.n) gVar5).getValue()).setOnClickListener(new y20(this, d0Var));
            ((View) ((oh5.n) gVar3).getValue()).setOnClickListener(new z20(this, d0Var));
        }
        ((View) ((oh5.n) this.f106325r).getValue()).setOnClickListener(new a30(this, d0Var));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.bys;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.d0) {
            a((qd2.d0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f106319i;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.d0) {
            a((qd2.d0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
