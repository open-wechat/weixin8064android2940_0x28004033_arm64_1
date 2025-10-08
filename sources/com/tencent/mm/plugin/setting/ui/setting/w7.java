package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class w7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y7 f152150d;

    /* renamed from: e */
    public final /* synthetic */ int f152151e;

    /* renamed from: f */
    public final /* synthetic */ ni6 f152152f;

    public w7(y7 y7Var, int i16, ni6 ni6Var) {
        this.f152150d = y7Var;
        this.f152151e = i16;
        this.f152152f = ni6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$SettingsAuthListAdapter$updateAuthItem$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t7 t7Var = this.f152150d.f152225m;
        if (t7Var != null) {
            int i16 = this.f152151e;
            SettingsAuthUI settingsAuthUI = ((c8) t7Var).f151443a;
            ni6 userAuthApp = this.f152152f;
            kotlin.jvm.internal.o.g(userAuthApp, "userAuthApp");
            try {
                settingsAuthUI.f150944t = i16;
                Intent intent = new Intent(settingsAuthUI.getContext(), (Class<?>) SettingsDelAuthUI.class);
                intent.putExtra("key_user_auth_app", userAuthApp.toByteArray());
                settingsAuthUI.startActivityForResult(intent, 1000);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsAuthUI", e16, "jump to SettingsDelAuthUI exception", new Object[0]);
            }
            mp3.f.f306155a.a(204, userAuthApp);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsAuthUI$SettingsAuthListAdapter$updateAuthItem$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
