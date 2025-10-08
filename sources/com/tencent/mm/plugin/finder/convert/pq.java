package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class pq implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ kj2.b f98584d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f98585e;

    /* renamed from: f */
    public final /* synthetic */ View f98586f;

    /* renamed from: g */
    public final /* synthetic */ View f98587g;

    /* renamed from: h */
    public final /* synthetic */ View f98588h;

    /* renamed from: i */
    public final /* synthetic */ View f98589i;

    /* renamed from: m */
    public final /* synthetic */ TextView f98590m;

    /* renamed from: n */
    public final /* synthetic */ TextView f98591n;

    public pq(kj2.b bVar, c75.s0 s0Var, View view, View view2, View view3, View view4, TextView textView, TextView textView2) {
        this.f98584d = bVar;
        this.f98585e = s0Var;
        this.f98586f = view;
        this.f98587g = view2;
        this.f98588h = view3;
        this.f98589i = view4;
        this.f98590m = textView;
        this.f98591n = textView2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kj2.b bVar = this.f98584d;
        bVar.f290577o = true;
        di5.l lVar = bVar.f290580r;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(bVar.f290569d));
        }
        qq.o(this.f98586f, this.f98584d, this.f98587g, this.f98588h, this.f98589i, this.f98590m, this.f98591n);
        this.f98585e.itemView.setOnClickListener(null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileAllHeaderConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
