package com.tencent.mm.plugin.card.ui;

import android.widget.TextView;
import com.tencent.mm.pluginsdk.ui.tools.VideoTextureView;

/* loaded from: classes3.dex */
public class b2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ CardGiftVideoUI f89579d;

    public b2(CardGiftVideoUI cardGiftVideoUI) {
        this.f89579d = cardGiftVideoUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        int i16;
        CardGiftVideoUI cardGiftVideoUI = this.f89579d;
        if (!((VideoTextureView) cardGiftVideoUI.f89474m).isPlaying()) {
            return true;
        }
        int currentPosition = cardGiftVideoUI.f89474m.getCurrentPosition() / 1000;
        TextView textView = cardGiftVideoUI.f89477p;
        if (textView == null || (i16 = cardGiftVideoUI.C) <= 0) {
            return true;
        }
        int i17 = i16 - currentPosition;
        if (i17 < 0) {
            i17 = 0;
        }
        textView.setText(i17 + "\"");
        return true;
    }
}
