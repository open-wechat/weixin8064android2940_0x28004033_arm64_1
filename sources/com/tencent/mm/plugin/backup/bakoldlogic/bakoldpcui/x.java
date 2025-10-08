package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class x implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BakToPcUI f87122d;

    public x(BakToPcUI bakToPcUI) {
        this.f87122d = bakToPcUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakToPcUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BakToPcUI bakToPcUI = this.f87122d;
        if (bakToPcUI.f87079f == 0) {
            ng1.a.h().j().f311093c = 2;
            ng1.a.h().j().a();
            ng1.a.h().k().e(1);
            bakToPcUI.N6(1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakToPcUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
