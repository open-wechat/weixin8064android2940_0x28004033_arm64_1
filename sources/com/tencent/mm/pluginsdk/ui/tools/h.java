package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181204d;

    public h(AppChooserUI appChooserUI) {
        this.f181204d = appChooserUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f181204d.finish();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
