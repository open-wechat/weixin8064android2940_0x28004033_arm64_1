package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ x f98708d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98709e;

    /* renamed from: f */
    public final /* synthetic */ long f98710f;

    public r(x xVar, c75.s0 s0Var, long j16) {
        this.f98708d = xVar;
        this.f98709e = s0Var;
        this.f98710f = j16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderCollectionFilterConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        x.n(this.f98708d, this.f98709e, true, this.f98710f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderCollectionFilterConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
