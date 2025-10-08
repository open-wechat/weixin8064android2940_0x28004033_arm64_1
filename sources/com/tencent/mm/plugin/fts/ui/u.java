package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSAddWw f129855d;

    public u(FTSAddWw fTSAddWw) {
        this.f129855d = fTSAddWw;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSAddWw$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f129855d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSAddWw$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
