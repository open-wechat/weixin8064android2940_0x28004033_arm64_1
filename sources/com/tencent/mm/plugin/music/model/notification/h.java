package com.tencent.mm.plugin.music.model.notification;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMMusicPlayerService f141833d;

    public h(MMMusicPlayerService mMMusicPlayerService) {
        this.f141833d = mMMusicPlayerService;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Music.MMMusicPlayerService", "quit", null);
        MMMusicPlayerService mMMusicPlayerService = this.f141833d;
        x3.l(mMMusicPlayerService.f141815e);
        mMMusicPlayerService.stopSelf();
    }
}
