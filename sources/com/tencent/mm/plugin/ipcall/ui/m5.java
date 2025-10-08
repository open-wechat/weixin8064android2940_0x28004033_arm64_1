package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class m5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ IPCallUserProfileUI f134468d;

    public m5(IPCallUserProfileUI iPCallUserProfileUI) {
        this.f134468d = iPCallUserProfileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallUserProfileUI iPCallUserProfileUI = this.f134468d;
        Intent intent = new Intent(iPCallUserProfileUI, (Class<?>) IPCallAllRecordUI.class);
        if (!x8.K0(iPCallUserProfileUI.f134260u)) {
            intent.putExtra("IPCallAllRecordUI_contactId", iPCallUserProfileUI.f134260u);
        } else if (!x8.K0(iPCallUserProfileUI.f134261v)) {
            intent.putExtra("IPCallAllRecordUI_phoneNumber", iPCallUserProfileUI.f134261v);
        }
        intent.putExtra("IPCallAllRecordUI_isSinglePhoneNumber", iPCallUserProfileUI.f134264y);
        IPCallUserProfileUI iPCallUserProfileUI2 = this.f134468d;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(iPCallUserProfileUI2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$11", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        iPCallUserProfileUI2.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(iPCallUserProfileUI2, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$11", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
