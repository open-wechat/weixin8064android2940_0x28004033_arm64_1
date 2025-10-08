package com.tencent.mm.plugin.setting.ui.setting;

import android.os.Handler;
import android.os.Message;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.transvoice.ui.SoundWaveView;

/* loaded from: classes7.dex */
public final class id implements Handler.Callback {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestEnvironmentUI f151665d;

    public id(SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI) {
        this.f151665d = settingsHearingAidTestEnvironmentUI;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        SettingsHearingAidTestEnvironmentUI settingsHearingAidTestEnvironmentUI = this.f151665d;
        if (settingsHearingAidTestEnvironmentUI.isFinishing() || settingsHearingAidTestEnvironmentUI.isDestroyed()) {
            return true;
        }
        Object obj = msg.obj;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (System.currentTimeMillis() - settingsHearingAidTestEnvironmentUI.f151050s < 3000) {
            return true;
        }
        TextView textView = settingsHearingAidTestEnvironmentUI.f151040f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTV");
            throw null;
        }
        textView.setVisibility(0);
        if (zBooleanValue) {
            TextView textView2 = settingsHearingAidTestEnvironmentUI.f151040f;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView2.setText(settingsHearingAidTestEnvironmentUI.getString(R.string.nx_));
            TextView textView3 = settingsHearingAidTestEnvironmentUI.f151040f;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView3.setTextColor(settingsHearingAidTestEnvironmentUI.getResources().getColor(R.color.Brand_100));
            SoundWaveView soundWaveView = settingsHearingAidTestEnvironmentUI.f151041g;
            if (soundWaveView == null) {
                kotlin.jvm.internal.o.o("newVoice2txtTxtReactWave");
                throw null;
            }
            soundWaveView.setWaveColor(settingsHearingAidTestEnvironmentUI.getResources().getColor(R.color.Brand_100));
            if (System.currentTimeMillis() - settingsHearingAidTestEnvironmentUI.f151050s >= 2000) {
                settingsHearingAidTestEnvironmentUI.b(false);
            }
        } else {
            TextView textView4 = settingsHearingAidTestEnvironmentUI.f151040f;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView4.setText(settingsHearingAidTestEnvironmentUI.getString(R.string.nx9));
            TextView textView5 = settingsHearingAidTestEnvironmentUI.f151040f;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("titleTV");
                throw null;
            }
            textView5.setTextColor(settingsHearingAidTestEnvironmentUI.getResources().getColor(R.color.Yellow_100));
            SoundWaveView soundWaveView2 = settingsHearingAidTestEnvironmentUI.f151041g;
            if (soundWaveView2 == null) {
                kotlin.jvm.internal.o.o("newVoice2txtTxtReactWave");
                throw null;
            }
            soundWaveView2.setWaveColor(settingsHearingAidTestEnvironmentUI.getResources().getColor(R.color.Yellow_100));
            settingsHearingAidTestEnvironmentUI.b(true);
        }
        return true;
    }
}
