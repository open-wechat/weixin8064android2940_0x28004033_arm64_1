package com.tencent.mm.plugin.voiceprint.ui;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x5;

/* loaded from: classes13.dex */
public class d implements x5 {
    public d(e eVar) {
    }

    @Override // com.tencent.mm.sdk.platformtools.x5
    public void onCompletion() {
        m2.j("MicroMsg.BaseVoicePrintUI", "play press sound end", null);
    }
}
