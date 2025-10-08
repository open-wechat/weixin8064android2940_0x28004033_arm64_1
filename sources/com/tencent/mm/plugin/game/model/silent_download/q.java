package com.tencent.mm.plugin.game.model.silent_download;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import gx.v1;
import rg0.j1;

/* loaded from: classes9.dex */
public class q implements Runnable {
    public q(r rVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (s.class) {
            if (j1.a() && !rg0.m.s()) {
                int i16 = w4.i(a3.f181960a);
                if (i16 == s.f132024f) {
                    return;
                }
                s.f132024f = i16;
                if (i16 == 0) {
                    m2.j("MicroMsg.GameSilentDownloadListener", "netStateChange, netState = %s, checkDownload", Integer.valueOf(i16));
                    vu2.c.b().a("game_silent_download", new x(b0.f132011a, false));
                } else {
                    m2.j("MicroMsg.GameSilentDownloadListener", "netStateChange, netState = %s, pauseDownload", Integer.valueOf(i16));
                    b0.f132011a.c();
                }
                ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
                r0.i().u();
                return;
            }
            m2.e("MicroMsg.GameSilentDownloadListener", "acc has not ready", null);
        }
    }
}
