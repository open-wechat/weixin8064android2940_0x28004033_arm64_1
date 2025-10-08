package com.tencent.mm.plugin.game.commlib.util;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public class j implements Runnable {
    public j(k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = m.f131014a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            for (l lVar : l.values()) {
                if (lVar != l.PERMANENT) {
                    String str2 = m.f131014a + lVar.name() + "/";
                    long j16 = lVar.f131013d;
                    m.a(new r6(str2), j16);
                    m.a(new r6(m.e(lVar)), j16);
                    m.a(new r6(m.b(lVar)), j16);
                    m.a(new r6(m.c(lVar)), j16);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.GameFileManager", e16, "", new Object[0]);
        }
        m2.j("MicroMsg.GameFileManager", "remove expire files cost time:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
