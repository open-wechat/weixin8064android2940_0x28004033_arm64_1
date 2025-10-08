package od4;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class f0 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ k0 f318793a;

    public f0(k0 k0Var) {
        this.f318793a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
        long jCurrentTimeMillis = System.currentTimeMillis();
        k0 k0Var = this.f318793a;
        if (jCurrentTimeMillis - k0Var.f318810h > 5000) {
            k0Var.f318808f = 8;
        }
    }
}
