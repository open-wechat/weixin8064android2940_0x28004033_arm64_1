package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ h f170246d;

    public g(h hVar) {
        this.f170246d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayCollection$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f170246d.f186182f.a(null);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/ContactWidgetWxPayCollection$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
