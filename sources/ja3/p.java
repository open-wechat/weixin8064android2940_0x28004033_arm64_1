package ja3;

import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class p extends b {

    /* renamed from: k */
    public iv0.r f278958k;

    /* renamed from: l */
    public com.tencent.mm.plugin.music.player.base.i f278959l;

    /* renamed from: m */
    public ba3.d f278960m;

    /* renamed from: n */
    public boolean f278961n;

    /* renamed from: o */
    public iv0.o f278962o;

    /* renamed from: p */
    public boolean f278963p;

    /* renamed from: q */
    public final ba3.c f278964q = new o(this);

    /* renamed from: r */
    public boolean f278965r = false;

    public static void w(p pVar, iv0.r rVar, int i16) {
        pVar.getClass();
        if (rVar == null) {
            m2.e("MicroMsg.Music.MusicPlayer", "currentMusic is null, don't idKeyReportMusicError", null);
            return;
        }
        m2.j("MicroMsg.Music.MusicPlayer", "idKeyReportMusicError, action:%d", Integer.valueOf(i16));
        com.tencent.mm.plugin.music.player.base.i iVar = pVar.f278959l;
        int i17 = (iVar == null || !(iVar instanceof j)) ? 0 : ((j) iVar).f278950n;
        ca3.h hVar = pVar.f278922d;
        if (hVar != null) {
            ((ha3.e) hVar).y(pVar.f278958k, i16, i17);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int a() {
        com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
        if (iVar != null) {
            return iVar.a();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void b() {
        this.f278965r = true;
        m2.j("MicroMsg.Music.MusicPlayer", "passivePause", null);
        try {
            com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
            if (iVar == null || !iVar.e()) {
                return;
            }
            this.f278959l.g();
            n(this.f278958k);
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MusicPlayer", e16, "passivePause", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean c(int i16) {
        int duration;
        int iX;
        m2.j("MicroMsg.Music.MusicPlayer", "seekToMusic pos:%d", Integer.valueOf(i16));
        try {
            duration = getDuration();
            iX = x();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MusicPlayer", e16, "seekTo", new Object[0]);
        }
        if (duration >= 0 && i16 <= duration) {
            int i17 = (int) ((iX / 100.0d) * duration);
            if (iX != 100 && i16 > i17) {
                i16 = i17 - 2000;
                m2.j("MicroMsg.Music.MusicPlayer", "on completed seekto, position is %d =", Integer.valueOf(i16));
            }
            com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
            if (iVar != null && i16 >= 0) {
                iVar.i(i16);
                p(this.f278958k);
                return true;
            }
            return false;
        }
        m2.e("MicroMsg.Music.MusicPlayer", "duration or position is illegal, stop", null);
        stopPlay();
        return false;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void d() {
        m2.j("MicroMsg.Music.MusicPlayer", "pauseAndAbandonFocus", null);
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
            if (!this.f278963p || (!this.f278961n && !this.f278919a)) {
                i16 = 0;
            }
            i16 = i16 != 0 ? 0 : 2;
        }
        m2.j("MicroMsg.Music.MusicPlayer", "get music status = %d", Integer.valueOf(i16));
        int iX = duration > 0 ? x() : 0;
        iv0.o oVar = this.f278962o;
        if (oVar != null) {
            oVar.f272599a = duration;
            oVar.f272600b = iA;
            oVar.f272601c = i16;
            oVar.f272602d = iX;
        } else {
            this.f278962o = new iv0.o(duration, iA, i16, iX);
        }
        this.f278962o.getClass();
        iv0.o oVar2 = this.f278962o;
        oVar2.f272603e = this.f278920b;
        return oVar2;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean g() {
        return this.f278963p;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int getDuration() {
        com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
        if (iVar != null) {
            return iVar.b();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean h() {
        return this.f278963p && this.f278965r;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean i() {
        com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
        if (iVar != null) {
            try {
                return iVar.e();
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void j(boolean z16) {
        v(z16);
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void pause() {
        this.f278965r = false;
        m2.j("MicroMsg.Music.MusicPlayer", "pause", null);
        try {
            com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
            if (iVar == null || !iVar.e()) {
                return;
            }
            this.f278959l.g();
            this.f278961n = true;
            n(this.f278958k);
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MusicPlayer", e16, "pause", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void resume() {
        v(true);
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void stopPlay() {
        m2.j("MicroMsg.Music.MusicPlayer", "stopPlay", null);
        com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
        if (iVar != null && (iVar instanceof j)) {
            String strC = iVar.c();
            ca3.h hVar = this.f278922d;
            if (hVar != null) {
                iv0.r rVar = this.f278958k;
                ha3.b bVar = ((ha3.e) hVar).f260262c;
                bVar.getClass();
                if (TextUtils.isEmpty(strC) && bVar.f260254j != null) {
                    strC = bVar.a();
                }
                m2.j("MicroMsg.Music.MusicPlayerReportImpl", "idKeyReportMusicMimeType mineType:%s, hasStatForMimeType:%b", strC, Boolean.valueOf(bVar.f260253i));
                if (!TextUtils.isEmpty(strC) && !bVar.f260253i) {
                    m2.j("MicroMsg.Music.MusicPlayerReportImpl", "idKeyReportMusicMimeType OK", null);
                    bVar.f260253i = true;
                    IDKey iDKey = new IDKey();
                    iDKey.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
                    iDKey.SetKey(MimeTypes.AUDIO_AMR_NB.equalsIgnoreCase(strC) ? 70 : MimeTypes.AUDIO_AMR_WB.equalsIgnoreCase(strC) ? 71 : (MimeTypes.AUDIO_MPEG.equalsIgnoreCase(strC) || strC.equalsIgnoreCase("audio/mp3")) ? 72 : ("audio/mp4a-latm".equalsIgnoreCase(strC) || strC.startsWith(MimeTypes.AUDIO_MP4)) ? 73 : "audio/qcelp".equalsIgnoreCase(strC) ? 74 : MimeTypes.AUDIO_VORBIS.equalsIgnoreCase(strC) ? 75 : MimeTypes.AUDIO_OPUS.equalsIgnoreCase(strC) ? 76 : MimeTypes.AUDIO_ALAW.equalsIgnoreCase(strC) ? 77 : MimeTypes.AUDIO_MLAW.equalsIgnoreCase(strC) ? 78 : MimeTypes.AUDIO_RAW.equalsIgnoreCase(strC) ? 79 : MimeTypes.AUDIO_FLAC.equalsIgnoreCase(strC) ? 80 : MimeTypes.AUDIO_MSGSM.equalsIgnoreCase(strC) ? 81 : MimeTypes.AUDIO_AC3.equalsIgnoreCase(strC) ? 82 : MimeTypes.AUDIO_E_AC3.equalsIgnoreCase(strC) ? 83 : "audio/x-ms-wma".equalsIgnoreCase(strC) ? 84 : "audio/x-wav".equalsIgnoreCase(strC) ? 85 : ("audio/x-ape".equalsIgnoreCase(strC) || "application/x-ape".equalsIgnoreCase(strC)) ? 86 : 87);
                    iDKey.SetValue(1L);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(iDKey);
                    g0 g0Var = g0.INSTANCE;
                    g0Var.j(arrayList, true, false);
                    if (rVar != null) {
                        g0Var.c(14486, 0, Integer.valueOf(rVar.f272607d), Integer.valueOf(ha3.a.a(strC)), strC);
                    }
                }
            }
        }
        try {
            ba3.d dVar = this.f278960m;
            if (dVar != null) {
                dVar.f13919m = true;
                this.f278960m = null;
            }
            com.tencent.mm.plugin.music.player.base.i iVar2 = this.f278959l;
            if (iVar2 != null) {
                iVar2.k();
                this.f278959l = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MusicPlayer", e16, "stopPlay", new Object[0]);
        }
        ca3.e eVar = this.f278923e;
        if (eVar != null) {
            eVar.a();
        }
        this.f278963p = false;
        this.f278965r = false;
    }

    public final void v(boolean z16) {
        try {
            com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
            if (iVar == null || iVar.e()) {
                m2.j("MicroMsg.Music.MusicPlayer", "music is playing", null);
            } else {
                m2.j("MicroMsg.Music.MusicPlayer", "resume requestFocus:%b", Boolean.valueOf(z16));
                if (z16 && t(this.f278958k) && !s()) {
                    m2.e("MicroMsg.Music.MusicPlayer", "request focus error", null);
                } else {
                    this.f278959l.h();
                    o(this.f278958k);
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MusicPlayer", e16, "resume", new Object[0]);
        }
    }

    public int x() {
        long j16;
        int i16;
        ba3.d dVar = this.f278960m;
        if (dVar == null) {
            return 0;
        }
        boolean z16 = dVar.f13918i;
        ba3.a aVar = dVar.f13915f;
        if (z16) {
            long j17 = aVar.f13909f;
            long j18 = aVar.f13907d;
            if (j17 != 0) {
                j16 = (j18 * 100) / j17;
                i16 = (int) j16;
            }
            i16 = 0;
        } else {
            long j19 = aVar.f13905b;
            long j26 = aVar.f13904a;
            if (j19 != 0) {
                j16 = (j26 * 100) / j19;
                i16 = (int) j16;
            }
            i16 = 0;
        }
        if (i16 >= 1) {
            return i16;
        }
        return 0;
    }

    public final void y(iv0.r rVar, boolean z16) {
        if (this.f278959l == null) {
            if (z16 || !eo.h.b(15)) {
                m2.j("MicroMsg.Music.MusicPlayer", "use MMMediaPlayer", null);
                this.f278959l = new h();
            } else {
                m2.j("MicroMsg.Music.MusicPlayer", "use MMPlayer", null);
                this.f278959l = new j();
            }
            com.tencent.mm.plugin.music.player.base.i iVar = this.f278959l;
            iVar.f141846b = rVar;
            iVar.f141845a = new l(this);
        }
    }

    public void z() {
        this.f278922d = (ca3.h) ka3.b.c(ca3.h.class);
        this.f278923e = ca3.t.l();
    }
}
