package v93;

import android.os.Looper;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.g0;

/* loaded from: classes13.dex */
public abstract class v implements com.tencent.mm.plugin.music.player.base.l, w {

    /* renamed from: a */
    public boolean f380428a;

    /* renamed from: b */
    public f f380429b = null;

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void b() {
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public iv0.o f() {
        return null;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public boolean h() {
        return false;
    }

    @Override // com.tencent.mm.plugin.music.player.base.l
    public void j(boolean z16) {
        resume();
    }

    public abstract String k();

    /* JADX WARN: Removed duplicated region for block: B:208:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(int r18) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v93.v.l(int):void");
    }

    public void m() {
        m2.j("MicroMsg.Audio.BaseAudioPlayer", "onPauseEvent", null);
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212877a = 2;
        g0Var.f212880d = "pause";
        d0 d0Var = (d0) this;
        g0Var.f212879c = d0Var.f380361c;
        g0Var.f212881e = k();
        audioPlayerEvent.b(Looper.getMainLooper());
        f fVar = this.f380429b;
        if (fVar != null) {
            String str = d0Var.f380361c;
            i iVar = ((l) fVar).f380417a;
            d0 d0VarO = iVar.o(str);
            if (d0VarO == null) {
                m2.e("MicroMsg.Audio.AudioPlayerMgr", "onPause player is null", null);
                return;
            }
            iVar.O(str, d0VarO);
            iVar.w(str, d0VarO);
            i.c(iVar);
            iVar.F(1800000);
        }
    }

    public void n() {
        m2.j("MicroMsg.Audio.BaseAudioPlayer", "onPrepareEvent", null);
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212877a = 7;
        g0Var.f212880d = "canplay";
        d0 d0Var = (d0) this;
        g0Var.f212878b = d0Var.getDuration();
        g0Var.f212879c = d0Var.f380361c;
        g0Var.f212881e = k();
        if (!i.s().f380399k.contains(d0Var.f380361c)) {
            audioPlayerEvent.b(Looper.getMainLooper());
            return;
        }
        m2.j("MicroMsg.Audio.BaseAudioPlayer", "removeSendPreparedEvent audioId:%s", d0Var.f380361c);
        i.s().f380399k.remove(d0Var.f380361c);
    }

    public void o() {
        m2.j("MicroMsg.Audio.BaseAudioPlayer", "onSeekToEvent", null);
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212877a = 6;
        g0Var.f212880d = "seeked";
        g0Var.f212879c = ((d0) this).f380361c;
        g0Var.f212881e = k();
        audioPlayerEvent.b(Looper.getMainLooper());
    }

    public void p() {
        m2.j("MicroMsg.Audio.BaseAudioPlayer", "onStopEvent", null);
        AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
        g0 g0Var = audioPlayerEvent.f51336g;
        g0Var.f212877a = 3;
        g0Var.f212880d = "stop";
        d0 d0Var = (d0) this;
        g0Var.f212879c = d0Var.f380361c;
        g0Var.f212881e = k();
        audioPlayerEvent.b(Looper.getMainLooper());
        f fVar = this.f380429b;
        if (fVar != null) {
            String str = d0Var.f380361c;
            i iVar = ((l) fVar).f380417a;
            d0 d0VarO = iVar.o(str);
            if (d0VarO == null) {
                m2.e("MicroMsg.Audio.AudioPlayerMgr", "onStop player is null", null);
                return;
            }
            iVar.O(str, d0VarO);
            iVar.w(str, d0VarO);
            i.c(iVar);
            iVar.F(1800000);
            iVar.T(str);
            iVar.A(str);
        }
    }
}
