package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class rj implements View.OnScrollChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsPersonalInfoPreviewUI f151982a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f151983b;

    public rj(SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI, kotlin.jvm.internal.c0 c0Var) {
        this.f151982a = settingsPersonalInfoPreviewUI;
        this.f151983b = c0Var;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$onCreate$2", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        int scrollY = view.getScrollY();
        SettingsPersonalInfoPreviewUI settingsPersonalInfoPreviewUI = this.f151982a;
        int iB = is4.a.b(settingsPersonalInfoPreviewUI.getContext(), 80);
        kotlin.jvm.internal.c0 c0Var = this.f151983b;
        if (scrollY > iB) {
            if (c0Var.f292771d) {
                settingsPersonalInfoPreviewUI.setMMTitle(R.string.iwa);
                settingsPersonalInfoPreviewUI.setActionbarColor(settingsPersonalInfoPreviewUI.getResources().getColor(R.color.aaw));
                settingsPersonalInfoPreviewUI.supportLightStatusBar();
                c0Var.f292771d = false;
            }
        } else if (!c0Var.f292771d) {
            settingsPersonalInfoPreviewUI.setMMTitle("");
            settingsPersonalInfoPreviewUI.setActionbarColor(settingsPersonalInfoPreviewUI.getResources().getColor(R.color.a9e));
            settingsPersonalInfoPreviewUI.setActionbarElementColor(settingsPersonalInfoPreviewUI.getContext().getResources().getColor(R.color.FG_0));
            settingsPersonalInfoPreviewUI.supportLightStatusBar();
            c0Var.f292771d = true;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsPersonalInfoPreviewUI$onCreate$2", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
