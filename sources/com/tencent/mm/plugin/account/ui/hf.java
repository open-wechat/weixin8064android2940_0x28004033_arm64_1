package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class hf implements dr.f0 {

    /* renamed from: a */
    public final /* synthetic */ Cif f69587a;

    public hf(Cif cif) {
        this.f69587a = cif;
    }

    @Override // dr.f0
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i17 == -1) {
            String stringExtra = intent.getStringExtra("setpwd_ticket");
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.RegByMobileSetPwdUI", "get reset pwd ticket %s", stringExtra);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                Cif cif = this.f69587a;
                RegByMobileSetPwdUI regByMobileSetPwdUI = cif.f69619d;
                regByMobileSetPwdUI.f69306w = stringExtra;
                regByMobileSetPwdUI.f69307x = 6;
                View view = regByMobileSetPwdUI.f69301r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI$1$1", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI$1$1", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view2 = cif.f69619d.f69298o;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI$1$1", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/account/ui/RegByMobileSetPwdUI$1$1", "onActivityResult", "(IILandroid/content/Intent;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
