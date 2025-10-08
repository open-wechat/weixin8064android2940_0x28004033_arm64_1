package com.tencent.mm.plugin.game.model.silent_download;

import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.GameSilentDownloadNotifyEvent;
import rg0.j1;

/* loaded from: classes9.dex */
public class o extends k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            GameSilentDownloadNotifyEvent gameSilentDownloadNotifyEvent = new GameSilentDownloadNotifyEvent();
            gameSilentDownloadNotifyEvent.f51716g.f214572a = 1;
            gameSilentDownloadNotifyEvent.e();
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            GameSilentDownloadNotifyEvent gameSilentDownloadNotifyEvent = new GameSilentDownloadNotifyEvent();
            gameSilentDownloadNotifyEvent.f51716g.f214572a = 2;
            gameSilentDownloadNotifyEvent.e();
        }
    }
}
