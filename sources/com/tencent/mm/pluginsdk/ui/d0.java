package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BioHelperUI f180368d;

    public d0(BioHelperUI bioHelperUI) {
        this.f180368d = bioHelperUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/BioHelperUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BioHelperUI bioHelperUI = this.f180368d;
        bioHelperUI.f179465n.g(bioHelperUI);
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/BioHelperUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
