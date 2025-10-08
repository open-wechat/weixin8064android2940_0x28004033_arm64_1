package be3;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public final class d implements MediaPlayer.OnPreparedListener {

    /* renamed from: a, reason: collision with root package name */
    public static final d f14724a = new d();

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        mediaPlayer.start();
        mediaPlayer.setLooping(true);
    }
}
