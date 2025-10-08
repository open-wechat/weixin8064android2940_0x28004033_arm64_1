package com.tencent.mm.plugin.fts.ui;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class s0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FTSBaseUI f129846a;

    public s0(FTSBaseUI fTSBaseUI) {
        this.f129846a = fTSBaseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (message.what == 1) {
            FTSBaseUI fTSBaseUI = this.f129846a;
            if (x8.K0(fTSBaseUI.f129597n)) {
                return;
            }
            fTSBaseUI.U6();
        }
    }
}
