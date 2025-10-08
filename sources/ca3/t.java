package ca3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.thumbplayer.tplayer.TPPlayer;
import da3.o2;

/* loaded from: classes9.dex */
public class t extends q {

    /* renamed from: g */
    public static t f21326g;

    /* renamed from: e */
    public e f21327e;

    /* renamed from: f */
    public pa3.b f21328f;

    public t(e eVar) {
        this.f21327e = eVar;
    }

    public static t g() {
        t tVar = f21326g;
        if (tVar == null) {
            throw new NullPointerException("must init MusicPlayerManager with your impl logic first!!!");
        }
        if (tVar.f21327e == null) {
            tVar.f21327e = new r();
        }
        ((o2) ((u93.e) n0.c(u93.e.class))).requireAccountInitialized();
        return f21326g;
    }

    public static pa3.b k() {
        if (g().f21328f == null) {
            g().f21328f = new pa3.b();
        }
        return g().f21328f;
    }

    public static e l() {
        return g().f21327e;
    }

    @Override // ca3.q
    public com.tencent.mm.plugin.music.player.base.l a() {
        iv0.r rVarJ = j();
        return pa3.d.a(rVarJ) ? this.f21324c : (rVarJ == null || !pa3.d.b(rVarJ.f272607d)) ? this.f21322a : this.f21323b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(iv0.r r15) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ca3.t.h(iv0.r):void");
    }

    public void i() {
        o();
        m2.j("MicroMsg.Music.MusicPlayerManager", "release", null);
        m2.j("MicroMsg.Music.MusicBasePlayEngine", "release", null);
        ja3.t tVar = this.f21323b;
        if (tVar != null) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "release", null);
            CommonPlayer commonPlayer = tVar.f278971l;
            if (commonPlayer != null) {
                commonPlayer.release();
                tVar.f278971l = null;
            }
            synchronized (tVar.f278927i) {
                l5 l5Var = tVar.f278927i[0];
                if (l5Var != null) {
                    ((p5) n0.c(p5.class)).ga(l5Var);
                    tVar.f278927i[0] = null;
                }
            }
        }
        ja3.u uVar = this.f21324c;
        if (uVar != null) {
            try {
                TPPlayer tPPlayer = uVar.f278987l;
                if (tPPlayer != null) {
                    tPPlayer.release();
                    uVar.f278987l = null;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.TPMusicPlayer", e16, "release", new Object[0]);
            }
        }
        x3.l(this.f21325d);
        this.f21327e.release();
        this.f21328f = null;
    }

    public iv0.r j() {
        return this.f21327e.p();
    }

    public void m(boolean z16) {
        ja3.p pVar = this.f21322a;
        if (pVar.i()) {
            pVar.f278921c = z16;
        }
        ja3.t tVar = this.f21323b;
        if (tVar.i()) {
            tVar.f278921c = z16;
        }
        ja3.u uVar = this.f21324c;
        if (uVar.i()) {
            uVar.f278921c = z16;
        }
    }

    public void n(iv0.r rVar) {
        if (rVar != null) {
            m2.j("MicroMsg.Music.MusicPlayerManager", "MusicType %d", Integer.valueOf(rVar.f272607d));
        }
        m2.j("MicroMsg.Music.MusicPlayerManager", "startPlayNewMusic", null);
        h(this.f21327e.l(rVar));
    }

    public void o() {
        this.f21322a.stopPlay();
        ja3.t tVar = this.f21323b;
        if (tVar != null) {
            tVar.stopPlay();
        }
        ja3.u uVar = this.f21324c;
        if (uVar != null) {
            uVar.stopPlay();
        }
        x3.l(this.f21325d);
    }

    public void p(int i16) {
        m2.j("MicroMsg.Music.MusicBasePlayEngine", "stopMusicDelayIfPaused, delay_ms:%d", Integer.valueOf(i16));
        Runnable runnable = this.f21325d;
        x3.l(runnable);
        x3.i(runnable, i16);
    }
}
