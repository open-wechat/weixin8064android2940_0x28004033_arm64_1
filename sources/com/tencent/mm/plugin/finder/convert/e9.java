package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class e9 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97690d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f97691e;

    public e9(c75.s0 s0Var, od odVar) {
        this.f97690d = s0Var;
        this.f97691e = odVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        c75.s0 s0Var = this.f97690d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        Object objA = d05.z.f207384a.a((MMActivity) context).a(jz.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        g42.d dVarR = pp2.k9.R((pp2.k9) objA, 0, 1, null);
        if (dVarR != null) {
            dVarR.a(new g42.a(21, s0Var.getItemId()));
        }
        boolean z16 = this.f97691e.f98486h == 4;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return z16;
    }
}
