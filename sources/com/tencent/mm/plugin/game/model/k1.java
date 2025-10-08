package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import vv2.p4;

/* loaded from: classes5.dex */
public class k1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ l1 f131917a;

    public k1(l1 l1Var) {
        this.f131917a = l1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        long j16;
        com.tencent.mm.protobuf.f fVar;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            p4 p4Var = (p4) fVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageService", "PullUserMessageResponse success NextReportSeconds: %d", Long.valueOf(p4Var.f386679d));
            j16 = p4Var.f386679d;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageService", "PullUserMessageRequest cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
            j16 = 0;
        }
        if (x8.K0(this.f131917a.f131923d)) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_PULL_MSG_MIN_DURATION_SEC_LONG, Long.valueOf(j16));
        }
    }
}
