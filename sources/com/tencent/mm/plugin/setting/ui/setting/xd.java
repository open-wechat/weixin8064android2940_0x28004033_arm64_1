package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public final class xd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SettingsHearingAidTestUI f152190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd(SettingsHearingAidTestUI settingsHearingAidTestUI) {
        super(0);
        this.f152190d = settingsHearingAidTestUI;
    }

    @Override // di5.a
    public Object invoke() {
        SettingsHearingAidTestUI settingsHearingAidTestUI = this.f152190d;
        TextView textView = settingsHearingAidTestUI.f151056f;
        if (textView == null) {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
        Runnable runnable = settingsHearingAidTestUI.f151072y;
        textView.removeCallbacks(runnable);
        TextView textView2 = settingsHearingAidTestUI.f151056f;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
        textView2.setText(settingsHearingAidTestUI.getString(R.string.nxd));
        TextView textView3 = settingsHearingAidTestUI.f151056f;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("tipsInfo");
            throw null;
        }
        textView3.setVisibility(0);
        TextView textView4 = settingsHearingAidTestUI.f151056f;
        if (textView4 != null) {
            textView4.postDelayed(runnable, 3000L);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("tipsInfo");
        throw null;
    }
}
