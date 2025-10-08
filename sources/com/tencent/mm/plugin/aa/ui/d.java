package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class d implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a */
    public final /* synthetic */ AAEntranceUI f68405a;

    public d(AAEntranceUI aAEntranceUI) {
        this.f68405a = aAEntranceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        Intent intent = new Intent(this.f68405a.getContext(), (Class<?>) AAQueryListUI.class);
        AAEntranceUI aAEntranceUI = this.f68405a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(aAEntranceUI, arrayList.toArray(), "com/tencent/mm/plugin/aa/ui/AAEntranceUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        aAEntranceUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(aAEntranceUI, "com/tencent/mm/plugin/aa/ui/AAEntranceUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
