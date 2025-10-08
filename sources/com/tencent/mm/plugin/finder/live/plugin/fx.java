package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class fx implements ul0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f106670d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f106671e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f106672f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f106673g;

    /* renamed from: h, reason: collision with root package name */
    public final qd2.t f106674h;

    /* renamed from: i, reason: collision with root package name */
    public final String f106675i;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f106676m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f106677n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.q2 f106678o;

    public fx(Context context, tb2.e buContext, aj0.c statusMonitor, di5.l lVar, qd2.t tVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f106670d = context;
        this.f106671e = buContext;
        this.f106672f = statusMonitor;
        this.f106673g = lVar;
        this.f106674h = tVar;
        this.f106675i = "FinderLiveMpArticleBubble";
        View viewInflate = com.tencent.mm.ui.ad.b(context).inflate(R.layout.ans, (ViewGroup) null);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.f106676m = (ViewGroup) viewInflate;
    }

    public static final void a(fx fxVar, String str) {
        fxVar.getClass();
        Intent intent = new Intent();
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        kotlin.jvm.internal.o.f(builderBuildUpon, "buildUpon(...)");
        builderBuildUpon.appendQueryParameter(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "221");
        String string = builderBuildUpon.build().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        boolean zE = md2.j4.f304079a.E();
        Context context = fxVar.f106670d;
        if (zE) {
            tw4.u7.makeText(context, "url: ".concat(string), 0).show();
        }
        intent.putExtra("rawUrl", string);
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public qd2.t A() {
        return this.f106674h;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void U() {
    }

    public final void b(qd2.x xVar) {
        ViewGroup viewGroup = this.f106676m;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.fbl);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.f41314fi1);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.f41313fi0);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        View viewFindViewById = viewGroup.findViewById(R.id.eqy);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.z3 z3Var = new oe2.z3(xVar.f335645v.getString(2), com.tencent.mm.plugin.finder.storage.f40.f119621e);
        kotlin.jvm.internal.o.d(imageView);
        dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.A));
        textView.setText(xVar.f335645v.getString(0));
        textView2.setText(xVar.f335645v.getString(4));
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        viewGroup.setOnClickListener(new dx(this, xVar));
        if (md2.k4.f304092a.C1(this.f106671e)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveMpArticleItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveMpArticleItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveMpArticleItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveMpArticleBubble", "refreshView", "(Lcom/tencent/mm/plugin/finder/live/view/convert/PromoteLiveMpArticleItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new ex(this, xVar));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int b0() {
        return R.id.eqy;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void c0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.x) {
            b((qd2.x) data);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void g0() {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public View getView() {
        ViewGroup viewGroup = this.f106676m;
        if (viewGroup != null) {
            return viewGroup;
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public void j(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (data instanceof qd2.x) {
            qd2.x xVar = (qd2.x) data;
            b(xVar);
            w62.c cVar = w62.c.f389175a;
            tb2.e eVar = this.f106671e;
            String string = xVar.f335645v.getString(3);
            if (string == null) {
                string = "";
            }
            w62.c.c(cVar, eVar, 1, 2, string, 0, null, 0, 0, null, 0, 1008, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.ul0
    public int m0() {
        return R.id.hhj;
    }
}
