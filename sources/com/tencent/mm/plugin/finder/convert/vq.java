package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class vq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gf5.m4 f99114d;

    public vq(gf5.m4 m4Var) {
        this.f99114d = m4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileAllShopConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(np.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        np.a aVar = new np.a(context);
        byte[] byteArray = this.f99114d.b().toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        np.m.n3((np.m) mVarC, aVar, byteArray, null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileAllShopConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
