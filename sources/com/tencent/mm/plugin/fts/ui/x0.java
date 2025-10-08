package com.tencent.mm.plugin.fts.ui;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class x0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSBaseVoiceSearchUI f129998a;

    public x0(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
        this.f129998a = fTSBaseVoiceSearchUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 1) {
            FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI = this.f129998a;
            if (x8.K0(fTSBaseVoiceSearchUI.f129623y0)) {
                return;
            }
            fTSBaseVoiceSearchUI.f7();
        }
    }
}
