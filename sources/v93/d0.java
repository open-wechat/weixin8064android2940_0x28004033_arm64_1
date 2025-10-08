package v93;

import android.os.Looper;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.qqmusic.mediaplayer.PlayerListenerCallback;
import com.tencent.qqmusic.mediaplayer.audiofx.IAudioListener;
import dl.g0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d0 extends v {

    /* renamed from: c, reason: collision with root package name */
    public String f380361c;

    /* renamed from: d, reason: collision with root package name */
    public yt0.b f380362d;

    /* renamed from: e, reason: collision with root package name */
    public CommonPlayer f380363e;

    /* renamed from: f, reason: collision with root package name */
    public yt0.d f380364f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f380365g;

    /* renamed from: j, reason: collision with root package name */
    public c0 f380368j;

    /* renamed from: k, reason: collision with root package name */
    public na3.b f380369k;

    /* renamed from: t, reason: collision with root package name */
    public final q3 f380378t;

    /* renamed from: w, reason: collision with root package name */
    public w93.i f380381w;

    /* renamed from: y, reason: collision with root package name */
    public String f380383y;

    /* renamed from: h, reason: collision with root package name */
    public boolean f380366h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f380367i = false;

    /* renamed from: l, reason: collision with root package name */
    public String f380370l = "";

    /* renamed from: m, reason: collision with root package name */
    public int f380371m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f380372n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f380373o = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f380374p = false;

    /* renamed from: q, reason: collision with root package name */
    public long f380375q = 0;

    /* renamed from: r, reason: collision with root package name */
    public AudioFormat.AudioType f380376r = AudioFormat.AudioType.UNSUPPORT;

    /* renamed from: s, reason: collision with root package name */
    public boolean f380377s = false;

    /* renamed from: u, reason: collision with root package name */
    public long f380379u = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f380380v = 0;

    /* renamed from: x, reason: collision with root package name */
    public b f380382x = null;

    /* renamed from: z, reason: collision with root package name */
    public final PlayerListenerCallback f380384z = new a0(this);
    public final IAudioListener A = new b0(this);

    public d0() {
        String strI;
        this.f380361c = "";
        this.f380383y = "";
        this.f380361c = h.a();
        com.tencent.mm.plugin.music.player.base.d.b();
        i iVarS = i.s();
        synchronized (iVarS.f380413y) {
            if (!iVarS.f380413y.contains(this)) {
                iVarS.f380413y.add(this);
            }
        }
        m2.j("MicroMsg.Audio.QQAudioPlayer", "create QQAudioPlayer instance", null);
        this.f380378t = new q3(Looper.myLooper());
        if (y93.e.d()) {
            ((ea3.e) ((y93.c) ka3.b.c(y93.c.class))).getClass();
            strI = w6.i("wcf://QQMusicCache/", true);
        } else {
            m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
            strI = "";
        }
        this.f380383y = strI;
        m2.j("MicroMsg.Audio.QQAudioPlayer", "playCacheTempDir:%s", strI);
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int a() {
        CommonPlayer commonPlayer = this.f380363e;
        if (commonPlayer != null) {
            return (int) commonPlayer.getCurrentPosition();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean c(int i16) {
        int duration = getDuration();
        m2.j("MicroMsg.Audio.QQAudioPlayer", "seekToMusic pos:%d, duration:%d", Integer.valueOf(i16), Integer.valueOf(duration));
        if (duration < 0) {
            m2.e("MicroMsg.Audio.QQAudioPlayer", "position is invalid, position:%d, duration:%d", Integer.valueOf(i16), Integer.valueOf(duration));
            stopPlay();
            return false;
        }
        if (i16 > duration) {
            m2.e("MicroMsg.Audio.QQAudioPlayer", "position is invalid, position:%d, duration:%d", Integer.valueOf(i16), Integer.valueOf(duration));
            return false;
        }
        if (this.f380363e == null) {
            return true;
        }
        m2.j("MicroMsg.Audio.BaseAudioPlayer", "onSeekingEvent", null);
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212877a = 10;
        g0Var.f212880d = "seeking";
        g0Var.f212879c = this.f380361c;
        g0Var.f212881e = k();
        audioPlayerEvent.b(Looper.getMainLooper());
        this.f380363e.seekTo(i16);
        return true;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void d() {
        m2.j("MicroMsg.Audio.QQAudioPlayer", "pauseAndAbandonFocus", null);
        pause();
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean e() {
        return true;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean g() {
        return this.f380365g && !x();
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public int getDuration() {
        CommonPlayer commonPlayer = this.f380363e;
        if (commonPlayer != null) {
            return commonPlayer.getDuration();
        }
        return -1;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean i() {
        CommonPlayer commonPlayer = this.f380363e;
        return commonPlayer != null && commonPlayer.getPlayerState() == 4;
    }

    @Override // v93.v
    public String k() {
        yt0.b bVar = this.f380362d;
        return bVar != null ? bVar.f439326n : "";
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void pause() {
        m2.j("MicroMsg.Audio.QQAudioPlayer", "pause, audioId:%s", this.f380361c);
        this.f380366h = true;
        if (this.f380363e == null || !i()) {
            CommonPlayer commonPlayer = this.f380363e;
            if (commonPlayer != null) {
                if (commonPlayer != null && commonPlayer.getPlayerState() == 7) {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "pause fail, play complete, set isStartPlaying false", null);
                    this.f380365g = false;
                    return;
                }
                return;
            }
            return;
        }
        try {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "pause success", null);
            this.f380363e.pause();
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.QQAudioPlayer", e16, "pause", new Object[0]);
            l(503);
            t(503);
        }
    }

    public final void q() {
        try {
            CommonPlayer commonPlayer = this.f380363e;
            if (commonPlayer != null) {
                commonPlayer.setVolume(0.0f, 0.0f);
                if (w() || v() || i()) {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "stop", null);
                    this.f380363e.stop();
                } else if (this.f380367i) {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "stop play, but send pause state event", null);
                    this.f380363e.reset();
                    m();
                } else {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "reset and send stop event", null);
                    this.f380363e.reset();
                    p();
                }
            }
            c0 c0Var = this.f380368j;
            if (c0Var != null) {
                c0Var.f380359d = true;
                this.f380368j = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Audio.QQAudioPlayer", e16, "stopPlay", new Object[0]);
            l(504);
            t(504);
        }
        this.f380365g = false;
        this.f380366h = true;
        this.f380380v = System.currentTimeMillis();
    }

    public final void r() {
        if (w() || v()) {
            CommonPlayer commonPlayer = this.f380363e;
            i iVarS = i.s();
            commonPlayer.setAudioStreamType((iVarS.C || iVarS.f380410v.f439310a || iVarS.D) ? 3 : 0);
        }
        this.f380363e.start();
        CommonPlayer commonPlayer2 = this.f380363e;
        double d16 = this.f380362d.f439324l;
        commonPlayer2.setVolume((float) d16, (float) d16);
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void resume() {
        this.f380371m = 0;
        boolean zX = x();
        boolean zI = i();
        this.f380366h = false;
        this.f380367i = false;
        m2.j("MicroMsg.Audio.QQAudioPlayer", "resume, isPreparing:%b, isPlayingMusic:%b, isStartPlaying:%b, audioId:%s", Boolean.valueOf(zX), Boolean.valueOf(zI), Boolean.valueOf(this.f380365g), this.f380361c);
        if (this.f380363e != null && !w() && !zX && !zI && !this.f380365g) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "audio play is complete, need initPlayer again", null);
            this.f380373o = 0;
            this.f380374p = true;
            u();
            w93.i iVar = this.f380381w;
            if (iVar != null) {
                ((w93.h) iVar).D(this.f380362d.f439321i);
                return;
            }
            return;
        }
        if (this.f380363e != null) {
            if ((v() || w()) && !zI) {
                m2.j("MicroMsg.Audio.QQAudioPlayer", "audio play is paused, need start to play", null);
                try {
                    CommonPlayer commonPlayer = this.f380363e;
                    double d16 = this.f380362d.f439324l;
                    commonPlayer.setVolume((float) d16, (float) d16);
                    r();
                } catch (Exception e16) {
                    m2.n("MicroMsg.Audio.QQAudioPlayer", e16, "resume", new Object[0]);
                    l(502);
                    t(502);
                }
                this.f380365g = true;
            }
        }
    }

    public yt0.d s() {
        if (this.f380364f == null) {
            this.f380364f = new yt0.d();
        }
        int duration = getDuration();
        int iA = a();
        boolean zI = i();
        CommonPlayer commonPlayer = this.f380363e;
        int bufferedPercentage = commonPlayer != null ? commonPlayer.getBufferedPercentage() : 0;
        if (bufferedPercentage < 0 || bufferedPercentage > 100) {
            bufferedPercentage = 0;
        }
        int i16 = bufferedPercentage >= 0 ? bufferedPercentage : 0;
        yt0.d dVar = this.f380364f;
        dVar.f439340b = iA;
        dVar.f439339a = duration;
        dVar.f439341c = !zI;
        dVar.f439342d = this.f380367i;
        dVar.f439343e = (i16 * duration) / 100;
        yt0.b bVar = this.f380362d;
        if (bVar == null) {
            return null;
        }
        dVar.f439345g = bVar.f439317e;
        dVar.f439344f = bVar.f439314b;
        dVar.f439346h = bVar.f439334v;
        return dVar;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void stopPlay() {
        m2.j("MicroMsg.Audio.QQAudioPlayer", "stopPlay", null);
        this.f380367i = false;
        q();
    }

    public final void t(int i16) {
        int i17;
        w93.i iVar = this.f380381w;
        if (iVar != null) {
            int i18 = this.f380362d.f439321i;
            ((w93.h) iVar).getClass();
            IDKey iDKey = new IDKey();
            iDKey.SetID(j31.e.CTRL_INDEX);
            iDKey.SetKey(1);
            iDKey.SetValue(1L);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(j31.e.CTRL_INDEX);
            iDKey2.SetKey(9);
            iDKey2.SetValue(1L);
            IDKey iDKey3 = new IDKey();
            iDKey3.SetID(j31.e.CTRL_INDEX);
            m2.j("MicroMsg.Audio.AudioPlayIdKeyReport", "getQQAudioPlayerErrIdKey, errCode:" + i16, null);
            if (i16 == 66) {
                i17 = 23;
            } else if (i16 == 67) {
                i17 = 24;
            } else if (i16 == 69) {
                i17 = 25;
            } else if (i16 == 70) {
                i17 = 36;
            } else if (i16 == 74) {
                i17 = 26;
            } else if (i16 == 80) {
                i17 = 27;
            } else if (i16 == 105) {
                i17 = 37;
            } else if (i16 == 101) {
                i17 = 28;
            } else if (i16 != 102) {
                switch (i16) {
                    case 53:
                        i17 = 17;
                        break;
                    case 54:
                        i17 = 18;
                        break;
                    case 55:
                        i17 = 19;
                        break;
                    default:
                        switch (i16) {
                            case 62:
                                i17 = 20;
                                break;
                            case 63:
                                i17 = 21;
                                break;
                            case 64:
                                i17 = 22;
                                break;
                            default:
                                switch (i16) {
                                    case 500:
                                        i17 = 31;
                                        break;
                                    case 501:
                                        i17 = 32;
                                        break;
                                    case 502:
                                        i17 = 33;
                                        break;
                                    case 503:
                                        i17 = 34;
                                        break;
                                    case 504:
                                        i17 = 35;
                                        break;
                                    default:
                                        i17 = 30;
                                        break;
                                }
                        }
                }
            } else {
                i17 = 29;
            }
            iDKey3.SetKey(i17);
            iDKey3.SetValue(1L);
            ArrayList arrayList = new ArrayList();
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            arrayList.add(iDKey3);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u() {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v93.d0.u():void");
    }

    public boolean v() {
        CommonPlayer commonPlayer = this.f380363e;
        return commonPlayer != null && commonPlayer.getPlayerState() == 5;
    }

    public boolean w() {
        CommonPlayer commonPlayer = this.f380363e;
        return commonPlayer != null && commonPlayer.getPlayerState() == 2;
    }

    public boolean x() {
        CommonPlayer commonPlayer = this.f380363e;
        return commonPlayer != null && commonPlayer.getPlayerState() == 3;
    }

    public void y(yt0.b bVar) {
        this.f380362d = bVar;
        this.f380373o = bVar.f439316d;
        this.f380374p = bVar.f439319g;
        if (this.f380363e == null || !i()) {
            return;
        }
        m2.j("MicroMsg.Audio.QQAudioPlayer", "audioId:%s, param.src:%s setVoume %f", this.f380361c, this.f380370l, Double.valueOf(this.f380362d.f439324l));
        CommonPlayer commonPlayer = this.f380363e;
        double d16 = this.f380362d.f439324l;
        commonPlayer.setVolume((float) d16, (float) d16);
        double d17 = this.f380362d.f439325m;
        if (d17 <= 0.0d) {
            this.f380363e.setSpeed(1.0f);
        } else {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "set speed :%f", Double.valueOf(d17));
            this.f380363e.setSpeed((float) this.f380362d.f439325m);
        }
    }

    public void z(yt0.b bVar) {
        if (bVar == null) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "startPlay fail, play param is null", null);
            m2.j("MicroMsg.Audio.BaseAudioPlayer", "onErrorEvent", null);
            l(-1);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - this.f380375q;
        yt0.b bVar2 = this.f380362d;
        if (bVar2 != null && bVar2.a(bVar) && j16 <= 20) {
            this.f380362d = bVar;
            this.f380373o = bVar.f439316d;
            this.f380374p = bVar.f439319g;
            m2.e("MicroMsg.Audio.QQAudioPlayer", "startPlay, is playing for audio src:%s, don't play again in 3 second, interval:%d", this.f380370l, Long.valueOf(j16));
            return;
        }
        w93.i iVar = (w93.i) ka3.b.c(w93.i.class);
        this.f380381w = iVar;
        if (iVar != null) {
            ((w93.h) iVar).D(bVar.f439321i);
        }
        this.f380375q = jCurrentTimeMillis;
        this.f380362d = bVar;
        m2.j("MicroMsg.Audio.QQAudioPlayer", "startPlay, fromScene:%d, audioId:%s", Integer.valueOf(bVar.f439321i), this.f380361c);
        if (this.f380363e != null && i()) {
            this.f380363e.stop();
        }
        this.f380371m = 0;
        this.f380373o = bVar.f439316d;
        this.f380374p = bVar.f439319g;
        this.f380376r = null;
        this.f380377s = false;
        this.f380367i = false;
        this.f380366h = false;
        u();
    }
}
