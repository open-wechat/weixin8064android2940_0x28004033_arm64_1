package com.tencent.mm.plugin.finder.highlight;

import android.view.View;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import wq4.v51;

/* loaded from: classes9.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f105593d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f105594e;

    public e(f fVar, d dVar) {
        this.f105593d = fVar;
        this.f105594e = dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = (l) this.f105593d.f105595e;
        lVar.getClass();
        d highlight = this.f105594e;
        kotlin.jvm.internal.o.g(highlight, "highlight");
        n nVar = lVar.f105612a;
        k kVar = nVar.f105615b;
        v51 v51Var = highlight.f105592d;
        if (kVar != null) {
            s0 s0Var = ((r) kVar).f105627a.f105628d;
            FinderVideoLayout finderVideoLayout = s0Var != null ? (FinderVideoLayout) s0Var.n(R.id.e_k) : null;
            if (finderVideoLayout != null) {
                FinderVideoLayout.Z(finderVideoLayout, v51Var.getInteger(0) * 1000, 3, 0.0f, false, null, 28, null);
            }
            if (finderVideoLayout != null) {
                finderVideoLayout.b0(true);
            }
        }
        nVar.a(v51Var, "view_clk");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
