package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class tc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsHearingAidAudioCardViewManager f152033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f152034e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc(SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager, int i16) {
        super(0);
        this.f152033d = settingsHearingAidAudioCardViewManager;
        this.f152034e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        SettingsHearingAidAudioCardViewManager settingsHearingAidAudioCardViewManager = this.f152033d;
        ArrayList arrayList = settingsHearingAidAudioCardViewManager.f151015i;
        int i16 = this.f152034e;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        kw4.a.b((View) obj, 0.0f, 0L, new sc(settingsHearingAidAudioCardViewManager, i16), 3, null);
        return oh5.f0.f319900a;
    }
}
