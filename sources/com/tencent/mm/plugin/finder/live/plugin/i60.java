package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.px1;
import wq4.tx1;
import wq4.z15;

/* loaded from: classes3.dex */
public final class i60 implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f106960d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f106961e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f106962f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f106963g;

    /* renamed from: h, reason: collision with root package name */
    public final qd2.t f106964h;

    /* renamed from: i, reason: collision with root package name */
    public final String f106965i;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f106966m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f106967n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.q2 f106968o;

    /* renamed from: p, reason: collision with root package name */
    public qd2.f0 f106969p;

    public i60(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106960d = context;
        this.f106961e = buContext;
        this.f106962f = statusMonitor;
        this.f106963g = lVar;
        this.f106964h = tVar;
        this.f106965i = "FinderLiveRedPacketBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.f45045ay3, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f106966m = (ViewGroup) viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f106964h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
        qd2.f0 f0Var;
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (!kotlin.jvm.internal.o.b(string != null ? string : "", "POST_PORTRAIT") || (f0Var = this.f106969p) == null) {
            return;
        }
        a(f0Var);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a(qd2.f0 f0Var) {
        LinkedList list;
        z15 z15Var;
        ul2.t tVar;
        ul2.u uVar;
        v40 v40Var;
        Context context = this.f106960d;
        boolean z16 = context.getResources().getConfiguration().orientation == 2;
        String str = this.f106965i;
        String string = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, "goRedPacketCoverPage isLandscape:" + z16, null);
        if (z16) {
            qb2.nc ncVar = qb2.nc.f334681a;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
            if (k0Var == null || (v40Var = (v40) k0Var.getPlugin(v40.class)) == null) {
                return;
            }
            i.o1(v40Var, "POST_PORTRAIT", null, 2, null);
            return;
        }
        w62.c.c(w62.c.f389175a, this.f106961e, 5, 7, null, 0, null, 0, 0, null, 0, 1016, null);
        tb2.e eVar = this.f106961e;
        if (((zd2.v0) eVar.a(zd2.v0.class)).C4()) {
            aj0.c cVar = this.f106962f;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
            if (k0Var2 != null && (tVar = (ul2.t) k0Var2.getPlugin(ul2.t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.b();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "needJump:" + f0Var.f335626g, null);
        if (f0Var.f335626g) {
            this.f106968o = kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new c60(this, null), 3, null);
            zd2.x0 x0Var = (zd2.x0) eVar.a(zd2.x0.class);
            new i62.s(x0Var.f444313m, x0Var.f444317q.getLong(0), 7, np2.c.e(context), ((zd2.x0) eVar.a(zd2.x0.class)).f444314n, f0Var.f335625f, new com.tencent.mm.protobuf.g(f0Var.f335580v.toByteArray()), null, null, null, 512, null).j().K(new d60(this, f0Var));
        } else {
            px1 px1Var = f0Var.f335580v;
            if (px1Var != null && (list = px1Var.getList(0)) != null && (z15Var = (z15) ph5.n0.X(list)) != null) {
                string = z15Var.getString(4);
            }
            b(string);
        }
    }

    public final void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f106965i, "url: " + str, null);
        Intent intent = new Intent();
        if (str == null) {
            str = "";
        }
        intent.putExtra("rawUrl", str);
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.n(this.f106960d, "webview", ".ui.tools.WebViewUI", intent, 1011);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    public final void c(qd2.f0 f0Var) {
        Object objG;
        this.f106969p = f0Var;
        ViewGroup viewGroup = this.f106966m;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.f41332fk4);
        View viewFindViewById = viewGroup.findViewById(R.id.hhj);
        View viewFindViewById2 = viewGroup.findViewById(R.id.eqy);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.obc);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.o6s);
        int i16 = 0;
        LinkedList list = f0Var.f335580v.getList(0);
        kotlin.jvm.internal.o.f(list, "getInfos(...)");
        z15 z15Var = (z15) ph5.n0.X(list);
        tb2.e eVar = this.f106961e;
        if (z15Var != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarE = p1Var.e();
            oe2.z3 z3Var = new oe2.z3(z15Var.getString(1), com.tencent.mm.plugin.finder.storage.f40.f119622f);
            kotlin.jvm.internal.o.d(imageView);
            dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.A));
            textView2.setText(z15Var.getString(0));
            String string = z15Var.getString(2);
            if (string != null) {
                kotlin.jvm.internal.o.d(viewFindViewById);
                tx1 tx1VarA = ld2.f0.f297609a.a(string);
                StringBuilder sb6 = new StringBuilder("[saveStatus] status:");
                if (tx1VarA == null || (objG = ah0.b0.g(tx1VarA)) == null) {
                    objG = "null";
                }
                sb6.append(objG);
                sb6.append(", url:");
                sb6.append(string);
                com.tencent.mm.sdk.platformtools.m2.j(this.f106965i, sb6.toString(), null);
                Context context = this.f106960d;
                if (tx1VarA == null) {
                    textView.setText(context.getString(R.string.e9m));
                    textView.setTextColor(context.getResources().getColor(R.color.BW_0));
                    textView.setBackground(context.getResources().getDrawable(R.drawable.a6d));
                    i16 = 0;
                } else {
                    i16 = 0;
                    if (tx1VarA.getBoolean(0)) {
                        textView.setText(context.getString(R.string.e9n));
                        textView.setTextColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
                        textView.setBackground(null);
                        if (viewGroup == null) {
                            kotlin.jvm.internal.o.o("root");
                            throw null;
                        }
                        viewGroup.postDelayed(new e60(f0Var), 5000L);
                    } else if (tx1VarA.getInteger(1) == 0) {
                        textView.setText(context.getString(R.string.e9m));
                        textView.setTextColor(context.getResources().getColor(R.color.BW_0));
                        textView.setBackground(context.getResources().getDrawable(R.drawable.a6d));
                    } else {
                        textView.setText(context.getString(R.string.e9o));
                        textView.setTextColor(context.getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
                        textView.setBackground(null);
                        if (viewGroup == null) {
                            kotlin.jvm.internal.o.o("root");
                            throw null;
                        }
                        viewGroup.postDelayed(new e60(f0Var), 5000L);
                    }
                }
                if (md2.k4.f304092a.C1(eVar)) {
                    viewFindViewById.setOnClickListener(new f60(this, f0Var));
                } else {
                    viewFindViewById.setOnClickListener(new g60(this, f0Var));
                }
            } else {
                i16 = 0;
            }
        }
        if (md2.k4.f304092a.C1(eVar)) {
            textView.setVisibility(8);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteRedPacketItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(i16)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteRedPacketItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        int i17 = i16;
        textView.setVisibility(i17);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteRedPacketItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(i17)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteRedPacketItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setOnClickListener(new h60(this, f0Var));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.f0) {
            c((qd2.f0) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f106966m;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.f0) {
            c((qd2.f0) data);
            w62.c.c(w62.c.f389175a, this.f106961e, 1, 7, null, 0, null, 0, 0, null, 0, 1016, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
