package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p8 f95254d;

    /* renamed from: e */
    public final /* synthetic */ String f95255e;

    public f8(p8 p8Var, String str) {
        this.f95254d = p8Var;
        this.f95255e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v7 v7Var = this.f95254d.f95657h;
        if (v7Var != null) {
            String type = this.f95255e;
            kotlin.jvm.internal.o.g(type, "type");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "click type content, content = ".concat(type), null);
            q7 q7Var = ((a7) v7Var).f94898a;
            q7Var.getClass();
            s65.a1.f(new s6(q7Var, type, 1, true));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
