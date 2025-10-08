package m71;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class c0 implements MediaPlayer.OnBufferingUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f302971a;

    public c0(d0 d0Var) {
        this.f302971a = d0Var;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i16) {
        this.f302971a.A(i16);
    }
}
