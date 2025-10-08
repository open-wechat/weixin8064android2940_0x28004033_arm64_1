package m71;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class a0 implements MediaPlayer.OnSeekCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f302968a;

    public a0(d0 d0Var) {
        this.f302968a = d0Var;
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        this.f302968a.H();
    }
}
