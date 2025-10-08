package m71;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class y implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f302998a;

    public y(d0 d0Var) {
        this.f302998a = d0Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        d0 d0Var = this.f302998a;
        d0Var.f302952a = 6;
        d0Var.B();
    }
}
