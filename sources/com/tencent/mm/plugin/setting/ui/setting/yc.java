package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class yc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidFinishUI f152235d;

    public yc(SettingsHearingAidFinishUI settingsHearingAidFinishUI) {
        this.f152235d = settingsHearingAidFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidFinishUI settingsHearingAidFinishUI = this.f152235d;
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidFinishUI.f151017f;
        if (settingsHearingAidAudioCardView == null) {
            kotlin.jvm.internal.o.o("audioCardView");
            throw null;
        }
        settingsHearingAidAudioCardView.b(true);
        if (!settingsHearingAidFinishUI.f151022n) {
            Intent intent = new Intent(settingsHearingAidFinishUI, (Class<?>) SettingsHearingAidInitUI.class);
            intent.putExtra("result_code", 0);
            intent.putExtra("audio_test_abandon", true);
            intent.addFlags(603979776);
            SettingsHearingAidFinishUI settingsHearingAidFinishUI2 = this.f152235d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(settingsHearingAidFinishUI2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsHearingAidFinishUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(settingsHearingAidFinishUI2, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$5", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            settingsHearingAidFinishUI.finish();
        } else {
            if (!settingsHearingAidFinishUI.A5) {
                AppCompatActivity context = settingsHearingAidFinishUI.getContext();
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.d(R.string.f48143fl);
                b4Var.c();
                ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            SettingsHearingAidFinishUI.K6(settingsHearingAidFinishUI);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
