package ja3;

import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.qqmusic.mediaplayer.BaseMediaPlayer;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.qqmusic.mediaplayer.PlayerListenerCallback;
import com.tencent.qqmusic.mediaplayer.util.Logger;
import dl.ik;

/* loaded from: classes9.dex */
public class r implements PlayerListenerCallback {

    /* renamed from: d, reason: collision with root package name */
    public iv0.r f278966d = null;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f278967e;

    public r(t tVar) {
        this.f278967e = tVar;
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onBufferingUpdate(BaseMediaPlayer baseMediaPlayer, int i16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onCompletion(BaseMediaPlayer baseMediaPlayer) {
        m2.j("MicroMsg.Music.QQMusicPlayer", "onCompletion", null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onError(BaseMediaPlayer baseMediaPlayer, int i16, int i17, int i18) {
        m2.e("MicroMsg.Music.QQMusicPlayer", "onError what:%d, extra:%d, errCode:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        t tVar = this.f278967e;
        if (tVar.D()) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "onError, currentMusic is null", null);
            return;
        }
        iv0.r rVar = tVar.f278970k;
        this.f278966d = rVar;
        if (rVar == null) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "onError, cbMusic is null", null);
            return;
        }
        boolean zS = w4.s(a3.f181960a);
        if (i17 == 80 && zS) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "connect success, but download is fail!", null);
        }
        int i19 = tVar.f278978s;
        if (i19 >= 1) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "errorCount %d", Integer.valueOf(i19));
            return;
        }
        tVar.f278978s = i19 + 1;
        tVar.C();
        tVar.y(this.f278966d, i17);
        if (tVar.A(this.f278966d)) {
            tVar.stopPlay();
            x3.h(new q(this));
        }
        tVar.r(this.f278966d);
        tVar.m(this.f278966d, i17);
        s sVar = tVar.f278974o;
        if (sVar != null) {
            sVar.f278968d = true;
            tVar.f278974o = null;
        }
        if (i16 == 91 && i17 == 55) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "unknow format ,delete file", null);
            String str = tVar.f278976q;
            u2 u2Var = y93.h.f433251a;
            Logger.i("MicroMsg.Music.PieceFileCache", "deleteFileByUrl");
            y93.i.a(pa3.c.d(str));
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onPrepared(BaseMediaPlayer baseMediaPlayer) {
        m2.j("MicroMsg.Music.QQMusicPlayer", "onPrepared", null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onSeekComplete(BaseMediaPlayer baseMediaPlayer, int i16) {
        m2.j("MicroMsg.Music.QQMusicPlayer", "onSeekComplete seekPosition:%d", Integer.valueOf(i16));
        t tVar = this.f278967e;
        int i17 = tVar.f278979t;
        if (i17 != 0) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "seek complete to startTime :%d", Integer.valueOf(i17));
            tVar.f278979t = 0;
            return;
        }
        m2.j("MicroMsg.Music.QQMusicPlayer", "_onSeekComplete", null);
        iv0.r rVar = this.f278966d;
        if (rVar == null) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "cbMusic is null", null);
            return;
        }
        tVar.p(rVar);
        if (tVar.i()) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "seek end, send play event!", null);
            tVar.o(this.f278966d);
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onStarted(BaseMediaPlayer baseMediaPlayer) {
        m2.j("MicroMsg.Music.QQMusicPlayer", "onStarted", null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onStateChanged(BaseMediaPlayer baseMediaPlayer, int i16) {
        String str;
        m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged state %d", Integer.valueOf(i16));
        t tVar = this.f278967e;
        if (i16 == 3) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged PREPARING!", null);
            m2.j("MicroMsg.Music.QQMusicPlayer", "_onPreparing", null);
            iv0.r rVar = tVar.f278970k;
            this.f278966d = rVar;
            if (rVar == null) {
                m2.e("MicroMsg.Music.QQMusicPlayer", "cbMusic is null", null);
                return;
            }
            m2.j("MicroMsg.Music.BaseMusicPlayer", "onPreparingEvent %b", Boolean.valueOf(tVar.i()));
            tVar.f278920b = "waiting";
            MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
            ik ikVar = musicPlayerEvent.f51857g;
            ikVar.f213155a = 11;
            ikVar.f213156b = rVar;
            ikVar.f213159e = "waiting";
            ikVar.f213158d = tVar.getDuration();
            ikVar.f213160f = true;
            musicPlayerEvent.b(Looper.getMainLooper());
            ca3.e eVar = tVar.f278923e;
            if (eVar != null) {
                eVar.r(rVar);
                return;
            }
            return;
        }
        if (i16 == 2) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged PREPARED!", null);
            m2.j("MicroMsg.Music.QQMusicPlayer", "_onPrepared", null);
            int i17 = tVar.f278979t;
            if (i17 != 0) {
                m2.j("MicroMsg.Music.QQMusicPlayer", "seek to startTime:%d", Integer.valueOf(i17));
                tVar.c(tVar.f278979t);
            }
            m2.j("MicroMsg.Music.QQMusicPlayer", "start to play", null);
            if (!tVar.s()) {
                m2.e("MicroMsg.Music.QQMusicPlayer", "request focus error", null);
                return;
            }
            iv0.r rVar2 = tVar.f278970k;
            if (rVar2 == null) {
                m2.e("MicroMsg.Music.QQMusicPlayer", "cbMusic is null", null);
                return;
            }
            m2.j("MicroMsg.Music.BaseMusicPlayer", "onPrepareEvent %b", Boolean.valueOf(tVar.i()));
            tVar.f278920b = "canplay";
            MusicPlayerEvent musicPlayerEvent2 = new MusicPlayerEvent();
            ik ikVar2 = musicPlayerEvent2.f51857g;
            ikVar2.f213155a = 9;
            ikVar2.f213156b = rVar2;
            ikVar2.f213159e = "canplay";
            ikVar2.f213158d = tVar.getDuration();
            ikVar2.f213160f = true;
            musicPlayerEvent2.b(Looper.getMainLooper());
            ca3.e eVar2 = tVar.f278923e;
            if (eVar2 != null) {
                eVar2.q(rVar2);
            }
            try {
                CommonPlayer commonPlayer = tVar.f278971l;
                if (commonPlayer != null) {
                    commonPlayer.start();
                    if (tVar.f278971l.getCurrentAudioInformation() != null && tVar.f278971l.getCurrentAudioInformation().getAudioType() != null) {
                        m2.j("MicroMsg.Music.QQMusicPlayer", "getAudioType:%d", Integer.valueOf(tVar.f278971l.getCurrentAudioInformation().getAudioType().getValue()));
                        tVar.f278981v = tVar.f278971l.getCurrentAudioInformation().getAudioType();
                        t.x(tVar);
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.QQMusicPlayer", e16, "_onPrepared", new Object[0]);
                tVar.m(tVar.f278970k, 502);
                tVar.y(tVar.f278970k, 502);
            }
            tVar.f278973n = true;
            return;
        }
        if (i16 == 4) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged STARTED!", null);
            m2.j("MicroMsg.Music.QQMusicPlayer", "_onStart", null);
            iv0.r rVar3 = tVar.f278970k;
            this.f278966d = rVar3;
            if (rVar3 == null) {
                m2.e("MicroMsg.Music.QQMusicPlayer", "cbMusic is null", null);
                return;
            }
            tVar.f278925g = SystemClock.elapsedRealtime();
            if ("pause".equals(tVar.f278920b)) {
                tVar.o(this.f278966d);
            } else {
                tVar.q(this.f278966d);
            }
            s sVar = tVar.f278974o;
            if (sVar != null) {
                sVar.f278968d = true;
            }
            s sVar2 = new s(tVar, null);
            tVar.f278974o = sVar2;
            sVar2.f278968d = false;
            ot4.d.b(sVar2, "music_play_progress_runnable");
            return;
        }
        if (i16 == 5) {
            m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged PAUSED!", null);
            m2.j("MicroMsg.Music.QQMusicPlayer", "_onPause", null);
            if (this.f278966d == null) {
                m2.e("MicroMsg.Music.QQMusicPlayer", "cbMusic is null", null);
                return;
            } else {
                tVar.f278926h += SystemClock.elapsedRealtime() - tVar.f278925g;
                tVar.n(this.f278966d);
                return;
            }
        }
        if (i16 != 6) {
            if (i16 != 7) {
                if (i16 == 8) {
                    m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged END!", null);
                    m2.j("MicroMsg.Music.QQMusicPlayer", "_onEnd", null);
                    return;
                } else {
                    if (i16 == 9) {
                        m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged ERROR!", null);
                        return;
                    }
                    return;
                }
            }
            m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged PLAYBACKCOMPLETED!", null);
            m2.j("MicroMsg.Music.QQMusicPlayer", "_onCompletion", null);
            if (this.f278966d == null) {
                m2.e("MicroMsg.Music.QQMusicPlayer", "cbMusic is null", null);
                return;
            }
            tVar.C();
            tVar.f278973n = false;
            tVar.l(tVar.f278970k);
            s sVar3 = tVar.f278974o;
            if (sVar3 != null) {
                sVar3.f278968d = true;
                tVar.f278974o = null;
                return;
            }
            return;
        }
        m2.j("MicroMsg.Music.QQMusicPlayer", "onStateChanged STOPPED!", null);
        m2.j("MicroMsg.Music.QQMusicPlayer", "_onStop", null);
        if (this.f278966d == null) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "cbMusic is null", null);
            return;
        }
        if (tVar.D()) {
            m2.e("MicroMsg.Music.QQMusicPlayer", "currentMusic is null", null);
            return;
        }
        if (tVar.A(this.f278966d)) {
            tVar.r(this.f278966d);
            return;
        }
        iv0.r rVar4 = this.f278966d;
        Object[] objArr = new Object[1];
        if (rVar4 == null || (str = rVar4.f272608e) == null) {
            str = "";
        }
        objArr[0] = str;
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onStopForReportEvent: %s", objArr);
        MusicPlayerEvent musicPlayerEvent3 = new MusicPlayerEvent();
        ik ikVar3 = musicPlayerEvent3.f51857g;
        ikVar3.f213155a = 18;
        ikVar3.f213156b = rVar4;
        musicPlayerEvent3.b(Looper.getMainLooper());
    }
}
