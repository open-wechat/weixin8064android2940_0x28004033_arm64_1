package com.tencent.mm.plugin.setting.ui.setting;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class ul extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ SettingsSwitchAccountUI f152076d;

    public ul(SettingsSwitchAccountUI settingsSwitchAccountUI) {
        this.f152076d = settingsSwitchAccountUI;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsSwitchAccountUI", "up animation end", null);
        com.tencent.mm.app.p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
        SettingsSwitchAccountUI settingsSwitchAccountUI = this.f152076d;
        Intent intentB = p7Var.b(settingsSwitchAccountUI);
        intentB.addFlags(67108864);
        SettingsSwitchAccountUI settingsSwitchAccountUI2 = this.f152076d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentB);
        Collections.reverse(arrayList);
        ie0.a.d(settingsSwitchAccountUI2, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsSwitchAccountUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(settingsSwitchAccountUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsSwitchAccountUI$7", "onAnimationEnd", "(Landroid/animation/Animator;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        settingsSwitchAccountUI.finish();
        tw4.f.i(settingsSwitchAccountUI);
    }
}
