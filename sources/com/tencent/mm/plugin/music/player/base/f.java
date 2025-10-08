package com.tencent.mm.plugin.music.player.base;

import com.tencent.mm.sdk.platformtools.m2;
import iv0.r;

/* loaded from: classes9.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f141841d;

    public f(i iVar) {
        this.f141841d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f141841d;
        m2.j("MicroMsg.Music.BasePlayer", "onStart %b", Boolean.valueOf(iVar.e()));
        n nVar = iVar.f141845a;
        r rVar = iVar.f141846b;
        ja3.l lVar = (ja3.l) nVar;
        lVar.getClass();
        m2.j("MicroMsg.Music.MusicPlayer", "setEvents, onStart", null);
        lVar.f278954b.q(rVar);
    }
}
