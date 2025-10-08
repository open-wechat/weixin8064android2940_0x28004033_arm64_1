package od4;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class g0 implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ k0 f318795a;

    public g0(k0 k0Var) {
        this.f318795a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        if (mediaPlayer == null) {
            return false;
        }
        mediaPlayer.release();
        this.f318795a.f318808f = 5;
        m2.s("MicroMsg.RingPlayer", "RingPlayer playSound :onError", mediaPlayer, Integer.valueOf(i16), Integer.valueOf(i17));
        return false;
    }
}
