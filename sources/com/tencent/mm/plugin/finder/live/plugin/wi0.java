package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class wi0 implements ul0, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f108875d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f108876e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f108877f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f108878g;

    /* renamed from: h, reason: collision with root package name */
    public final qd2.t f108879h;

    /* renamed from: i, reason: collision with root package name */
    public final String f108880i;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f108881m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f108882n;

    public wi0(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108875d = context;
        this.f108876e = buContext;
        this.f108877f = statusMonitor;
        this.f108878g = lVar;
        this.f108879h = tVar;
        this.f108880i = "FinderLiveWecomBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.b1z, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f108881m = (ViewGroup) viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f108879h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void a(qd2.z zVar) {
        ViewGroup viewGroup = this.f108881m;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.eqy);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.fr8);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById2 = viewGroup.findViewById(R.id.hhj);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.fr7);
        com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
        textView.setText(zVar.f335647v.getString(0));
        md2.k4 k4Var = md2.k4.f304092a;
        if (k4Var.A1()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveWeComItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveWeComItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setOnClickListener(new ti0(this, zVar));
            textView2.setVisibility(4);
            return;
        }
        textView2.setVisibility(0);
        int i16 = k4Var.C1(this.f108876e) ? 4 : 0;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveWeComItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveWecomBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveWeComItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new ui0(this, zVar));
        viewFindViewById2.setOnClickListener(new vi0(this, zVar));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.z) {
            a((qd2.z) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f108881m;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.z) {
            qd2.z zVar = (qd2.z) data;
            a(zVar);
            w62.c cVar = w62.c.f389175a;
            tb2.e eVar = this.f108876e;
            String string = zVar.f335647v.getString(3);
            if (string == null) {
                string = "";
            }
            w62.c.c(cVar, eVar, 1, 3, string, 0, null, 0, 0, null, 0, 1008, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f108882n;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            zd2.c6 c6Var = (zd2.c6) this.f108876e.a(zd2.c6.class);
            ViewGroup viewGroup = this.f108881m;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.feature.openim.api.INetSceneSearchOpenIMContact");
            c6Var.E3(context, (o60.v) n1Var);
        }
        rg0.j1.d().s(r41.e.CTRL_INDEX, this);
    }
}
