package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gv implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ov f97908d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f97909e;

    /* renamed from: f */
    public final /* synthetic */ sf2.g f97910f;

    public gv(ov ovVar, c75.s0 s0Var, sf2.g gVar) {
        this.f97908d = ovVar;
        this.f97909e = s0Var;
        this.f97910f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$refreshExpandAggregatedBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f97909e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ov.n(this.f97908d, context, this.f97910f.f355358d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$refreshExpandAggregatedBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
