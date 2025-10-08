package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class dg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ hg f97626d;

    /* renamed from: e */
    public final /* synthetic */ sf2.e1 f97627e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f97628f;

    /* renamed from: g */
    public final /* synthetic */ int f97629g;

    public dg(hg hgVar, sf2.e1 e1Var, c75.s0 s0Var, int i16) {
        this.f97626d = hgVar;
        this.f97627e = e1Var;
        this.f97628f = s0Var;
        this.f97629g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert$refresh$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hg hgVar = this.f97626d;
        hgVar.f97947h.invoke(Boolean.FALSE);
        hgVar.n(this.f97627e, this.f97628f, this.f97629g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert$refresh$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
