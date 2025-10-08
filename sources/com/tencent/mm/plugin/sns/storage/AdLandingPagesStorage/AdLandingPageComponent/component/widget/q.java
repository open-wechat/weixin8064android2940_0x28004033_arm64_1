package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget;

import android.media.MediaPlayer;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;

/* loaded from: classes13.dex */
public class q implements Runnable {

    /* renamed from: d */
    public MediaPlayer f155925d;

    /* renamed from: e */
    public int f155926e;

    /* renamed from: f */
    public double f155927f = -1.0d;

    /* renamed from: g */
    public final /* synthetic */ u f155928g;

    public q(u uVar, d dVar) {
        this.f155928g = uVar;
    }

    public final void a() throws IllegalStateException {
        SnsMethodCalculate.markStartTimeMs("stopPlayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
        m2.j("MicroMsg.SightPlayController", "stopPlayer", null);
        try {
            MediaPlayer mediaPlayer = this.f155925d;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.f155925d.release();
                this.f155925d = null;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SightPlayController", e16, "stop play sound error: %s", e16.getMessage());
            this.f155925d = null;
        }
        SnsMethodCalculate.markEndTimeMs("stopPlayer", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String str;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
        Object[] objArr = new Object[1];
        int i16 = this.f155926e;
        SnsMethodCalculate.markStartTimeMs("operationToString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
        if (i16 == 0) {
            SnsMethodCalculate.markEndTimeMs("operationToString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
            str = "stop";
        } else if (i16 == 1) {
            SnsMethodCalculate.markEndTimeMs("operationToString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
            str = "start";
        } else if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("operationToString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
            str = "pause";
        } else if (i16 == 3) {
            SnsMethodCalculate.markEndTimeMs("operationToString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
            str = "resume";
        } else if (i16 != 4) {
            SnsMethodCalculate.markEndTimeMs("operationToString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
            str = Platform.UNKNOWN;
        } else {
            SnsMethodCalculate.markEndTimeMs("operationToString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
            str = "seek";
        }
        objArr[0] = str;
        m2.j("MicroMsg.SightPlayController", "do play sound, operation %s", objArr);
        int i17 = this.f155926e;
        if (i17 == 0) {
            a();
        } else if (i17 == 1) {
            a();
            u uVar = this.f155928g;
            if (!x8.K0(u.j(uVar))) {
                try {
                    sn.g gVar = new sn.g();
                    this.f155925d = gVar;
                    gVar.setDisplay(null);
                    this.f155925d.reset();
                    this.f155925d.setDataSource(u.j(uVar));
                    this.f155925d.setAudioStreamType(3);
                    this.f155925d.setOnErrorListener(new p(this));
                    this.f155925d.prepare();
                    this.f155925d.start();
                } catch (Exception e16) {
                    m2.n("MicroMsg.SightPlayController", e16, "play sound error: %s", e16.getMessage());
                    m2.e("MicroMsg.SightPlayController", "on Exception: play %s ERROR!!", u.j(uVar));
                    uVar.s();
                    if (u.o(uVar) != null) {
                        ((x) u.o(uVar)).a(uVar, -1);
                    }
                }
            }
        } else if (i17 == 2) {
            try {
                MediaPlayer mediaPlayer = this.f155925d;
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    this.f155925d.pause();
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.SightPlayController", e17, "pause sound error: %s", e17.getMessage());
                a();
            }
        } else if (i17 == 3) {
            try {
                MediaPlayer mediaPlayer2 = this.f155925d;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.start();
                }
            } catch (Exception e18) {
                m2.n("MicroMsg.SightPlayController", e18, "pause sound error: %s", e18.getMessage());
                a();
            }
        } else if (i17 == 4) {
            try {
                m2.j("MicroMsg.SightPlayController", "soundplayer seek %f", Double.valueOf(this.f155927f));
                this.f155925d.seekTo((int) (this.f155927f * 1000.0d));
            } catch (Exception e19) {
                m2.n("MicroMsg.SightPlayController", e19, "seek sound error: %s", e19.getMessage());
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.AdlandingSightPlayController$PlaySoundJob");
    }
}
