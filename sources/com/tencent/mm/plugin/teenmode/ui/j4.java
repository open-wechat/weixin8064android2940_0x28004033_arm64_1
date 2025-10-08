package com.tencent.mm.plugin.teenmode.ui;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class j4 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ k4 f163135a;

    public j4(k4 k4Var) {
        this.f163135a = k4Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            k4 k4Var = this.f163135a;
            Intent intent = new Intent(k4Var.f163149d.f163160d.getContext(), (Class<?>) TeenModePrivatePwdUI.class);
            intent.putExtra("intent_process", 5);
            SettingsTeenModeMain settingsTeenModeMain = k4Var.f163149d.f163160d;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(settingsTeenModeMain, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$27$2$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsTeenModeMain.startActivity((Intent) arrayList.get(0));
            ie0.a.f(settingsTeenModeMain, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$27$2$1", "onDialogClick", "(ZLjava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
