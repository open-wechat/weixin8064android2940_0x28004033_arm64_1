package com.tencent.mm.plugin.sight.decode.model;

import android.media.MediaPlayer;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;

/* loaded from: classes4.dex */
public class p implements Runnable {

    /* renamed from: d */
    public MediaPlayer f152685d;

    /* renamed from: e */
    public int f152686e;

    /* renamed from: f */
    public double f152687f = -1.0d;

    /* renamed from: g */
    public final /* synthetic */ s f152688g;

    public p(s sVar, b bVar) {
        this.f152688g = sVar;
    }

    public final void a() throws IllegalStateException {
        m2.j("MicroMsg.SightPlayController", "stopPlayer", null);
        try {
            MediaPlayer mediaPlayer = this.f152685d;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.f152685d.release();
                this.f152685d = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SightPlayController", e16, "stop play sound error: %s", e16.getMessage());
            this.f152685d = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Object[] objArr = new Object[1];
        int i16 = this.f152686e;
        objArr[0] = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? Platform.UNKNOWN : "seek" : "resume" : "pause" : "start" : "stop";
        m2.j("MicroMsg.SightPlayController", "do play sound, operation %s", objArr);
        int i17 = this.f152686e;
        if (i17 == 0) {
            a();
            return;
        }
        if (i17 == 1) {
            a();
            if (x8.K0(this.f152688g.f152695c)) {
                return;
            }
            try {
                sn.g gVar = new sn.g();
                this.f152685d = gVar;
                gVar.setDisplay(null);
                this.f152685d.reset();
                this.f152685d.setDataSource(w6.i(this.f152688g.f152695c, false));
                this.f152685d.setAudioStreamType(3);
                this.f152685d.setOnErrorListener(new o(this));
                this.f152685d.prepare();
                this.f152685d.start();
                return;
            } catch (Exception e16) {
                m2.n("MicroMsg.SightPlayController", e16, "play sound error: %s", e16.getMessage());
                m2.e("MicroMsg.SightPlayController", "on Exception: play %s ERROR!!", this.f152688g.f152695c);
                this.f152688g.c();
                if (this.f152688g.F != null) {
                    this.f152688g.F.a(this.f152688g, -1);
                    return;
                }
                return;
            }
        }
        if (i17 == 2) {
            try {
                MediaPlayer mediaPlayer = this.f152685d;
                if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                    return;
                }
                this.f152685d.pause();
                return;
            } catch (Exception e17) {
                m2.n("MicroMsg.SightPlayController", e17, "pause sound error: %s", e17.getMessage());
                a();
                return;
            }
        }
        if (i17 != 3) {
            if (i17 != 4) {
                return;
            }
            try {
                m2.j("MicroMsg.SightPlayController", "soundplayer seek %f", Double.valueOf(this.f152687f));
                this.f152685d.seekTo((int) (this.f152687f * 1000.0d));
                return;
            } catch (Exception e18) {
                m2.n("MicroMsg.SightPlayController", e18, "seek sound error: %s", e18.getMessage());
                return;
            }
        }
        try {
            MediaPlayer mediaPlayer2 = this.f152685d;
            if (mediaPlayer2 != null) {
                mediaPlayer2.start();
            }
        } catch (Exception e19) {
            m2.n("MicroMsg.SightPlayController", e19, "pause sound error: %s", e19.getMessage());
            a();
        }
    }
}
