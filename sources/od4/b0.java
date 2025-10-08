package od4;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class b0 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f318771a;

    public b0(k0 k0Var) {
        this.f318771a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        k0 k0Var = this.f318771a;
        if (jCurrentTimeMillis - k0Var.f318809g > 70000) {
            k0Var.f318808f = 4;
        }
    }
}
