package com.tencent.mm.plugin.dbbackup;

import android.content.DialogInterface;
import android.view.View;
import com.tencent.mm.ui.nb;
import com.tencent.wcdb.database.SQLiteCipherSpec;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ DBRecoveryUI f91505d;

    public l(DBRecoveryUI dBRecoveryUI) {
        this.f91505d = dBRecoveryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        DBRecoveryUI dBRecoveryUI = this.f91505d;
        if (dBRecoveryUI.f91426n == 0) {
            SQLiteCipherSpec sQLiteCipherSpec = e0.f91480m;
            nb.h(true);
            return;
        }
        View view = dBRecoveryUI.f91421f;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/dbbackup/DBRecoveryUI$1", "onClick", "(Landroid/content/DialogInterface;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/dbbackup/DBRecoveryUI$1", "onClick", "(Landroid/content/DialogInterface;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = dBRecoveryUI.f91422g;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/dbbackup/DBRecoveryUI$1", "onClick", "(Landroid/content/DialogInterface;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/dbbackup/DBRecoveryUI$1", "onClick", "(Landroid/content/DialogInterface;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
