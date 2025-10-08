package ca3;

import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.qqmusic.mediaplayer.PlayerListenerCallback;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.thumbplayer.tplayer.TPPlayer;
import dl.ik;
import java.io.IOException;
import java.net.URL;

/* loaded from: classes9.dex */
public abstract class q implements g {

    /* renamed from: d */
    public final Runnable f21325d = new p(this);

    /* renamed from: a */
    public final ja3.p f21322a = new ja3.p();

    /* renamed from: b */
    public final ja3.t f21323b = new ja3.t();

    /* renamed from: c */
    public final ja3.u f21324c = new ja3.u();

    public abstract com.tencent.mm.plugin.music.player.base.l a();

    public void b(iv0.r rVar) {
        if (pa3.d.a(rVar)) {
            ja3.u uVar = this.f21324c;
            uVar.getClass();
            m2.j("MicroMsg.Music.BaseMusicPlayer", "onErrorEvent", null);
            uVar.m(rVar, -1);
            return;
        }
        if (rVar == null || !pa3.d.b(rVar.f272607d)) {
            ja3.p pVar = this.f21322a;
            pVar.getClass();
            m2.j("MicroMsg.Music.BaseMusicPlayer", "onErrorEvent", null);
            pVar.m(rVar, -1);
            return;
        }
        ja3.t tVar = this.f21323b;
        tVar.getClass();
        m2.j("MicroMsg.Music.BaseMusicPlayer", "onErrorEvent", null);
        tVar.m(rVar, -1);
    }

    public void c() {
        m2.j("MicroMsg.Music.MusicBasePlayEngine", "sendPreemptedEvent", null);
        MusicPlayerEvent musicPlayerEvent = new MusicPlayerEvent();
        ik ikVar = musicPlayerEvent.f51857g;
        ikVar.f213155a = 10;
        ikVar.f213159e = "preempted";
        ikVar.f213163i = "not from app brand appid";
        ikVar.f213160f = true;
        musicPlayerEvent.b(Looper.getMainLooper());
    }

