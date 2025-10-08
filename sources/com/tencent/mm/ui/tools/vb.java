package com.tencent.mm.ui.tools;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes7.dex */
public final class vb extends zh1.d0 {
    @Override // zh1.d0, zh1.c0
    public void M(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void M0(BallInfo ballInfo) {
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", "onFloatBallInfoClicked, ballInfo:" + ballInfo, null);
        if (ballInfo != null) {
            wb wbVar = wb.f197498a;
            int i16 = ballInfo.f87634d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", "open ball page type: " + i16, null);
            if (i16 != 6 && i16 != 8 && i16 != 9) {
                switch (i16) {
                    case 17:
                    case 18:
                    case 19:
                        break;
                    default:
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", "need stop set to false for other float ball", null);
                        wbVar.b(false);
                        break;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", "need stop set to true for voice/video ball", null);
            wbVar.b(true);
        }
    }

    @Override // zh1.d0, zh1.c0
    public void w0(BallInfo ballInfo) {
    }
}
