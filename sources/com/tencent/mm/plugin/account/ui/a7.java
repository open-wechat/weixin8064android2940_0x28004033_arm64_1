package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginVoiceUI f69406d;

    public a7(LoginVoiceUI loginVoiceUI) {
        this.f69406d = loginVoiceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginVoiceUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11557, 2);
        Intent intent = new Intent();
        LoginVoiceUI loginVoiceUI = this.f69406d;
        intent.putExtra("Kusername", loginVoiceUI.f69019y);
        intent.putExtra("kscene_type", 1);
        oq4.l.n(loginVoiceUI.getContext(), "voiceprint", ".ui.VoiceLoginUI", intent, 1024);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginVoiceUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
