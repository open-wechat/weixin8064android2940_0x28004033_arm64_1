package m71;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class b0 implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f302970a;

    public b0(d0 d0Var) {
        this.f302970a = d0Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        return this.f302970a.D(i16, i17);
    }
}
