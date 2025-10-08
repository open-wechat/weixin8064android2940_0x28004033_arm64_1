package wt1;

import com.tencent.mm.autogen.events.EmojiFileCleanTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class p extends com.tencent.mm.sdk.event.n {
    public p() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        int i16 = ((EmojiFileCleanTaskEvent) iEvent).f51449g.f213813a;
        if (i16 == 0) {
            cu1.e eVarB = cu1.e.b();
            String strG = ru1.m.g();
            eVarB.f206116a = true;
            if (x8.K0(strG)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiFileCleanTaskManager", "filepath is empty.", null);
            } else {
                boolean z16 = System.currentTimeMillis() - ((Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EMOJI_CLEAN_TEMP_FILE_TASK_LONG, 0L)).longValue() >= 86400000;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiFileCleanTaskManager", "need clean emoji file:%B", Boolean.valueOf(z16));
                if (z16) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiFileCleanTaskManager", "startClean", null);
                    bo.e.b("EmojiFileCleanMgr", new cu1.d(eVarB, strG));
                }
            }
        } else if (i16 == 1) {
            cu1.e.b().f206116a = false;
        }
        return false;
    }
}
