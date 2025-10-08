package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class de implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f151495d;

    public de(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        this.f151495d = settingsHearingAidTestUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setContinueBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f151495d;
        if (!settingsHearingAidTestUI.f151074z5) {
            AppCompatActivity context = settingsHearingAidTestUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.fl);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setContinueBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!settingsHearingAidTestUI.f151073z) {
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
            textView2.setText(settingsHearingAidTestUI.getString(R.string.nwu));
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
        } else if (settingsHearingAidTestUI.B) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView = settingsHearingAidTestUI.f151060m;
            if (settingsHearingAidAudioCardView == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            int i17 = settingsHearingAidTestUI.I;
            i90.a1 a1Var = i17 != 1 ? i17 != 2 ? i17 != 3 ? i90.a1.f268473f : i90.a1.f268480p : i90.a1.f268477m : i90.a1.f268474g;
            settingsHearingAidTestUI.G = a1Var;
            settingsHearingAidAudioCardView.setSource(a1Var.f268491d);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = settingsHearingAidTestUI.f151057g;
            if (settingsHearingAidAudioCardViewManager == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager.d(true);
            settingsHearingAidTestUI.N6(false);
            SettingsHearingAidTestUI.L6(settingsHearingAidTestUI, 0);
        } else if (settingsHearingAidTestUI.C) {
            SettingsHearingAidAudioCardView settingsHearingAidAudioCardView2 = settingsHearingAidTestUI.f151060m;
            if (settingsHearingAidAudioCardView2 == null) {
                kotlin.jvm.internal.o.o("audioCardView3");
                throw null;
            }
            int i18 = settingsHearingAidTestUI.I;
            i90.a1 a1Var2 = i18 != 1 ? i18 != 2 ? i18 != 3 ? i90.a1.f268473f : i90.a1.f268481q : i90.a1.f268478n : i90.a1.f268475h;
            settingsHearingAidTestUI.G = a1Var2;
            settingsHearingAidAudioCardView2.setSource(a1Var2.f268491d);
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager2 = settingsHearingAidTestUI.f151057g;
            if (settingsHearingAidAudioCardViewManager2 == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager2.d(true);
            settingsHearingAidTestUI.N6(false);
            SettingsHearingAidTestUI.L6(settingsHearingAidTestUI, 0);
        } else if (settingsHearingAidTestUI.D || settingsHearingAidTestUI.E) {
            i90.a1 a1Var3 = settingsHearingAidTestUI.G;
            if (a1Var3 == null) {
                kotlin.jvm.internal.o.o("modeInfo");
                throw null;
            }
            String.valueOf(a1Var3);
            i90.a1 a1Var4 = settingsHearingAidTestUI.G;
            if (a1Var4 == null) {
                kotlin.jvm.internal.o.o("modeInfo");
                throw null;
            }
            SettingsHearingAidTestUI.M6(settingsHearingAidTestUI, a1Var4);
        } else {
            TextView textView5 = settingsHearingAidTestUI.f151056f;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView5.removeCallbacks(settingsHearingAidTestUI.f151072y);
            TextView textView6 = settingsHearingAidTestUI.f151056f;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView6.setText(settingsHearingAidTestUI.getString(R.string.nw3));
            TextView textView7 = settingsHearingAidTestUI.f151056f;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView7.setVisibility(0);
            TextView textView8 = settingsHearingAidTestUI.f151056f;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("tipsInfo");
                throw null;
            }
            textView8.postDelayed(settingsHearingAidTestUI.f151072y, 3000L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setContinueBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
