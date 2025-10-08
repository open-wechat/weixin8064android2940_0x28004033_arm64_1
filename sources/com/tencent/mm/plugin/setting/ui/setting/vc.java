package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class vc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidFinishUI f152116d;

    public vc(SettingsHearingAidFinishUI settingsHearingAidFinishUI) {
        this.f152116d = settingsHearingAidFinishUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IllegalStateException, IOException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidFinishUI settingsHearingAidFinishUI = this.f152116d;
        if (!settingsHearingAidFinishUI.A5) {
            AppCompatActivity context = settingsHearingAidFinishUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.f48143fl);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidFinishUI.f151017f;
        if (settingsHearingAidAudioCardView == null) {
            kotlin.jvm.internal.o.o("audioCardView");
            throw null;
        }
        if (settingsHearingAidAudioCardView.isPlaying) {
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView");
                throw null;
            }
            settingsHearingAidAudioCardView.b(true);
        } else {
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView");
                throw null;
            }
            settingsHearingAidAudioCardView.a(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidFinishUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
