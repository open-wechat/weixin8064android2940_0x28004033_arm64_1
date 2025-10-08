package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ze implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RegByMobileSendSmsUI f69998d;

    public ze(RegByMobileSendSmsUI regByMobileSendSmsUI) {
        this.f69998d = regByMobileSendSmsUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SENDTO");
        StringBuilder sb6 = new StringBuilder("smsto:");
        RegByMobileSendSmsUI regByMobileSendSmsUI = this.f69998d;
        sb6.append(regByMobileSendSmsUI.f69278g);
        intent.setData(Uri.parse(sb6.toString()));
        intent.putExtra("sms_body", regByMobileSendSmsUI.f69277f);
        try {
            RegByMobileSendSmsUI regByMobileSendSmsUI2 = this.f69998d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(regByMobileSendSmsUI2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            regByMobileSendSmsUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(regByMobileSendSmsUI2, "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            regByMobileSendSmsUI.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RegByMobileSendSmsUI", e16.getMessage(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileSendSmsUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
