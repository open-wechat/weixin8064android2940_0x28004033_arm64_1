package com.tencent.mm.plugin.music.model.notification;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes9.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f141816d;

    public a(e eVar) {
        this.f141816d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Music.MMMusicNotification", "close", null);
        e eVar = this.f141816d;
        x3.l(eVar.f141827f);
        eVar.f141824c.stopForeground(true);
        eVar.f141823b = null;
    }
}
