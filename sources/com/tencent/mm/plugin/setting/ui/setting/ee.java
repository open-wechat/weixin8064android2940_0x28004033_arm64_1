package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class ee implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidTestUI f151529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidAudioCardView f151530e;

    public ee(SettingsHearingAidTestUI settingsHearingAidTestUI, SettingsHearingAidAudioCardView settingsHearingAidAudioCardView) {
        this.f151529d = settingsHearingAidTestUI;
        this.f151530e = settingsHearingAidAudioCardView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setNegativeBtn$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f151529d;
        if (!settingsHearingAidTestUI.f151074z5) {
            Context context = this.f151530e.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.d(R.string.f48143fl);
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setNegativeBtn$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (settingsHearingAidTestUI.f151073z) {
            SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = settingsHearingAidTestUI.f151057g;
            if (settingsHearingAidAudioCardViewManager == null) {
                kotlin.jvm.internal.o.o("audioCardManager");
                throw null;
            }
            settingsHearingAidAudioCardViewManager.c();
            Intent intent = new Intent();
            intent.setClass(settingsHearingAidTestUI, SettingsHearingAidTestUI.class);
            intent.putExtra("audio_auto_play", settingsHearingAidTestUI.getIntent().getBooleanExtra("audio_auto_play", false));
            intent.putExtra("audio_snr", 2);
            intent.putExtra("audio_test_type", 3);
            settingsHearingAidTestUI.startActivityForResult(intent, settingsHearingAidTestUI.H);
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
            textView2.setText(settingsHearingAidTestUI.getString(R.string.f48110nw1));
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
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/SettingsHearingAidTestUI$setNegativeBtn$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
