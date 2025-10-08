package ja3;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class e implements MediaPlayer.OnPreparedListener {

    /* renamed from: a */
    public final /* synthetic */ h f278931a;

    public e(h hVar) {
        this.f278931a = hVar;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        h hVar = this.f278931a;
        if (hVar.f278936e != null) {
            m2.j("MicroMsg.Music.MMMediaPlayer", "onPrepared", null);
            try {
                hVar.f278936e.start();
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.MMMediaPlayer", e16, "start", new Object[0]);
            }
            hVar.f278937f = false;
            if (hVar.f141845a != null) {
                x3.h(new com.tencent.mm.plugin.music.player.base.f(hVar));
            }
            g gVar = hVar.f278935d;
            if (gVar != null) {
                gVar.f278933d = true;
            }
            g gVar2 = new g(hVar, null);
            hVar.f278935d = gVar2;
            gVar2.f278933d = false;
            ot4.d.b(gVar2, "music_play_progress_runnable");
        }
    }
}
