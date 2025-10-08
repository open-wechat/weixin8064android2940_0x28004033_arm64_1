package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class m implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsVoicePrintUI f166206d;

    public m(SettingsVoicePrintUI settingsVoicePrintUI) {
        this.f166206d = settingsVoicePrintUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/SettingsVoicePrintUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        SettingsVoicePrintUI settingsVoicePrintUI = this.f166206d;
        String string = settingsVoicePrintUI.getString(R.string.j0y);
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(settingsVoicePrintUI, "android.permission.RECORD_AUDIO", 80, "", string);
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.VoiceSettingsUI", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", boolValueOf, new c4(), settingsVoicePrintUI);
        if (!zA) {
            ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/SettingsVoicePrintUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i16 = SettingsVoicePrintUI.f166129m;
        settingsVoicePrintUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/SettingsVoicePrintUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
