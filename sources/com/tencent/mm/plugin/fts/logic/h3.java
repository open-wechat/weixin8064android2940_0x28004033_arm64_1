package com.tencent.mm.plugin.fts.logic;

import com.tencent.tav.coremedia.TimeUtil;
import nt0.t7;

@cv4.b
/* loaded from: classes7.dex */
public class h3 extends bv4.w implements t7 {
    public void aa() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSDeleteMsgLogic", "start to delete all msg", null);
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).f129183d.b(-131072, new e3(this, null));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSDeleteMsgLogic", "syncDeleteAllMsg post task to fts task daemon", null);
    }

    public void da(String str, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSDeleteMsgLogic", "start to delete fts talker msg %s %s", str, qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, j16 / 1000));
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        try {
            com.tencent.mm.plugin.fts.o oVar = ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).f129185f;
            if (oVar != null) {
                oVar.h(str, j16);
            } else {
                ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).f129183d.b(65536, new g3(this, str, j16));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSDeleteMsgLogic", "syncDeleteTalkerMsg post task to fts task daemon %s %s", str, Long.valueOf(j16));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTSDeleteMsgLogic", e16, "syncDeleteTalkerMsg", new Object[0]);
        }
    }
}
