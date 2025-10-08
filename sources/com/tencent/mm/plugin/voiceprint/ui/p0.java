package com.tencent.mm.plugin.voiceprint.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoicePrintStateSettingUI f166212d;

    public p0(VoicePrintStateSettingUI voicePrintStateSettingUI) {
        this.f166212d = voicePrintStateSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        VoicePrintStateSettingUI voicePrintStateSettingUI = this.f166212d;
        String string = voicePrintStateSettingUI.getString(R.string.j0y);
        ((g70.f) jVar).getClass();
        boolean zA = pp4.u.a(voicePrintStateSettingUI, "android.permission.RECORD_AUDIO", 80, "", string);
        Boolean boolValueOf = Boolean.valueOf(zA);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.VoicePrintStateSettingUI", "summerper checkPermission checkmicrophone[%b], stack[%s], activity[%s]", boolValueOf, new c4(), voicePrintStateSettingUI);
        if (zA) {
            voicePrintStateSettingUI.M6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/voiceprint/ui/VoicePrintStateSettingUI$showCreateView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
