package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class eg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hg f97702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.e1 f97703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97704f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f97705g;

    public eg(hg hgVar, sf2.e1 e1Var, c75.s0 s0Var, int i16) {
        this.f97702d = hgVar;
        this.f97703e = e1Var;
        this.f97704f = s0Var;
        this.f97705g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert$refresh$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hg hgVar = this.f97702d;
        hgVar.f97947h.invoke(Boolean.TRUE);
        hgVar.n(this.f97703e, this.f97704f, this.f97705g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert$refresh$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
