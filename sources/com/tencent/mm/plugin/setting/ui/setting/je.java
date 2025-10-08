package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class je implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f151705d;

    public je(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f151705d = settingsHearingAidTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setPositiveBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f151705d;
        if (!settingsHearingAidTestUI.f151074z5) {
            AppCompatActivity context = settingsHearingAidTestUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.fl);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setPositiveBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (settingsHearingAidTestUI.f151073z) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidTestUI.f151059i;
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView.setSource(i90.a1.f268489y.f268491d);
            WeButton weButton = settingsHearingAidTestUI.f151063p;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("positiveBtn");
                throw null;
            }
            weButton.setOnClickListener(new he(settingsHearingAidTestUI, settingsHearingAidAudioCardView));
            WeButton weButton2 = settingsHearingAidTestUI.f151062o;
            if (weButton2 == null) {
                kotlin.jvm.internal.o.o("negativeBtn");
                throw null;
            }
            weButton2.setOnClickListener(new ie(settingsHearingAidTestUI, settingsHearingAidAudioCardView));
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView2 = settingsHearingAidTestUI.f151059i;
            if (settingsHearingAidAudioCardView2 == null) {
                kotlin.jvm.internal.o.o("audioCardView2");
                throw null;
            }
            settingsHearingAidAudioCardView2.setHasPlayed(false);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = settingsHearingAidTestUI.f151057g;
            if (settingsHearingAidAudioCardViewManager == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager.d(true);
            settingsHearingAidTestUI.N6(false);
        } else {
            TextView textView = settingsHearingAidTestUI.f151056f;
            if (textView == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView.removeCallbacks(settingsHearingAidTestUI.f151072y);
            TextView textView2 = settingsHearingAidTestUI.f151056f;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView2.setText(settingsHearingAidTestUI.getString(R.string.nw1));
            TextView textView3 = settingsHearingAidTestUI.f151056f;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView3.setVisibility(0);
            TextView textView4 = settingsHearingAidTestUI.f151056f;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView4.postDelayed(settingsHearingAidTestUI.f151072y, 3000L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setPositiveBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
