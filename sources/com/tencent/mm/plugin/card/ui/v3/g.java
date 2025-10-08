package com.tencent.mm.plugin.card.ui.v3;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f89938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f89940f;

    public g(c75.s0 s0Var, CardHomePageV3UI cardHomePageV3UI, j jVar) {
        this.f89938d = s0Var;
        this.f89939e = cardHomePageV3UI;
        this.f89940f = jVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI$CardConverter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        a aVar = (a) this.f89938d.f20435i;
        CardHomePageV3UI cardHomePageV3UI = this.f89939e;
        o55.r rVar = new o55.r(cardHomePageV3UI.getContext(), view);
        rVar.f316747u = new e(cardHomePageV3UI);
        rVar.f316750x = new f(this.f89940f, aVar);
        kotlin.jvm.internal.o.d(view);
        Point pointA = um1.b0.a(view);
        rVar.n(pointA.x, pointA.y);
        ie0.a.i(false, this, "com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI$CardConverter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
