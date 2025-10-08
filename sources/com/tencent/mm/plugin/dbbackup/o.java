package com.tencent.mm.plugin.dbbackup;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class o implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DBRecoveryUI f91508d;

    public o(DBRecoveryUI dBRecoveryUI) {
        this.f91508d = dBRecoveryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/dbbackup/DBRecoveryUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int[] iArr = DBRecoveryUI.f91419r;
        this.f91508d.K6();
        ie0.a.h(this, "com/tencent/mm/plugin/dbbackup/DBRecoveryUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
