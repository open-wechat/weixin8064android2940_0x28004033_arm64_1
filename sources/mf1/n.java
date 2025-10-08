package mf1;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f304756d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f304757e;

    public n(o oVar, int i16) {
        this.f304756d = oVar;
        this.f304757e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f304756d;
        AudioManager audioManagerC = oVar.c();
        int i16 = this.f304757e;
        int streamMaxVolume = audioManagerC.getStreamMaxVolume(i16) / 3;
        int streamVolume = oVar.c().getStreamVolume(i16);
        if (streamVolume < streamMaxVolume) {
            sn.a.c(oVar.c(), i16, streamMaxVolume, 0);
        }
        m2.j("MicroMsg.VoIPAudioManager", "StreamType:" + i16 + "  current:" + streamVolume, null);
    }
}
