package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class fd implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidInitUI f151563a;

    public fd(SettingsHearingAidInitUI settingsHearingAidInitUI) {
        this.f151563a = settingsHearingAidInitUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            int i16 = SettingsHearingAidInitUI.f151026s;
            SettingsHearingAidInitUI settingsHearingAidInitUI = this.f151563a;
            settingsHearingAidInitUI.getClass();
            ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Ia(us4.m.b(settingsHearingAidInitUI), i90.m0.f268528e);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsHearingAidInitUI", "updateXWebAudioHAidConfig, enable:false, haidType:o, haidDevice:0", null);
            com.tencent.xweb.z2.E(false, 0, 0, null);
            if (!js4.d.g() && !js4.d.f() && !js4.d.e()) {
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(settingsHearingAidInitUI.getContext());
                r1Var.g(settingsHearingAidInitUI.getString(R.string.f48772ij4));
                r1Var.n(settingsHearingAidInitUI.getString(R.string.f46425vi));
                r1Var.a(true);
                r1Var.l(new bd(settingsHearingAidInitUI));
                r1Var.o();
                return;
            }
            AppCompatActivity context = settingsHearingAidInitUI.getContext();
            int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.f48109nw0);
            b4Var.c();
            Button button = settingsHearingAidInitUI.f151034o;
            if (button == null) {
                kotlin.jvm.internal.o.o("cancelBtn");
                throw null;
            }
            button.setVisibility(8);
            Button button2 = settingsHearingAidInitUI.f151033n;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("startBtn");
                throw null;
            }
            button2.setVisibility(0);
            settingsHearingAidInitUI.K6();
        }
    }
}
