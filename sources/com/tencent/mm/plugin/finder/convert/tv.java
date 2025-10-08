package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tv implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uv f98952d;

    /* renamed from: e */
    public final /* synthetic */ sf2.n6 f98953e;

    public tv(uv uvVar, sf2.n6 n6Var) {
        this.f98952d = uvVar;
        this.f98953e = n6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderTextModConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f98952d.f99039f.invoke(this.f98953e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderTextModConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
