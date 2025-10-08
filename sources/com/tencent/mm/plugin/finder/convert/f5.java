package com.tencent.mm.plugin.finder.convert;

import android.os.Bundle;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.z0 f97748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97749e;

    public f5(sf2.z0 z0Var, c75.s0 s0Var) {
        this.f97748d = z0Var;
        this.f97749e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshOrigin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalite17bb73d0180cae18320aefbf49ecd90d");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, "pages/original-profile/entry");
        lf0.g gVar = new lf0.g();
        sf2.z0 z0Var = this.f97748d;
        gVar.h("finderUsername", z0Var.E.getFeedObject().getUsername());
        gVar.h("feedId", ah0.v.t(z0Var.E.getFeedObject().getId()));
        bundle.putString("query", gVar.toString());
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).ae(this.f97749e.f20431e, bundle, true, false, new e5());
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentHeaderConvert$refreshOrigin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
