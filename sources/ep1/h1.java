package ep1;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class h1 implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f222767a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer.OnErrorListener f222768b;

    public h1(MediaPlayer mediaPlayer, MediaPlayer.OnErrorListener onErrorListener) {
        this.f222767a = mediaPlayer;
        this.f222768b = onErrorListener;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "onError, what: %d, extra: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
            } catch (Exception unused) {
            }
        }
        MediaPlayer mediaPlayer2 = this.f222767a;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        MediaPlayer.OnErrorListener onErrorListener = this.f222768b;
        if (onErrorListener == null) {
            return false;
        }
        onErrorListener.onError(mediaPlayer, i16, i17);
        return false;
    }
}
