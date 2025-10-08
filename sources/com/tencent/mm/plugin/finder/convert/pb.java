package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.so3;

/* loaded from: classes.dex */
public final class pb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ so3 f98550d;

    public pb(so3 so3Var) {
        this.f98550d = so3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshMultiIconReason$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        String string = this.f98550d.getString(0);
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Ye(string, context);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshMultiIconReason$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
