package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import android.widget.Toast;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class l5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallUserProfileUI f134426d;

    public l5(IPCallUserProfileUI iPCallUserProfileUI) {
        this.f134426d = iPCallUserProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12766, 4);
        IPCallUserProfileUI iPCallUserProfileUI = this.f134426d;
        com.tencent.mm.sdk.platformtools.b0.d(com.tencent.mm.sdk.platformtools.a3.f181960a, null, iPCallUserProfileUI.f134261v, null);
        Toast.makeText(iPCallUserProfileUI, R.string.g43, 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
