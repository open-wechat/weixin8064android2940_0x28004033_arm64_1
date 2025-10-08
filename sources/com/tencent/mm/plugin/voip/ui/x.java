package com.tencent.mm.plugin.voip.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f166979d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f166980e;

    /* renamed from: f */
    public final /* synthetic */ w f166981f;

    public x(y yVar, c75.s0 s0Var, w wVar) {
        this.f166979d = yVar;
        this.f166980e = s0Var;
        this.f166981f = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/ui/QosParamsConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f166979d.f166983e.invoke(Integer.valueOf(this.f166980e.getAdapterPosition()), this.f166981f);
        ie0.a.h(this, "com/tencent/mm/plugin/voip/ui/QosParamsConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
