package com.tencent.mm.plugin.music.player.base;

import ca3.t;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import iv0.r;
import ja3.p;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f141839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f141840e;

    public e(i iVar, boolean z16) {
        this.f141840e = iVar;
        this.f141839d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f141839d;
        m2.j("MicroMsg.Music.BasePlayer", "onError, needRetry:%b", Boolean.valueOf(z16));
        i iVar = this.f141840e;
        n nVar = iVar.f141845a;
        r rVar = iVar.f141846b;
        ja3.l lVar = (ja3.l) nVar;
        lVar.getClass();
        r rVarJ = t.g().j();
        if (rVarJ == null) {
            return;
        }
        m2.j("MicroMsg.Music.MusicPlayer", "onError, needRetry:%b", Boolean.valueOf(z16));
        p pVar = lVar.f278954b;
        if (z16) {
            p.w(pVar, rVar, 20);
        } else {
            p.w(pVar, rVar, 21);
        }
        if (!rVarJ.a(rVar)) {
            m2.j("MicroMsg.Music.MusicPlayer", "send stop event", null);
            pVar.r(pVar.f278958k);
            return;
        }
        m2.j("MicroMsg.Music.MusicPlayer", "stop", null);
        pVar.stopPlay();
        if (!z16) {
            x3.h(new ja3.k(lVar));
            pVar.r(pVar.f278958k);
            return;
        }
        m2.j("MicroMsg.Music.MusicPlayer", "retry system media player again", null);
        pVar.y(rVarJ, true);
        ba3.d dVar = new ba3.d(rVar, y93.e.b(rVar.f272608e));
        pVar.f278960m = dVar;
        dVar.f13923q = pVar.f278964q;
        if (dVar.f13919m) {
            dVar.f13919m = false;
            ot4.d.b(dVar, "music_download_thread");
        }
        ca3.h hVar = pVar.f278922d;
        if (hVar != null) {
            ((ha3.e) hVar).f260262c.f260254j = pVar.f278960m;
        }
    }
}
