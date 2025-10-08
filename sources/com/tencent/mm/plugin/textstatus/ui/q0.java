package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class q0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f164251d;

    public q0(Context context) {
        this.f164251d = context;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        u44.c cVar = u44.c.f369894a;
        cVar.f(true);
        cVar.e(true);
        tw4.u7.m(this.f164251d, "\u7ea2\u70b9\u4fe1\u606f\u6e05\u7406\u5b8c\u6bd5");
        ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
