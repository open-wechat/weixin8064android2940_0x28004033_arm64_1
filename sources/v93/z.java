package v93;

import android.os.Looper;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.CommonPlayer;
import com.tencent.tav.core.AssetExtension;
import dl.g0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f380433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f380434e;

    public z(a0 a0Var, int i16) {
        this.f380434e = a0Var;
        this.f380433d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        CommonPlayer commonPlayer;
        a0 a0Var = this.f380434e;
        String str = a0Var.f380354e.f380361c;
        int i16 = this.f380433d;
        m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged state %d, %s", Integer.valueOf(i16), str);
        if (i16 == 3) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged PREPARING!", null);
            a0Var.getClass();
            m2.j("MicroMsg.Audio.QQAudioPlayer", "_onPreparing", null);
            d0 d0Var = a0Var.f380354e;
            yt0.b bVar = d0Var.f380362d;
            a0Var.f380353d = bVar;
            if (bVar == null) {
                m2.e("MicroMsg.Audio.QQAudioPlayer", "cbMusic is null", null);
            } else if (d0Var.f380367i || d0Var.f380366h) {
                m2.j("MicroMsg.Audio.QQAudioPlayer", "isPausedOnBackground or isForcePause is true, do stop player and not send event", null);
            } else {
                m2.j("MicroMsg.Audio.BaseAudioPlayer", "onPreparintEvent", null);
                AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
                g0 g0Var = audioPlayerEvent.f51336g;
                g0Var.f212877a = 9;
                g0Var.f212880d = "waiting";
                g0Var.f212879c = d0Var.f380361c;
                g0Var.f212881e = d0Var.k();
                audioPlayerEvent.b(Looper.getMainLooper());
            }
            a0Var.f380354e.f380379u = System.currentTimeMillis();
            return;
        }
        if (i16 == 2) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged PREPARED!", null);
            m2.j("MicroMsg.Audio.QQAudioPlayer", "preparing cost time :%d!", Long.valueOf(System.currentTimeMillis() - a0Var.f380354e.f380379u));
            a0Var.getClass();
            m2.j("MicroMsg.Audio.QQAudioPlayer", "_onPrepared", null);
            d0 d0Var2 = a0Var.f380354e;
            a0Var.f380353d = d0Var2.f380362d;
            if (d0Var2.f380367i || d0Var2.f380366h) {
                m2.j("MicroMsg.Audio.QQAudioPlayer", "isPausedOnBackground or isForcePause is true, do stop player and not send event", null);
                if (d0Var2.f380367i && (commonPlayer = d0Var2.f380363e) != null) {
                    commonPlayer.stop();
                }
                if (d0Var2.f380366h) {
                    d0Var2.m();
                    return;
                }
                return;
            }
            int i17 = d0Var2.f380373o;
            if (i17 != 0) {
                m2.j("MicroMsg.Audio.QQAudioPlayer", "seek to startTime:%d", Integer.valueOf(i17));
                d0Var2.c(d0Var2.f380373o);
            }
            CommonPlayer commonPlayer2 = d0Var2.f380363e;
            if (commonPlayer2 != null && commonPlayer2.getCurrentAudioInformation() != null && d0Var2.f380363e.getCurrentAudioInformation().getAudioType() != null) {
                AudioFormat.AudioType audioType = d0Var2.f380363e.getCurrentAudioInformation().getAudioType();
                d0Var2.f380376r = audioType;
                if (audioType != null) {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "getAudioType:%d", Integer.valueOf(audioType.getValue()));
                }
                AudioFormat.AudioType audioType2 = d0Var2.f380376r;
                if (audioType2 != null) {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "idKeyReportAudioMimeType audioType:%d, isStatMineType:%b", Integer.valueOf(audioType2.getValue()), Boolean.valueOf(d0Var2.f380377s));
                    if (!d0Var2.f380377s) {
                        m2.j("MicroMsg.Audio.QQAudioPlayer", "idKeyReportAudioMimeType OK", null);
                        d0Var2.f380377s = true;
                        if (d0Var2.f380381w != null) {
                            int value = d0Var2.f380376r.getValue();
                            IDKey iDKey = new IDKey();
                            iDKey.SetID(j31.e.CTRL_INDEX);
                            iDKey.SetKey(value == 2 ? 42 : value == 3 ? 43 : value == 4 ? 44 : value == 5 ? 45 : value == 6 ? 46 : value == 7 ? 47 : value == 8 ? 48 : value == 9 ? 49 : 50);
                            iDKey.SetValue(1L);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(iDKey);
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, true, false);
                        }
                    }
                }
            }
            d0Var2.n();
            if (!d0Var2.f380374p) {
                m2.j("MicroMsg.Audio.QQAudioPlayer", "autoplay is false, don't start auto play!", null);
                return;
            }
            m2.j("MicroMsg.Audio.QQAudioPlayer", "start to play", null);
            try {
                CommonPlayer commonPlayer3 = d0Var2.f380363e;
                if (commonPlayer3 != null) {
                    float f16 = (float) d0Var2.f380362d.f439324l;
                    commonPlayer3.setVolume(f16, f16);
                    d0Var2.r();
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Audio.QQAudioPlayer", e16, "_onPrepared", new Object[0]);
                d0Var2.l(502);
                d0Var2.t(502);
            }
            d0Var2.f380365g = true;
            return;
        }
        if (i16 == 4) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged STARTED!", null);
            m2.j("MicroMsg.Audio.QQAudioPlayer", "start cost time :%d!", Long.valueOf(System.currentTimeMillis() - a0Var.f380354e.f380379u));
            a0Var.getClass();
            m2.j("MicroMsg.Audio.QQAudioPlayer", "_onStart", null);
            d0 d0Var3 = a0Var.f380354e;
            w93.i iVar = d0Var3.f380381w;
            if (iVar != null) {
                yt0.b bVar2 = d0Var3.f380362d;
                String str2 = bVar2.f439313a;
                String str3 = bVar2.f439314b;
                long jCurrentTimeMillis = System.currentTimeMillis();
                yt0.b bVar3 = d0Var3.f380362d;
                ((w93.h) iVar).E(str2, str3, jCurrentTimeMillis - bVar3.f439327o, bVar3.f439328p, bVar3.f439329q, true, "", 0L, 0L, 0L);
            }
            a0Var.f380353d = d0Var3.f380362d;
            if (d0Var3.f380367i || d0Var3.f380366h) {
                m2.j("MicroMsg.Audio.QQAudioPlayer", "isPausedOnBackground or isForcePause is true, do stop player and not send event", null);
                CommonPlayer commonPlayer4 = d0Var3.f380363e;
                if (commonPlayer4 == null || !d0Var3.f380365g) {
                    return;
                }
                d0Var3.f380365g = false;
                commonPlayer4.stop();
                return;
            }
            m2.j("MicroMsg.Audio.BaseAudioPlayer", "onStartEvent %b", Boolean.valueOf(d0Var3.i()));
            AudioPlayerEvent audioPlayerEvent2 = new AudioPlayerEvent();
            g0 g0Var2 = audioPlayerEvent2.f51336g;
            g0Var2.f212877a = 0;
            g0Var2.f212880d = AssetExtension.SCENE_PLAY;
            g0Var2.f212879c = d0Var3.f380361c;
            g0Var2.f212881e = d0Var3.k();
            audioPlayerEvent2.b(Looper.getMainLooper());
            f fVar = d0Var3.f380429b;
            if (fVar != null) {
                ((l) fVar).a(d0Var3.f380361c);
            }
            c0 c0Var = d0Var3.f380368j;
            if (c0Var != null) {
                c0Var.f380359d = true;
            }
            c0 c0Var2 = new c0(d0Var3, null);
            d0Var3.f380368j = c0Var2;
            c0Var2.f380359d = false;
            return;
        }
        if (i16 == 5) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged PAUSED!", null);
            a0Var.getClass();
            m2.j("MicroMsg.Audio.QQAudioPlayer", "_onPause", null);
            a0Var.f380354e.m();
            return;
        }
        if (i16 == 6) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged STOPPED!", null);
            a0Var.getClass();
            m2.j("MicroMsg.Audio.QQAudioPlayer", "_onStop", null);
            if (a0Var.f380353d == null) {
                m2.e("MicroMsg.Audio.QQAudioPlayer", "currentMusic is null", null);
                return;
            }
            d0 d0Var4 = a0Var.f380354e;
            d0Var4.f380365g = false;
            d0Var4.f380380v = System.currentTimeMillis();
            if (d0Var4.f380361c.equalsIgnoreCase(a0Var.f380353d.f439313a)) {
                if (!d0Var4.f380367i) {
                    d0Var4.p();
                    return;
                } else {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "stop play, but send pause state event", null);
                    d0Var4.m();
                    return;
                }
            }
            return;
        }
        if (i16 != 7) {
            if (i16 == 8) {
                m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged END!", null);
                a0Var.getClass();
                m2.j("MicroMsg.Audio.QQAudioPlayer", "_onEnd", null);
                return;
            } else {
                if (i16 == 9) {
                    m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged ERROR!", null);
                    return;
                }
                return;
            }
        }
        m2.j("MicroMsg.Audio.QQAudioPlayer", "onStateChanged PLAYBACKCOMPLETED!", null);
        a0Var.getClass();
        m2.j("MicroMsg.Audio.QQAudioPlayer", "_onCompletion", null);
        d0 d0Var5 = a0Var.f380354e;
        if (!d0Var5.f380362d.f439320h) {
            m2.j("MicroMsg.Audio.BaseAudioPlayer", "onCompleteEvent", null);
            AudioPlayerEvent audioPlayerEvent3 = new AudioPlayerEvent();
            g0 g0Var3 = audioPlayerEvent3.f51336g;
            g0Var3.f212877a = 5;
            g0Var3.f212880d = "ended";
            g0Var3.f212879c = d0Var5.f380361c;
            g0Var3.f212881e = d0Var5.k();
            audioPlayerEvent3.b(Looper.getMainLooper());
            f fVar2 = d0Var5.f380429b;
            if (fVar2 != null) {
                String str4 = d0Var5.f380361c;
                i iVar2 = ((l) fVar2).f380417a;
                d0 d0VarO = iVar2.o(str4);
                if (d0VarO == null) {
                    m2.e("MicroMsg.Audio.AudioPlayerMgr", "onComplete player is null", null);
                } else {
                    iVar2.O(str4, d0VarO);
                    iVar2.w(str4, d0VarO);
                    i.c(iVar2);
                    iVar2.F(1800000);
                    iVar2.T(str4);
                    iVar2.A(str4);
                }
            }
        }
        c0 c0Var3 = d0Var5.f380368j;
        if (c0Var3 != null) {
            c0Var3.f380359d = true;
            d0Var5.f380368j = null;
        }
        d0Var5.f380380v = System.currentTimeMillis();
        m2.j("MicroMsg.Audio.QQAudioPlayer", "play end, isPausedOnBackground:%b, playParam.loop:%b, isStartPlaying:%b, ", Boolean.valueOf(d0Var5.f380367i), Boolean.valueOf(d0Var5.f380362d.f439320h), Boolean.valueOf(d0Var5.f380365g));
        if (d0Var5.f380367i) {
            d0Var5.f380365g = false;
            d0Var5.f380373o = 0;
            d0Var5.f380374p = true;
            m2.j("MicroMsg.Audio.QQAudioPlayer", "isPausedOnBackground is true, do stop player and don't play again", null);
            return;
        }
        if (d0Var5.f380366h) {
            d0Var5.f380365g = false;
            d0Var5.f380373o = 0;
            d0Var5.f380374p = true;
            m2.j("MicroMsg.Audio.QQAudioPlayer", "isForcePause is true, do stop player and don't play again", null);
            return;
        }
        if (!d0Var5.f380362d.f439320h || !d0Var5.f380365g) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "play end, but not loop play", null);
            d0Var5.f380365g = false;
            d0Var5.f380373o = 0;
            d0Var5.f380374p = true;
            return;
        }
        m2.j("MicroMsg.Audio.QQAudioPlayer", "play end normally and loop play again", null);
        d0Var5.f380365g = false;
        d0Var5.f380373o = 0;
        d0Var5.f380374p = true;
        d0Var5.u();
    }
}
