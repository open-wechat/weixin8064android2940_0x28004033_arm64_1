package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class qd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f151933d;

    public qd(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f151933d = settingsHearingAidTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalStateException, IOException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$initAudioTestDisable$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f151933d;
        if (!settingsHearingAidTestUI.f151074z5) {
            AppCompatActivity context = settingsHearingAidTestUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.fl);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$initAudioTestDisable$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidTestUI.f151058h;
        if (settingsHearingAidAudioCardView == null) {
            kotlin.jvm.internal.o.o("audioCardView1");
            throw null;
        }
        if (settingsHearingAidAudioCardView.isPlaying) {
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView.b(true);
        } else {
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView1");
                throw null;
            }
            settingsHearingAidAudioCardView.a(true);
        }
        settingsHearingAidTestUI.N6(true);
        SettingsHearingAidTestUI.L6(settingsHearingAidTestUI, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$initAudioTestDisable$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
