package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s0 f163352d;

    /* renamed from: e */
    public final /* synthetic */ c f163353e;

    public b(s0 s0Var, c cVar) {
        this.f163352d = s0Var;
        this.f163353e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/topic/NotifyInfoItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q54.a aVar = q54.a.f333369a;
        Context context = this.f163352d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        di5.a aVar2 = this.f163353e.f163354e;
        aVar.a(context, aVar2 != null ? ((Number) aVar2.invoke()).intValue() : 0, true);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/topic/NotifyInfoItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
