package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BakToPcUI f87121d;

    public w(BakToPcUI bakToPcUI) {
        this.f87121d = bakToPcUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakToPcUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BakToPcUI bakToPcUI = this.f87121d;
        if (bakToPcUI.f87079f == 0) {
            ng1.a.h().j().f311093c = 1;
            ng1.a.h().k().e(0);
            MMWizardActivity.O6(bakToPcUI, new Intent(bakToPcUI, (Class<?>) BakWaitingUI.class));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/bakoldlogic/bakoldpcui/BakToPcUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
