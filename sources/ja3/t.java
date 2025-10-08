package ja3;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.qqmusic.mediaplayer.PlayerListenerCallback;
import dl.ik;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class t extends b {

    /* renamed from: k */
    public iv0.r f278970k;

    /* renamed from: l */
    public CommonPlayer f278971l;

    /* renamed from: m */
    public iv0.o f278972m;

    /* renamed from: n */
    public boolean f278973n;

    /* renamed from: o */
    public s f278974o;

    /* renamed from: p */
    public na3.b f278975p;

    /* renamed from: r */
    public String f278977r;

    /* renamed from: q */
    public String f278976q = "";

    /* renamed from: s */
    public int f278978s = 0;

    /* renamed from: t */
    public int f278979t = 0;

    /* renamed from: u */
    public long f278980u = 0;

    /* renamed from: v */
    public AudioFormat.AudioType f278981v = AudioFormat.AudioType.UNSUPPORT;

    /* renamed from: w */
    public boolean f278982w = false;

    /* renamed from: x */
    public String f278983x = "";

    /* renamed from: y */
    public boolean f278984y = false;

    /* renamed from: z */
    public final PlayerListenerCallback f278985z = new r(this);

    public t() {
        com.tencent.mm.plugin.music.player.base.d.b();
    }

    public static void x(t tVar) {
        AudioFormat.AudioType audioType = tVar.f278981v;
        if (audioType == null) {
            return;
        }
        m2.j("MicroMsg.Music.QQMusicPlayer", "idKeyReportMusicMimeType audioType:%d, isStatMineType:%b", Integer.valueOf(audioType.getValue()), Boolean.valueOf(tVar.f278982w));
        if (tVar.f278982w) {
            return;
        }
        m2.j("MicroMsg.Music.QQMusicPlayer", "idKeyReportMusicMimeType OK", null);
        tVar.f278982w = true;
        ca3.h hVar = tVar.f278922d;
        if (hVar != null) {
            iv0.r rVar = tVar.f278970k;
            int value = tVar.f278981v.getValue();
            ((ha3.e) hVar).f260260a.getClass();
            IDKey iDKey = new IDKey();
            iDKey.SetID(com.tencent.mm.plugin.appbrand.jsapi.lab.h.CTRL_INDEX);
            iDKey.SetKey(value == 2 ? 92 : value == 3 ? 93 : value == 4 ? 94 : value == 5 ? 95 : value == 6 ? 96 : value == 7 ? 97 : value == 8 ? 98 : value == 9 ? 99 : 100);
            iDKey.SetValue(1L);
            ArrayList arrayList = new ArrayList();
            arrayList.add(iDKey);
            g0 g0Var = g0.INSTANCE;
            g0Var.j(arrayList, true, false);
            String strC = y93.h.c(rVar.Q);
            m2.j("MicroMsg.Music.QQMusicPlayerReportImpl", "mineTypeStr:%s", strC);
            if (TextUtils.isEmpty(strC)) {
                m2.e("MicroMsg.Music.QQMusicPlayerReportImpl", "music is null or mineTypeStr is empty", null);
            } else {
                g0Var.c(14486, 1, Integer.valueOf(rVar.f272607d), Integer.valueOf(ha3.a.a(strC)), strC);
            }
        }
    }

    public final boolean A(iv0.r rVar) {
        return rVar != null && rVar.a(ca3.t.g().j());
    }

    public void B(float f16) {
        CommonPlayer commonPlayer = this.f278971l;
        if (commonPlayer == null) {
            return;
        }
        if (f16 < 0.5f || f16 > 2.0f) {
            commonPlayer.setSpeed(1.0f);
        } else {
            m2.j("MicroMsg.Music.QQMusicPlayer", "set speed :%f", Float.valueOf(f16));
            this.f278971l.setSpeed(f16);
        }
    }

    public final void C() {
        if (this.f278971l != null) {
            this.f278924f = a();
            this.f278926h += SystemClock.elapsedRealtime() - this.f278925g;
            long duration = getDuration();
            ca3.h hVar = this.f278922d;
            if (hVar != null) {
                iv0.r rVar = this.f278970k;
                long j16 = this.f278924f;
                long j17 = this.f278926h;
                ha3.e eVar = (ha3.e) hVar;
                if (rVar != null) {
                    m2.j("MicroMsg.Music.MusicWechatReportService", "scene:%d, endPosition:%d, totalPlayTime:%d, duration:%d", Integer.valueOf(rVar.f272607d), Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(duration));
                    if (rVar.f272607d == 10) {
                        eVar.A(rVar, j16, j17, duration);
                    }
                }
            }
        }
    }

    public final boolean D() {
        return ca3.t.g().j() == null;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int a() {
        CommonPlayer commonPlayer = this.f278971l;
        if (commonPlayer != null) {
            return (int) commonPlayer.getCurrentPosition();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void b() {
        this.f278984y = true;
        m2.j("MicroMsg.Music.QQMusicPlayer", "passivePause", null);
        if (this.f278971l == null || !i()) {
            return;
        }
        try {
            this.f278971l.pause();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.QQMusicPlayer", e16, "passivePause", new Object[0]);
            m(this.f278970k, 503);
            y(this.f278970k, 503);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean c(int i16) {
        int duration = getDuration();
        m2.j("MicroMsg.Music.QQMusicPlayer", "seekToMusic pos:%d, duration:%d", Integer.valueOf(i16), Integer.valueOf(duration));
        if (duration < 0 || i16 > duration) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "position is invalid, position:%d, duration:%d", Integer.valueOf(i16), Integer.valueOf(duration));
            stopPlay();
            return false;
        }
        if (this.f278971l != null) {
            iv0.r rVar = this.f278970k;
            m2.j("MicroMsg.Music.BaseMusicPlayer", "onSeekingEvent", null);
            this.f278920b = "seeking";
            MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
            ik ikVar = musicPlayerEvent.f51857g;
            ikVar.f213155a = 12;
            ikVar.f213156b = rVar;
            ikVar.f213159e = "seeking";
            ikVar.f213158d = getDuration();
            ikVar.f213160f = true;
            musicPlayerEvent.b(Looper.getMainLooper());
            ca3.e eVar = this.f278923e;
            if (eVar != null) {
                eVar.n(rVar);
            }
            this.f278971l.seekTo(i16);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void d() {
        m2.j("MicroMsg.Music.QQMusicPlayer", "pauseAndAbandonFocus", null);
        pause();
        w();
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean e() {
        return true;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public iv0.o f() {
        int duration = getDuration();
        int iA = a();
        boolean zI = i();
        CommonPlayer commonPlayer = this.f278971l;
        int bufferedPercentage = commonPlayer != null ? commonPlayer.getBufferedPercentage() : 0;
        if (bufferedPercentage < 0 || bufferedPercentage > 100) {
            bufferedPercentage = 0;
        }
        int i16 = bufferedPercentage >= 0 ? bufferedPercentage : 0;
        iv0.o oVar = this.f278972m;
        if (oVar != null) {
            oVar.f272599a = duration;
            oVar.f272600b = iA;
            oVar.f272601c = zI ? 1 : 0;
            oVar.f272602d = i16;
        } else {
            this.f278972m = new iv0.o(duration, iA, zI ? 1 : 0, i16);
        }
        this.f278972m.getClass();
        iv0.o oVar2 = this.f278972m;
        oVar2.f272603e = this.f278920b;
        return oVar2;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean g() {
        if (!this.f278973n) {
            return false;
        }
        CommonPlayer commonPlayer = this.f278971l;
        return !(commonPlayer != null && commonPlayer.getPlayerState() == 3);
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int getDuration() {
        CommonPlayer commonPlayer = this.f278971l;
        if (commonPlayer != null) {
            return commonPlayer.getDuration();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean h() {
        return this.f278973n && this.f278984y;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean i() {
        CommonPlayer commonPlayer = this.f278971l;
        return commonPlayer != null && commonPlayer.getPlayerState() == 4;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void j(boolean z16) {
        v(z16);
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void pause() {
        this.f278984y = false;
        m2.j("MicroMsg.Music.QQMusicPlayer", "pause", null);
        if (this.f278971l == null || !i()) {
            return;
        }
        try {
            this.f278971l.pause();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.QQMusicPlayer", e16, "pause", new Object[0]);
            m(this.f278970k, 503);
            y(this.f278970k, 503);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void resume() {
        v(true);
    }

    @Override // ja3.b
    public boolean s() {
        if (t(this.f278970k)) {
            return super.s();
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void stopPlay() {
        m2.j("MicroMsg.Music.QQMusicPlayer", "stopPlay", null);
        try {
            C();
            CommonPlayer commonPlayer = this.f278971l;
            if (commonPlayer != null) {
                commonPlayer.stop();
            }
            s sVar = this.f278974o;
            if (sVar != null) {
                sVar.f278968d = true;
                this.f278974o = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.QQMusicPlayer", e16, "stopPlay", new Object[0]);
            m(this.f278970k, 504);
            y(this.f278970k, 504);
        }
        w();
        this.f278973n = false;
        this.f278984y = false;
    }

    public final void v(boolean z16) {
        this.f278978s = 0;
        CommonPlayer commonPlayer = this.f278971l;
        boolean z17 = commonPlayer != null && commonPlayer.getPlayerState() == 3;
        boolean zI = i();
        Boolean boolValueOf = Boolean.valueOf(z17);
        Boolean boolValueOf2 = Boolean.valueOf(zI);
        CommonPlayer commonPlayer2 = this.f278971l;
        Boolean boolValueOf3 = Boolean.valueOf(commonPlayer2 != null && commonPlayer2.getPlayerState() == 5);
        CommonPlayer commonPlayer3 = this.f278971l;
        m2.j("MicroMsg.Music.QQMusicPlayer", "resume, isPreparing:%b, isPlayingMusic:%b, paused:%b, isPrepared:%b", boolValueOf, boolValueOf2, boolValueOf3, Boolean.valueOf(commonPlayer3 != null && commonPlayer3.getPlayerState() == 2));
        CommonPlayer commonPlayer4 = this.f278971l;
        if (commonPlayer4 != null) {
            if (!(commonPlayer4 != null && commonPlayer4.getPlayerState() == 5)) {
                CommonPlayer commonPlayer5 = this.f278971l;
                if (!(commonPlayer5 != null && commonPlayer5.getPlayerState() == 2)) {
                    return;
                }
            }
            if (zI) {
                return;
            }
            m2.j("MicroMsg.Music.QQMusicPlayer", "requestFocus:%b", Boolean.valueOf(z16));
            if (!z16 || s()) {
                try {
                    this.f278971l.start();
                } catch (Exception e16) {
                    m2.n("MicroMsg.Music.QQMusicPlayer", e16, "resume", new Object[0]);
                    m(this.f278970k, 502);
                    y(this.f278970k, 502);
                }
            } else {
                m2.e("MicroMsg.Music.QQMusicPlayer", "request focus error", null);
            }
            this.f278973n = true;
        }
    }

    public void w() {
        ca3.e eVar;
        if (!t(this.f278970k) || (eVar = this.f278923e) == null) {
            return;
        }
        eVar.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x020e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(iv0.r r23, int r24) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ja3.t.y(iv0.r, int):void");
    }

    public void z() {
        this.f278922d = (ca3.h) ka3.b.c(ca3.h.class);
        ca3.e eVarL = ca3.t.l();
        this.f278923e = eVarL;
        if (eVarL != null) {
            this.f278983x = eVarL.e();
        }
    }
}
