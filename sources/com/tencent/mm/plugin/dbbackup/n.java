package com.tencent.mm.plugin.dbbackup;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import rg0.j1;
import tw4.e1;

/* loaded from: classes10.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DBRecoveryUI f91507d;

    public n(DBRecoveryUI dBRecoveryUI) {
        this.f91507d = dBRecoveryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/dbbackup/DBRecoveryUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (j1.u().m() == null) {
            e1.i(this.f91507d, R.string.bn9, 0);
            ie0.a.h(this, "com/tencent/mm/plugin/dbbackup/DBRecoveryUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        DBRecoveryUI dBRecoveryUI = this.f91507d;
        if (dBRecoveryUI.f91426n != 0) {
            e1.l(dBRecoveryUI, R.string.bn2, 0, R.string.bnb, R.string.bn5, false, new m(this), null, R.color.ej);
        } else {
            dBRecoveryUI.M6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/dbbackup/DBRecoveryUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
