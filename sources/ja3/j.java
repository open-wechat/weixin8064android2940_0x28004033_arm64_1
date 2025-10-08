package ja3;

import android.media.AudioTrack;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.tav.core.AssetExtension;
import vn.i1;

/* loaded from: classes13.dex */
public class j extends com.tencent.mm.plugin.music.player.base.i {

    /* renamed from: d */
    public fo.c f278940d;

    /* renamed from: e */
    public i1 f278941e;

    /* renamed from: f */
    public AudioTrack f278942f;

    /* renamed from: g */
    public String f278943g;

    /* renamed from: h */
    public boolean f278944h = true;

    /* renamed from: i */
    public String f278945i = null;

    /* renamed from: j */
    public int f278946j = 0;

    /* renamed from: k */
    public int f278947k = 0;

    /* renamed from: l */
    public long f278948l = 0;

    /* renamed from: m */
    public long f278949m = 0;

    /* renamed from: n */
    public int f278950n = 0;

    /* renamed from: o */
    public final Runnable f278951o = new i(this);

    public static boolean l(j jVar) {
        jVar.getClass();
        m2.j("MicroMsg.Music.MMPlayer", "createAudioTrack", null);
        int i16 = jVar.f278947k == 1 ? 4 : 12;
        int minBufferSize = AudioTrack.getMinBufferSize(jVar.f278946j, i16, 2);
        if (((ca3.f) ka3.b.c(ca3.f.class)) != null) {
            jVar.f278942f = new sn.e(3, jVar.f278946j, i16, 2, minBufferSize, 1);
        } else {
            m2.e("MicroMsg.Music.MMPlayer", "mediaResService null", null);
        }
        if (jVar.f278942f == null) {
            m2.e("MicroMsg.Music.MMPlayer", "audioTrack is null, new AudioTrack", null);
            jVar.f278942f = new AudioTrack(3, jVar.f278946j, i16, 2, minBufferSize, 1);
        }
        AudioTrack audioTrack = jVar.f278942f;
        if (audioTrack != null && audioTrack.getState() == 1) {
            return true;
        }
        m2.e("MicroMsg.Music.MMPlayer", "audio track not initialized", null);
        AudioTrack audioTrack2 = jVar.f278942f;
        if (audioTrack2 != null) {
            try {
                audioTrack2.release();
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void m(j jVar) {
        jVar.getClass();
        try {
            AudioTrack audioTrack = jVar.f278942f;
            if (audioTrack != null) {
                audioTrack.flush();
                jVar.f278942f.release();
                jVar.f278942f = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMPlayer", e16, "releaseAudioTrack", new Object[0]);
        }
    }

    public static void n(j jVar) {
        jVar.getClass();
        try {
            fo.c cVar = jVar.f278940d;
            if (cVar != null) {
                cVar.g();
                jVar.f278940d = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMPlayer", e16, "releaseMediaExtractor", new Object[0]);
        }
    }

    public static void o(j jVar) {
        jVar.getClass();
        try {
            i1 i1Var = jVar.f278941e;
            if (i1Var != null) {
                i1Var.y();
                jVar.f278941e.q();
                jVar.f278941e = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMPlayer", e16, "releaseMediaCodec", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public int a() {
        return (int) (this.f278948l / 1000);
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public int b() {
        return (int) (this.f278949m / 1000);
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public String c() {
        return this.f278945i;
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public boolean d() {
        return !this.f278944h;
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public boolean e() {
        boolean z16;
        com.tencent.mm.plugin.music.player.base.o oVar = this.f141847c;
        synchronized (oVar) {
            z16 = oVar.f141848a == 3;
        }
        return z16;
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void f(boolean z16) {
        this.f141847c.f141848a = 4;
        this.f278944h = true;
        super.f(z16);
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void g() {
        m2.j("MicroMsg.Music.MMPlayer", "pause", null);
        if (!this.f278944h) {
            this.f141847c.f141848a = 2;
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void h() {
        boolean z16;
        m2.j("MicroMsg.Music.MMPlayer", AssetExtension.SCENE_PLAY, null);
        boolean z17 = !this.f278944h;
        if (!z17) {
            this.f278944h = false;
            ot4.d.b(this.f278951o, "music_player");
        } else if (z17) {
            com.tencent.mm.plugin.music.player.base.o oVar = this.f141847c;
            synchronized (oVar) {
                z16 = oVar.f141848a == 2;
            }
            if (z16) {
                oVar.f141848a = 3;
                q();
            }
        }
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void i(long j16) {
        this.f278940d.h(j16 * 1000, 2);
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void j(String str) {
        this.f278943g = str;
    }

    @Override // com.tencent.mm.plugin.music.player.base.i
    public void k() {
        boolean z16;
        m2.j("MicroMsg.Music.MMPlayer", "stop", null);
        this.f278944h = true;
        com.tencent.mm.plugin.music.player.base.o oVar = this.f141847c;
        synchronized (oVar) {
            z16 = oVar.f141848a == 2;
        }
        if (z16) {
            q();
        }
    }

    public void p(boolean z16) {
        this.f141847c.f141848a = 4;
        this.f278944h = true;
        if (this.f141845a != null) {
            x3.h(new com.tencent.mm.plugin.music.player.base.e(this, z16));
        }
    }

    public synchronized void q() {
        m2.j("MicroMsg.Music.MMPlayer", "sync notify", null);
        try {
            notify();
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMPlayer", e16, "syncNotify", new Object[0]);
        }
    }

    public synchronized void r() {
        boolean z16;
        while (true) {
            try {
                if (!(!this.f278944h)) {
                    break;
                }
                com.tencent.mm.plugin.music.player.base.o oVar = this.f141847c;
                synchronized (oVar) {
                    z16 = oVar.f141848a == 2;
                }
                if (!z16) {
                    break;
                }
                try {
                    m2.j("MicroMsg.Music.MMPlayer", "wait play", null);
                    wait();
                } catch (InterruptedException e16) {
                    m2.n("MicroMsg.Music.MMPlayer", e16, "waitPlay", new Object[0]);
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }
}
