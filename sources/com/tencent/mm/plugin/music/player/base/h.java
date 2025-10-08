package com.tencent.mm.plugin.music.player.base;

import ca3.t;
import com.tencent.mm.sdk.platformtools.m2;
import iv0.r;
import ja3.p;

/* loaded from: classes9.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f141843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f141844e;

    public h(i iVar, boolean z16) {
        this.f141844e = iVar;
        this.f141843d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f141843d;
        m2.j("MicroMsg.Music.BasePlayer", "onStop, isComplete:%b", Boolean.valueOf(z16));
        i iVar = this.f141844e;
        n nVar = iVar.f141845a;
        r rVar = iVar.f141846b;
        ja3.l lVar = (ja3.l) nVar;
        lVar.getClass();
        m2.j("MicroMsg.Music.MusicPlayer", "setEvents, onStop", null);
        r rVarJ = t.g().j();
        if (rVarJ == null) {
            return;
        }
        boolean zA = rVarJ.a(rVar);
        p pVar = lVar.f278954b;
        if (zA) {
            pVar.stopPlay();
        }
        pVar.r(pVar.f278958k);
        if (z16) {
            pVar.l(pVar.f278958k);
        }
    }
}
