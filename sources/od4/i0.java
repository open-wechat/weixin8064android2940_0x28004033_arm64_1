package od4;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class i0 implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f318797a;

    public i0(k0 k0Var) {
        this.f318797a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        if (mediaPlayer == null) {
            return false;
        }
        mediaPlayer.release();
        this.f318797a.f318808f = 5;
        m2.s("MicroMsg.RingPlayer", "RingPlayer playSound :onError", mediaPlayer, Integer.valueOf(i16), Integer.valueOf(i17));
        return false;
    }
}
