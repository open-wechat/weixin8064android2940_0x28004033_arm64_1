package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f129995d;

    public z(e0 e0Var) {
        this.f129995d = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSVoiceInputDialog$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f129995d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/widget/FTSVoiceInputDialog$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
