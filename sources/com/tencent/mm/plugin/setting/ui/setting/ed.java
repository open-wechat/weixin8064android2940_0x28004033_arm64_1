package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class ed implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151528d;

    public ed(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151528d = settingsHearingAidInitUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SettingsHearingAidInitUI.f151026s;
        SettingsHearingAidInitUI settingsHearingAidInitUI = this.f151528d;
        settingsHearingAidInitUI.getClass();
        ho4.j0 j0Var = settingsHearingAidInitUI.f151038z5;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        settingsHearingAidInitUI.f151038z5 = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(s.o.f351259d, settingsHearingAidInitUI.A5);
        ho4.j0 j0Var2 = settingsHearingAidInitUI.f151038z5;
        boolean z16 = false;
        if (j0Var2 != null && ((io4.e) j0Var2).f271784c) {
            z16 = true;
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "requestAudioFocus: not gain focus", null);
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "requestAudioFocus: gain focus", null);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((g70.f) jVar).getClass();
        if (pp4.u.d(context, "android.permission.RECORD_AUDIO", true)) {
            SettingsHearingAidInitUI.a(settingsHearingAidInitUI);
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).Ca(80, new kp(settingsHearingAidInitUI), "android.permission.RECORD_AUDIO");
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidInitUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
