package ep1;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class i1 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f222772a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer f222773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaPlayer.OnCompletionListener f222774c;

    public i1(String str, MediaPlayer mediaPlayer, MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f222772a = str;
        this.f222773b = mediaPlayer;
        this.f222774c = onCompletionListener;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(mediaPlayer == null ? -1 : mediaPlayer.hashCode());
        objArr[1] = this.f222772a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "play completion mp:%d  path:%s", objArr);
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        MediaPlayer mediaPlayer2 = this.f222773b;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
        MediaPlayer.OnCompletionListener onCompletionListener = this.f222774c;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion(mediaPlayer);
        }
    }
}
