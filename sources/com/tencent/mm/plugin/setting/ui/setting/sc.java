package com.tencent.mm.plugin.setting.ui.setting;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.io.IOException;

/* loaded from: classes10.dex */
public final class sc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidAudioCardViewManager f152007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f152008e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager, int i16) {
        super(0);
        this.f152007d = settingsHearingAidAudioCardViewManager;
        this.f152008e = i16;
    }

    @Override // di5.a
    public Object invoke() throws IllegalStateException, IOException, IllegalArgumentException {
        SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = this.f152007d;
        ((LinearLayout) settingsHearingAidAudioCardViewManager.f151015i.get(settingsHearingAidAudioCardViewManager.f151013g)).setVisibility(8);
        int i16 = this.f152008e;
        settingsHearingAidAudioCardViewManager.f151013g = i16;
        settingsHearingAidAudioCardViewManager.f151014h = false;
        if (settingsHearingAidAudioCardViewManager.isAutoPlay) {
            settingsHearingAidAudioCardViewManager.f151012f = true;
            Object obj = settingsHearingAidAudioCardViewManager.f151015i.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            Object objJ = vk5.d0.j(new g4.u1((ViewGroup) obj));
            kotlin.jvm.internal.o.e(objJ, "null cannot be cast to non-null type com.tencent.mm.plugin.setting.ui.setting.SettingsHearingAidAudioCardView");
            int i17 = SettingsHearingAidAudioCardView.f150995u;
            ((SettingsHearingAidAudioCardView) objJ).a(false);
        }
        return oh5.f0.f319900a;
    }
}
