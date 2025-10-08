package ja3;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class f implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ h f278932a;

    public f(h hVar) {
        this.f278932a = hVar;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        m2.e("MicroMsg.Music.MMMediaPlayer", "onError, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        h hVar = this.f278932a;
        hVar.f278938g = true;
        if (hVar.f141845a != null) {
            x3.h(new com.tencent.mm.plugin.music.player.base.e(hVar, false));
        }
        return false;
    }
}
