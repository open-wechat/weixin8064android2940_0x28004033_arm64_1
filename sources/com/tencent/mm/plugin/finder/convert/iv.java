package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class iv implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.v1 f98048d;

    public iv(com.tencent.mm.ui.widget.dialog.v1 v1Var) {
        this.f98048d = v1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$showAggregatedMentionList$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f98048d.o();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert$showAggregatedMentionList$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
