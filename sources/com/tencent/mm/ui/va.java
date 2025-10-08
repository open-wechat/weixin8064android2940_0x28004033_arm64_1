package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class va implements com.tencent.mm.ui.widget.dialog.t1 {
    public va(y9 y9Var) {
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (!z16) {
            ql3.f.INSTANCE.c(15181, 2);
            return;
        }
        ql3.f.INSTANCE.c(15181, 3);
        Intent intent = new Intent();
        intent.setClassName(com.tencent.mm.sdk.platformtools.a3.f181961b, "com.tencent.mm.plugin.setting.ui.setting.SettingsFontUI");
        intent.addFlags(268435456);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController$9", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/MMActivityController$9", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
