package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class pi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WelcomeActivity f69767d;

    public pi(WelcomeActivity welcomeActivity) {
        this.f69767d = welcomeActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/WelcomeActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("not_auth_setting", true);
        intent.putExtra("from_login_history", true);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.getClass();
        WelcomeActivity welcomeActivity = this.f69767d;
        if (welcomeActivity != null) {
            oq4.l.j(welcomeActivity, "setting", ".ui.setting.SettingsLanguageUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/WelcomeActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
