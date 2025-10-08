package ja3;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import java.io.IOException;

/* loaded from: classes13.dex */
public class h extends com.tencent.mm.plugin.music.player.base.i {

    /* renamed from: d, reason: collision with root package name */
    public g f278935d;

    /* renamed from: e, reason: collision with root package name */
    public final MediaPlayer f278936e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f278937f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f278938g = false;

    public h() {
        if (((ca3.f) ka3.b.c(ca3.f.class)) != null) {
            this.f278936e = new sn.g();
        } else {
            m2.e("MicroMsg.Music.MMMediaPlayer", "mediaResService is null", null);
        }
        if (this.f278936e == null) {
            this.f278936e = new MediaPlayer();
        }
        this.f278936e.setAudioStreamType(3);
        this.f278936e.setOnCompletionListener(new c(this));
        this.f278936e.setOnSeekCompleteListener(new d(this));
        this.f278936e.setOnPreparedListener(new e(this));
        this.f278936e.setOnErrorListener(new f(this));
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public int a() {
        try {
            return this.f278936e.getCurrentPosition();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMMediaPlayer", e16, "getCurrentPos", new Object[0]);
            return 0;
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public int b() {
        try {
            return this.f278936e.getDuration();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMMediaPlayer", e16, "getDuration", new Object[0]);
            return 0;
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public String c() {
        return null;
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public boolean d() {
        return !this.f278937f;
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public boolean e() {
        try {
            return this.f278936e.isPlaying();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMMediaPlayer", e16, "setSourcePath", new Object[0]);
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void g() throws IllegalStateException {
        m2.j("MicroMsg.Music.MMMediaPlayer", "pause", null);
        if (!this.f278937f) {
            this.f278936e.pause();
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void h() throws IllegalStateException {
        m2.j("MicroMsg.Music.MMMediaPlayer", AssetExtension.SCENE_PLAY, null);
        boolean z16 = !this.f278937f;
        MediaPlayer mediaPlayer = this.f278936e;
        if (!z16) {
            try {
                mediaPlayer.prepareAsync();
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.MMMediaPlayer", e16, "prepareAsync", new Object[0]);
                return;
            }
        }
        try {
            if (mediaPlayer.isPlaying()) {
                return;
            }
            mediaPlayer.start();
        } catch (Exception e17) {
            m2.n("MicroMsg.Music.MMMediaPlayer", e17, "start", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void i(long j16) throws IllegalStateException {
        m2.j("MicroMsg.Music.MMMediaPlayer", "seek %d", Long.valueOf(j16));
        this.f278936e.seekTo((int) j16);
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void j(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        m2.j("MicroMsg.Music.MMMediaPlayer", "setSourcePath, sourcePath:%s", str);
        try {
            this.f278936e.setDataSource(str);
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMMediaPlayer", e16, "setSourcePath", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void k() throws IllegalStateException {
        m2.j("MicroMsg.Music.MMMediaPlayer", "stop", null);
        this.f278937f = true;
        MediaPlayer mediaPlayer = this.f278936e;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                mediaPlayer.release();
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.MMMediaPlayer", e16, "stop", new Object[0]);
            }
        }
        g gVar = this.f278935d;
        if (gVar != null) {
            gVar.f278933d = true;
            this.f278935d = null;
        }
        f(false);
    }
}
