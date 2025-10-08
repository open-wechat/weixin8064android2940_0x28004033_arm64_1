package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class hv implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ov f97971d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97972e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.g f97973f;

    public hv(ov ovVar, c75.s0 s0Var, sf2.g gVar) {
        this.f97971d = ovVar;
        this.f97972e = s0Var;
        this.f97973f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$refreshExpandAggregatedBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f97972e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ov.n(this.f97971d, context, this.f97973f.f355358d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$refreshExpandAggregatedBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
