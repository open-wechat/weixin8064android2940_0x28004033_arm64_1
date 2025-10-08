package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class k6 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ Activity f194905a;

    public k6(q5 q5Var, Activity activity) {
        this.f194905a = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (!z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15181, 2);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15181, 3);
        Intent intent = new Intent();
        intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.setting.ui.setting.SettingsFontUI");
        Activity activity = this.f194905a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/conversation/InitHelper$8", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/conversation/InitHelper$8", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
