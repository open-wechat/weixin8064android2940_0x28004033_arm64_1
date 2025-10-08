package com.tencent.mm.plugin.game.model.silent_download;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f132032d;

    /* renamed from: e */
    public final /* synthetic */ c0 f132033e;

    public w(c0 c0Var, long j16) {
        this.f132033e = c0Var;
        this.f132032d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.GameSilentDownloader", "gamelog.download, scheduleDownload, delay timer: %d", Long.valueOf(this.f132032d));
        this.f132033e.b(false);
    }
}
