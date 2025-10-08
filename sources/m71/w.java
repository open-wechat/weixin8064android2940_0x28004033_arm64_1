package m71;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class w implements MediaPlayer.OnPreparedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f302996a;

    public w(d0 d0Var) {
        this.f302996a = d0Var;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        d0 d0Var = this.f302996a;
        d0Var.f302952a = 2;
        d0Var.G();
    }
}
