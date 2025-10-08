package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes10.dex */
public final class p2 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiRecommendPrivacySettingsUI f92671a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f92672b;

    public p2(EmojiRecommendPrivacySettingsUI emojiRecommendPrivacySettingsUI, MMSwitchBtn mMSwitchBtn) {
        this.f92671a = emojiRecommendPrivacySettingsUI;
        this.f92672b = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        EmojiRecommendPrivacySettingsUI emojiRecommendPrivacySettingsUI = this.f92671a;
        String string = ((TextView) emojiRecommendPrivacySettingsUI.findViewById(R.id.sqf)).getText().toString();
        View viewFindViewById = emojiRecommendPrivacySettingsUI.findViewById(R.id.sqg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMSwitchBtn recommendUnSaved = this.f92672b;
        kotlin.jvm.internal.o.f(recommendUnSaved, "$recommendUnSaved");
        emojiRecommendPrivacySettingsUI.K6(string, viewFindViewById, recommendUnSaved);
        com.tencent.mm.storage.l4.f183600d.ma(z16);
    }
}
