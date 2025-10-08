package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class fm implements View.OnScrollChangeListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsSystemPermissionUI f151577a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.c0 f151578b;

    public fm(SettingsSystemPermissionUI settingsSystemPermissionUI, kotlin.jvm.internal.c0 c0Var) {
        this.f151577a = settingsSystemPermissionUI;
        this.f151578b = c0Var;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$onCreate$2", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        int scrollY = view.getScrollY();
        SettingsSystemPermissionUI settingsSystemPermissionUI = this.f151577a;
        int iB = is4.a.b(settingsSystemPermissionUI.getContext(), 80);
        kotlin.jvm.internal.c0 c0Var = this.f151578b;
        if (scrollY > iB) {
            if (c0Var.f292771d) {
                settingsSystemPermissionUI.setMMTitle(R.string.ix4);
                settingsSystemPermissionUI.setActionbarColor(settingsSystemPermissionUI.getResources().getColor(R.color.c));
                settingsSystemPermissionUI.supportLightStatusBar();
                c0Var.f292771d = false;
            }
        } else if (!c0Var.f292771d) {
            settingsSystemPermissionUI.setMMTitle("");
            settingsSystemPermissionUI.setActionbarColor(settingsSystemPermissionUI.getResources().getColor(R.color.c));
            settingsSystemPermissionUI.setActionbarElementColor(settingsSystemPermissionUI.getContext().getResources().getColor(R.color.FG_0));
            settingsSystemPermissionUI.supportLightStatusBar();
            c0Var.f292771d = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsSystemPermissionUI$onCreate$2", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
