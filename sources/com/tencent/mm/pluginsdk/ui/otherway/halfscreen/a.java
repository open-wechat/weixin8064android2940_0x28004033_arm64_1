package com.tencent.mm.pluginsdk.ui.otherway.halfscreen;

import android.view.View;
import bs.x;
import bv4.n0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ List f180516d;

    /* renamed from: e */
    public final /* synthetic */ c f180517e;

    public a(List list, c cVar) {
        this.f180516d = list;
        this.f180517e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/otherway/halfscreen/MultiShareHeaderUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        List list = this.f180516d;
        if (list != null) {
            ((x60.g) ((x) n0.c(x.class))).fa(this.f180517e.getContext(), list, 7);
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/otherway/halfscreen/MultiShareHeaderUIC$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
