package od4;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class e0 implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ k0 f318784a;

    public e0(k0 k0Var) {
        this.f318784a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        this.f318784a.f318808f = 1;
        m2.s("MicroMsg.RingPlayer", "RingPlayer startPlayCustomRing MediaPlayer onError, what: " + i16 + ":extra:" + i17, null);
        return false;
    }
}
