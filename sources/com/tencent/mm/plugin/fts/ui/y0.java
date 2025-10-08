package com.tencent.mm.plugin.fts.ui;

import android.os.Message;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.u7;

/* loaded from: classes9.dex */
public class y0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f130002a;

    public y0(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f130002a = fTSBaseVoiceSearchUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 1) {
            FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f130002a;
            fTSBaseVoiceSearchUI.P.removeMessages(1);
            gw0.d dVar = fTSBaseVoiceSearchUI.N;
            if (dVar != null) {
                dVar.cancel(true);
            }
            if (message.arg1 == 99 && h1.MODE_TRANS == fTSBaseVoiceSearchUI.R && x8.K0(fTSBaseVoiceSearchUI.U.g())) {
                if (w4.s(fTSBaseVoiceSearchUI.getContext())) {
                    u7.i(fTSBaseVoiceSearchUI.getContext(), fTSBaseVoiceSearchUI.getContext().getResources().getString(R.string.azu), R.raw.voice_to_short);
                    fTSBaseVoiceSearchUI.f129609o.setVisibility(8);
                } else {
                    u7.i(fTSBaseVoiceSearchUI.getContext(), fTSBaseVoiceSearchUI.getContext().getResources().getString(R.string.h8t), R.raw.voice_to_short);
                    fTSBaseVoiceSearchUI.f129609o.setVisibility(8);
                }
            }
        }
    }
}
