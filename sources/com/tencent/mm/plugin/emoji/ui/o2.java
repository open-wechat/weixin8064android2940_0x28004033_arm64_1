package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes10.dex */
public final class o2 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiRecommendPrivacySettingsUI f92660a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f92661b;

    public o2(EmojiRecommendPrivacySettingsUI emojiRecommendPrivacySettingsUI, MMSwitchBtn mMSwitchBtn) {
        this.f92660a = emojiRecommendPrivacySettingsUI;
        this.f92661b = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        EmojiRecommendPrivacySettingsUI emojiRecommendPrivacySettingsUI = this.f92660a;
        String string = ((TextView) emojiRecommendPrivacySettingsUI.findViewById(R.id.sqi)).getText().toString();
        View viewFindViewById = emojiRecommendPrivacySettingsUI.findViewById(R.id.sqj);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        MMSwitchBtn personalSwitch = this.f92661b;
        kotlin.jvm.internal.o.f(personalSwitch, "$personalSwitch");
        emojiRecommendPrivacySettingsUI.K6(string, viewFindViewById, personalSwitch);
        if (z16) {
            com.tencent.mm.storage.l4.f183600d.ga(true);
            com.tencent.mm.smiley.b0.f182735a.d(true);
        } else {
            com.tencent.mm.storage.l4.f183600d.ga(false);
            com.tencent.mm.smiley.b0.f182735a.e(com.tencent.mm.smiley.y.f182926d);
        }
    }
}
