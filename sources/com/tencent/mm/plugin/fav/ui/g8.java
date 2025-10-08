package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p8 f95306d;

    /* renamed from: e */
    public final /* synthetic */ a02.a f95307e;

    public g8(p8 p8Var, a02.a aVar) {
        this.f95306d = p8Var;
        this.f95307e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u7 u7Var = this.f95306d.f95658i;
        if (u7Var != null) {
            a02.a tagInfo = this.f95307e;
            kotlin.jvm.internal.o.g(tagInfo, "tagInfo");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "click tag content, content = " + tagInfo.field_name + ", id = " + tagInfo.field_id, null);
            String field_name = tagInfo.field_name;
            kotlin.jvm.internal.o.f(field_name, "field_name");
            q7 q7Var = ((f7) u7Var).f95253a;
            q7Var.getClass();
            s65.a1.f(new s6(q7Var, field_name, 2, true));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
