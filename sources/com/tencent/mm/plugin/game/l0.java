package com.tencent.mm.plugin.game;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class l0 implements d4 {
    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        mu2.b bVar = mu2.b.f307118d;
        ku2.d dVar = mu2.b.f307119e;
        synchronized (dVar) {
            m2.j("GameChatRoom.GetMyChatRoomKeepAliveService", "pauseKeepAlive", null);
            dVar.f294157h = true;
            dVar.f294158i = false;
            if (dVar.f294155f != null) {
                rg0.j1.d().d(dVar.f294155f);
            }
        }
        return true;
    }
}
