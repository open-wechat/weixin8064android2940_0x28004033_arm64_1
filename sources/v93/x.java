package v93;

import android.os.Looper;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import dl.g0;

/* loaded from: classes13.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f380430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f380431e;

    public x(a0 a0Var, int i16) {
        this.f380431e = a0Var;
        this.f380430d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Audio.QQAudioPlayer", "onSeekComplete, seekPosition:%d", Integer.valueOf(this.f380430d));
        a0 a0Var = this.f380431e;
        int i16 = a0Var.f380354e.f380373o;
        if (i16 != 0) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "seek complete to startTime :%d", Integer.valueOf(i16));
            a0Var.f380354e.f380373o = 0;
            return;
        }
        a0Var.getClass();
        m2.j("MicroMsg.Audio.QQAudioPlayer", "_onSeekComplete", null);
        d0 d0Var = a0Var.f380354e;
        d0Var.o();
        if (d0Var.i()) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "seek end, send play event!", null);
            m2.j("MicroMsg.Audio.BaseAudioPlayer", "onResumeEvent", null);
            AudioPlayerEvent audioPlayerEvent = new AudioPlayerEvent();
            g0 g0Var = audioPlayerEvent.f51336g;
            g0Var.f212877a = 1;
            g0Var.f212880d = AssetExtension.SCENE_PLAY;
            g0Var.f212879c = d0Var.f380361c;
            g0Var.f212881e = d0Var.k();
            audioPlayerEvent.b(Looper.getMainLooper());
            f fVar = d0Var.f380429b;
            if (fVar != null) {
                ((l) fVar).a(d0Var.f380361c);
            }
        }
    }
}
