package com.tencent.mm.plugin.fts.ui;

/* loaded from: classes9.dex */
public class z0 implements com.tencent.xweb.e1 {
    public z0(FTSBaseVoiceSearchUI fTSBaseVoiceSearchUI) {
    }

    @Override // com.tencent.xweb.e1
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "onCoreInitFinished", null);
    }

    @Override // com.tencent.xweb.e1
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSBaseVoiceSearchUI", "onCoreInitFailed", null);
    }
}
