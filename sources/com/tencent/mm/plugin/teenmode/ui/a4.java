package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class a4 implements View.OnScrollChangeListener {

    /* renamed from: a */
    public final /* synthetic */ SettingsTeenModeMain f163026a;

    public a4(SettingsTeenModeMain settingsTeenModeMain) {
        this.f163026a = settingsTeenModeMain;
    }

    @Override // android.view.View.OnScrollChangeListener
    public void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        int scrollY = view.getScrollY();
        SettingsTeenModeMain settingsTeenModeMain = this.f163026a;
        if (scrollY > is4.a.b(settingsTeenModeMain.getContext(), 144)) {
            settingsTeenModeMain.setMMTitle(R.string.izu);
            settingsTeenModeMain.setActionbarColor(settingsTeenModeMain.getResources().getColor(R.color.aaw));
            settingsTeenModeMain.supportLightStatusBar();
        } else {
            settingsTeenModeMain.setMMTitle("");
            settingsTeenModeMain.setActionbarColor(settingsTeenModeMain.getResources().getColor(R.color.a9e));
            settingsTeenModeMain.setActionbarElementColor(settingsTeenModeMain.getContext().getResources().getColor(R.color.FG_0));
            settingsTeenModeMain.supportLightStatusBar();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/SettingsTeenModeMain$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