    public void d(final iv0.r rVar) {
        URL url;
        if (pa3.d.a(rVar)) {
            m2.j("MicroMsg.Music.MusicBasePlayEngine", "use musicPlayer", null);
            e();
            final ja3.u uVar = this.f21324c;
            uVar.v();
            m2.j("MicroMsg.Music.TPMusicPlayer", "init and start download", null);
            uVar.stopPlay();
            if (rVar == null) {
                m2.j("MicroMsg.Music.TPMusicPlayer", "music is null", null);
            } else {
                if (uVar.f278922d != null) {
                    ha3.c.a(rVar, false);
                    m2.j("MicroMsg.Music.TPMusicPlayer", "initIdKeyStatData", null);
                    ((ha3.e) uVar.f278922d).z();
                }
                uVar.f278988m = rVar;
                if (uVar.f278987l == null) {
                    TPPlayer tPPlayer = new TPPlayer(a3.f181960a);
                    uVar.f278987l = tPPlayer;
                    tPPlayer.setDataSource(rVar.Q);
                    uVar.f278987l.setOnErrorListener(new ITPPlayerListener.IOnErrorListener() { // from class: ja3.u$$a
                        @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
                        public final void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
                            u uVar2 = uVar;
                            uVar2.getClass();
                            if (ca3.t.g().j() == null) {
                                return;
                            }
                            uVar2.stopPlay();
                            uVar2.r(uVar2.f278988m);
                            ca3.h hVar = uVar2.f278922d;
                            if (hVar != null) {
                                ((ha3.e) hVar).y(uVar2.f278988m, i16, i17);
                            }
                        }
                    });
                    uVar.f278987l.setOnCompletionListener(new ITPPlayerListener.IOnCompletionListener() { // from class: ja3.u$$b
                        @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
                        public final void onCompletion(ITPPlayer iTPPlayer) {
                            u uVar2 = uVar;
                            uVar2.getClass();
                            m2.j("MicroMsg.Music.TPMusicPlayer", "setEvents, onComplete", null);
                            if (ca3.t.g().j() == null) {
                                return;
                            }
                            uVar2.l(uVar2.f278988m);
                        }
                    });
                    uVar.f278987l.setOnStopAsyncCompleteListener(new ITPPlayerListener.IOnStopAsyncCompleteListener() { // from class: ja3.u$$c
                        @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStopAsyncCompleteListener
                        public final void onStopAsyncComplete(ITPPlayer iTPPlayer) {
                            u uVar2 = uVar;
                            uVar2.getClass();
                            m2.j("MicroMsg.Music.TPMusicPlayer", "setEvents, onStop", null);
                            iv0.r rVarJ = ca3.t.g().j();
                            if (rVarJ == null) {
                                return;
                            }
                            if (rVarJ.a(rVar)) {
                                uVar2.stopPlay();
                            }
                            uVar2.r(uVar2.f278988m);
                        }
                    });
                    uVar.f278987l.setOnPreparedListener(new ITPPlayerListener.IOnPreparedListener() { // from class: ja3.u$$d
                        @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
                        public final void onPrepared(ITPPlayer iTPPlayer) {
                            u uVar2 = uVar;
                            uVar2.getClass();
                            m2.j("MicroMsg.Music.TPMusicPlayer", "setEvents, onStart", null);
                            iv0.r rVarJ = ca3.t.g().j();
                            if (rVarJ == null) {
                                return;
                            }
                            if (!uVar2.t(uVar2.f278988m) || uVar2.s()) {
                                m2.j("MicroMsg.Music.TPMusicPlayer", "startPlay", null);
                                try {
                                    TPPlayer tPPlayer2 = uVar2.f278987l;
                                    if (tPPlayer2 != null) {
                                        tPPlayer2.start();
                                    }
                                } catch (Exception e16) {
                                    m2.n("MicroMsg.Music.TPMusicPlayer", e16, "startPlay", new Object[0]);
                                }
                                uVar2.f278989n = true;
                                uVar2.f278990o = false;
                            } else {
                                m2.e("MicroMsg.Music.TPMusicPlayer", "request focus error", null);
                            }
                            uVar2.q(rVarJ);
                            ca3.h hVar = uVar2.f278922d;
                            if (hVar != null) {
                                iv0.r rVar2 = uVar2.f278988m;
                                ((ha3.e) hVar).f260261b.getClass();
                                String strC = y93.h.c(rVar2.Q);
                                m2.j("MicroMsg.Music.TpMusicPlayerReportImpl", "mineTypeStr:%s", strC);
                                if (TextUtils.isEmpty(strC)) {
                                    m2.e("MicroMsg.Music.TpMusicPlayerReportImpl", "music is null or mineTypeStr is empty", null);
                                } else {
                                    g0.INSTANCE.c(14486, 2, Integer.valueOf(rVar2.f272607d), Integer.valueOf(ha3.a.a(strC)), strC);
                                }
                            }
                        }
                    });
                    uVar.f278987l.setOnInfoListener(new ja3.v(uVar));
                    try {
                        uVar.f278987l.prepareAsync();
                    } catch (IOException unused) {
                        m2.e("MicroMsg.Music.TPMusicPlayer", "mediaPlayer prepareAsync error", null);
                    }
                }
                m2.j("MicroMsg.Music.TPMusicPlayer", "startPlay src:%s,  playUrl:%s", rVar.f272614n, rVar.Q);
                uVar.k();
            }
        } else if (pa3.d.b(rVar.f272607d)) {
            m2.j("MicroMsg.Music.MusicBasePlayEngine", "use qqMusicPlayer", null);
            e();
            if (!rVar.M && ((t) this).f21327e.x(rVar.f272607d)) {
                rVar.M = true;
                m2.j("MicroMsg.Music.MusicBasePlayEngine", "support useNetworkDataPlay, MusicType:%d", Integer.valueOf(rVar.f272607d));
            }
            ja3.t tVar = this.f21323b;
            tVar.z();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j16 = jCurrentTimeMillis - tVar.f278980u;
            iv0.r rVar2 = tVar.f278970k;
            if (rVar2 == null || !rVar2.a(rVar) || j16 > 20) {
                tVar.f278924f = 0L;
                tVar.f278925g = SystemClock.elapsedRealtime();
                tVar.f278926h = 0L;
                if (tVar.f278922d != null) {
                    ha3.c.a(rVar, false);
                }
                tVar.f278980u = jCurrentTimeMillis;
                tVar.f278970k = rVar;
                m2.j("MicroMsg.Music.QQMusicPlayer", "startPlay, currentTime:%d, startTime:%d", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(rVar.D));
                if (tVar.f278971l != null && tVar.i()) {
                    tVar.f278971l.stop();
                }
                com.tencent.mm.plugin.music.player.base.d.a();
                tVar.f278978s = 0;
                tVar.f278979t = rVar.D;
                tVar.f278981v = null;
                tVar.f278982w = false;
                m2.j("MicroMsg.Music.QQMusicPlayer", "initPlayer", null);
                iv0.r rVar3 = tVar.f278970k;
                String str = rVar3.Q;
                tVar.f278976q = str;
                String str2 = rVar3.f272619s;
                tVar.f278977r = str2;
                m2.j("MicroMsg.Music.QQMusicPlayer", "mSrc:%s mSongLocalPath:%s", str, str2);
                m2.j("MicroMsg.Music.QQMusicPlayer", "field_songWifiUrl:%s", tVar.f278970k.f272614n);
                if (!x8.K0(tVar.f278976q) && x8.K0(tVar.f278977r)) {
                    y93.h.f(tVar.f278976q);
                    String str3 = tVar.f278976q;
                    if (str3 != null) {
                        y93.h.f433253c.put(str3, 0);
                    }
                    y93.h.e(tVar.f278976q, 0);
                    iv0.r rVar4 = tVar.f278970k;
                    String str4 = rVar4.Q;
                    boolean z16 = rVar4.M;
                    if (!TextUtils.isEmpty(str4)) {
                        y93.h.f433257g.put(str4, Boolean.valueOf(z16));
                    }
                }
                boolean zK0 = x8.K0(tVar.f278977r);
                PlayerListenerCallback playerListenerCallback = tVar.f278985z;
                if (zK0) {
                    try {
                        url = new URL(tVar.f278976q);
                    } catch (Exception e16) {
                        m2.n("MicroMsg.Music.QQMusicPlayer", e16, "initPlayer", new Object[0]);
                        m2.e("MicroMsg.Music.QQMusicPlayer", "new URL exception:" + e16.getMessage(), null);
                        url = null;
                    }
                    if (url == null) {
                        m2.e("MicroMsg.Music.QQMusicPlayer", "initPlayer url is null", null);
                        tVar.m(tVar.f278970k, 500);
                        tVar.y(tVar.f278970k, 500);
                        tVar.k();
                    } else {
                        if (tVar.f278971l == null) {
                            tVar.f278971l = new CommonPlayer(playerListenerCallback);
                        }
                        tVar.f278971l.reset();
                        if (tVar.f278975p == null) {
                            tVar.f278975p = new na3.b();
                        }
                        iv0.r rVar5 = tVar.f278970k;
                        String str5 = rVar5 == null ? "invalidReferrer" : rVar5.S;
                        m2.j("MicroMsg.Music.QQMusicPlayer", "initPlayer, referrer: " + str5, null);
                        tVar.f278975p.a(tVar.f278976q, str5);
                        try {
                            m2.j("MicroMsg.Music.QQMusicPlayer", "QQMusicPlayer temp cache dir:%s", tVar.f278983x);
                            if (!TextUtils.isEmpty(tVar.f278983x)) {
                                tVar.f278971l.setOnlinePlayCacheDir(tVar.f278983x);
                            }
                            tVar.f278971l.setDataSource(tVar.f278975p, Uri.parse(url.toString()));
                            tVar.f278971l.prepare();
                        } catch (Exception e17) {
                            m2.e("MicroMsg.Music.QQMusicPlayer", "initPlayer exception:" + e17.getMessage(), null);
                            m2.n("MicroMsg.Music.QQMusicPlayer", e17, "initPlayer", new Object[0]);
                            tVar.m(tVar.f278970k, 501);
                            tVar.y(tVar.f278970k, 501);
                        }
                    }
                } else {
                    m2.j("MicroMsg.Music.QQMusicPlayer", "play with local file, filePath:%s", tVar.f278977r);
                    if (tVar.f278971l == null) {
                        tVar.f278971l = new CommonPlayer(playerListenerCallback);
                    }
                    tVar.f278971l.reset();
                    if (tVar.f278977r.startsWith("file://")) {
                        tVar.f278977r = tVar.f278977r.substring(7);
                    }
                    try {
                        tVar.f278971l.setDataSource(tVar.f278977r);
                        tVar.f278971l.prepare();
                    } catch (Exception e18) {
                        m2.e("MicroMsg.Music.QQMusicPlayer", "initPlayer exception:" + e18.getMessage(), null);
                        m2.n("MicroMsg.Music.QQMusicPlayer", e18, "initPlayer", new Object[0]);
                        tVar.m(tVar.f278970k, 501);
                        tVar.y(tVar.f278970k, 501);
                    }
                }
                tVar.B((float) tVar.f278970k.K);
                float f16 = tVar.f278970k.L;
                CommonPlayer commonPlayer = tVar.f278971l;
                if (commonPlayer != null && f16 >= 0.0f) {
                    commonPlayer.setVolume(f16, f16);
                }
                tVar.k();
            } else {
                tVar.f278970k = rVar;
                m2.e("MicroMsg.Music.QQMusicPlayer", "startPlay, is playing for music src:%s, don't play again in 3 second, interval:%d", tVar.f278976q, Long.valueOf(j16));
            }
        } else {
            m2.j("MicroMsg.Music.MusicBasePlayEngine", "use musicPlayer", null);
            e();
            ja3.p pVar = this.f21322a;
            pVar.z();
            m2.j("MicroMsg.Music.MusicPlayer", "init and start download", null);
            pVar.stopPlay();
            ba3.d dVar = new ba3.d(rVar, y93.e.b(rVar.f272608e));
            pVar.f278960m = dVar;
            dVar.f13923q = pVar.f278964q;
            if (pVar.f278922d != null) {
                ha3.c.a(rVar, false);
                m2.j("MicroMsg.Music.MusicPlayer", "initIdKeyStatData", null);
                ((ha3.e) pVar.f278922d).z();
                ((ha3.e) pVar.f278922d).f260262c.f260254j = pVar.f278960m;
            }
            pVar.f278958k = rVar;
            pVar.y(rVar, false);
            m2.j("MicroMsg.Music.MusicPlayer", "startPlay src:%s,  playUrl:%s", rVar.f272614n, rVar.Q);
            ba3.d dVar2 = pVar.f278960m;
            if (dVar2.f13919m) {
                dVar2.f13919m = false;
                ot4.d.b(dVar2, "music_download_thread");
            }
            pVar.k();
        }
        if (rVar.f272607d != 11) {
            c();
        }
    }

    public void e() {
        ja3.p pVar = this.f21322a;
        if (pVar.i()) {
            pVar.stopPlay();
        }
        ja3.t tVar = this.f21323b;
        if (tVar.i()) {
            tVar.stopPlay();
        }
        ja3.u uVar = this.f21324c;
        if (uVar.i()) {
            uVar.stopPlay();
        }
    }

    public void f(com.tencent.mm.plugin.music.player.base.k kVar) {
        ((ja3.b) a()).u(kVar);
        ja3.p pVar = this.f21322a;
        if (pVar.f278928j.size() > 0) {
            pVar.u(kVar);
        }
        ja3.t tVar = this.f21323b;
        if (tVar.f278928j.size() > 0) {
            tVar.u(kVar);
        }
        ja3.u uVar = this.f21324c;
        if (uVar.f278928j.size() > 0) {
            uVar.u(kVar);
        }
    }
}
