package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class cd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151449d;

    public cd(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151449d = settingsHearingAidInitUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$hearingAidCheckMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsHearingAidInitUI.f151026s;
        SettingsHearingAidInitUI settingsHearingAidInitUI = this.f151449d;
        settingsHearingAidInitUI.getClass();
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.a(settingsHearingAidInitUI, "android.permission.RECORD_AUDIO", 80, null, null)) {
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$hearingAidCheckMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.setClass(settingsHearingAidInitUI, SettingsHearingAidTestEnvironmentUI.class);
        intent.putExtra("audio_test_type", 1);
        intent.putExtra("audio_auto_play", settingsHearingAidInitUI.f151037r);
        settingsHearingAidInitUI.startActivityForResult(intent);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$hearingAidCheckMode$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
