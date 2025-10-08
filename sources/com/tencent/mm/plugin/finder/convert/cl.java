package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class cl implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fl f97535d;

    /* renamed from: e */
    public final /* synthetic */ View f97536e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f97537f;

    /* renamed from: g */
    public final /* synthetic */ d52.c f97538g;

    public cl(fl flVar, View view, c75.s0 s0Var, d52.c cVar) {
        this.f97535d = flVar;
        this.f97536e = view;
        this.f97537f = s0Var;
        this.f97538g = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert$refreshFollowBtnLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View followBtnLayout = this.f97536e;
        kotlin.jvm.internal.o.f(followBtnLayout, "$followBtnLayout");
        fl.n(this.f97535d, followBtnLayout, this.f97537f, this.f97538g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLiveMsgConvert$refreshFollowBtnLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
