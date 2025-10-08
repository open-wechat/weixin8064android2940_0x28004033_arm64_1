package ja3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.TPPlayer;

/* loaded from: classes9.dex */
public class u extends b {

    /* renamed from: k */
    public iv0.o f278986k;

    /* renamed from: l */
    public TPPlayer f278987l;

    /* renamed from: m */
    public iv0.r f278988m;

    /* renamed from: n */
    public boolean f278989n;

    /* renamed from: o */
    public boolean f278990o;

    /* renamed from: p */
    public boolean f278991p = false;

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int a() {
        TPPlayer tPPlayer = this.f278987l;
        if (tPPlayer != null) {
            return (int) tPPlayer.getCurrentPositionMs();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void b() {
        this.f278991p = true;
        m2.j("MicroMsg.Music.TPMusicPlayer", "passivePause", null);
        try {
            if (this.f278987l == null || !w()) {
                return;
            }
            this.f278987l.pause();
            n(this.f278988m);
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.TPMusicPlayer", e16, "passivePause", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean c(int i16) {
        int duration;
        m2.j("MicroMsg.Music.TPMusicPlayer", "seekToMusic pos:%d", Integer.valueOf(i16));
        try {
            duration = getDuration();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.TPMusicPlayer", e16, "seekTo", new Object[0]);
        }
        if (duration >= 0 && i16 <= duration) {
            TPPlayer tPPlayer = this.f278987l;
            if (tPPlayer != null && i16 >= 0) {
                tPPlayer.seekTo(i16);
                p(this.f278988m);
                return true;
            }
            return false;
        }
        m2.e("MicroMsg.Music.TPMusicPlayer", "duration or position is illegal, stop", null);
        stopPlay();
        return false;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void d() {
        m2.j("MicroMsg.Music.TPMusicPlayer", "pauseAndAbandonFocus", null);
        pause();
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean e() {
        return false;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public iv0.o f() {
        int duration = getDuration();
        int iA = a();
        int i16 = 1;
        if (!i()) {
            if (!this.f278989n || (!this.f278990o && !this.f278919a)) {
                i16 = 0;
            }
            i16 = i16 != 0 ? 0 : 2;
        }
        m2.j("MicroMsg.Music.TPMusicPlayer", "get music status = %d", Integer.valueOf(i16));
        iv0.o oVar = this.f278986k;
        if (oVar != null) {
            oVar.f272599a = duration;
            oVar.f272600b = iA;
            oVar.f272601c = i16;
            oVar.f272602d = 0;
        } else {
            this.f278986k = new iv0.o(duration, iA, i16, 0);
        }
        this.f278986k.getClass();
        iv0.o oVar2 = this.f278986k;
        oVar2.f272603e = this.f278920b;
        return oVar2;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean g() {
        return this.f278989n;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int getDuration() {
        TPPlayer tPPlayer = this.f278987l;
        if (tPPlayer != null) {
            return (int) tPPlayer.getDurationMs();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean h() {
        return this.f278989n && this.f278991p;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean i() {
        if (this.f278987l != null) {
            try {
                return w();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void j(boolean z16) {
        try {
            if (this.f278987l == null || w()) {
                m2.j("MicroMsg.Music.TPMusicPlayer", "music is playing", null);
            } else {
                m2.j("MicroMsg.Music.TPMusicPlayer", "resume requestFocus:%b", Boolean.valueOf(z16));
                if (z16 && t(this.f278988m) && !s()) {
                    m2.e("MicroMsg.Music.TPMusicPlayer", "request focus error", null);
                } else {
                    this.f278987l.start();
                    o(this.f278988m);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.TPMusicPlayer", e16, "resume", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void pause() {
        this.f278991p = false;
        m2.j("MicroMsg.Music.TPMusicPlayer", "pause", null);
        try {
            if (this.f278987l == null || !w()) {
                return;
            }
            this.f278987l.pause();
            this.f278990o = true;
            n(this.f278988m);
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.TPMusicPlayer", e16, "pause", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void resume() {
        j(true);
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void stopPlay() {
        m2.j("MicroMsg.Music.TPMusicPlayer", "stopPlay", null);
        try {
            TPPlayer tPPlayer = this.f278987l;
            if (tPPlayer != null) {
                tPPlayer.stop();
                this.f278987l = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.TPMusicPlayer", e16, "stopPlay", new Object[0]);
        }
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.a();
        }
        this.f278989n = false;
        this.f278991p = false;
    }

    public void v() {
        this.f278922d = (ca3.h) ka3.b.c(ca3.h.class);
        this.f278923e = ca3.t.l();
    }

    public final boolean w() {
        return this.f278987l.getCurrentState() == 5;
    }
}
