package ep1;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class b1 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f222676a;

    public b1(l1 l1Var) {
        this.f222676a = l1Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play done", null);
        l1 l1Var = this.f222676a;
        l1Var.f222794g = false;
        l1Var.f222792e = null;
        l1.b(l1Var);
        if (l1Var.f222793f.isEmpty()) {
            l1.o();
        } else {
            l1Var.y();
        }
    }
}
