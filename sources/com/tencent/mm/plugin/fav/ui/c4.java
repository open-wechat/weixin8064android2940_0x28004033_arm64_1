package com.tencent.mm.plugin.fav.ui;

import android.os.Message;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class c4 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ FavPostVoiceUI f94975a;

    public c4(FavPostVoiceUI favPostVoiceUI) {
        this.f94975a = favPostVoiceUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        FavPostVoiceUI favPostVoiceUI = this.f94975a;
        favPostVoiceUI.I6();
        favPostVoiceUI.f94829f.setBackgroundResource(R.drawable.awn);
        favPostVoiceUI.f94829f.setEnabled(true);
    }
}
