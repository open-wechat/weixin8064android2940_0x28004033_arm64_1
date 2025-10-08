package com.tencent.mm.plugin.game.model;

import vv2.a5;

/* loaded from: classes5.dex */
public class j1 implements com.tencent.mm.ipcinvoker.wx_extension.v {
    public j1(i1 i1Var) {
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        long j16;
        com.tencent.mm.protobuf.f fVar;
        if (i16 == 0 && i17 == 0 && (fVar = oVar.f66621b.f66604a) != null) {
            a5 a5Var = (a5) fVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageService", "ReportInactiveUser success time: %d", Long.valueOf(a5Var.f386278d));
            j16 = a5Var.f386278d;
            if (j16 <= 10 || j16 >= 864000) {
            }
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_EMPTY_REPORT_MIN_DURATION_SEC_LONG, Long.valueOf(j16));
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameMessageService", "ReportInactiveUser cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
        j16 = 86400;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_EMPTY_REPORT_MIN_DURATION_SEC_LONG, Long.valueOf(j16));
    }
}
