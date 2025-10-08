package com.tencent.mm.plugin.sns.ui.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.u3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.h;
import h63.b;
import h63.j;
import h63.n;

/* loaded from: classes13.dex */
public class SnsVideoPlayTextureView extends VideoPlayerTextureView {
    public final Object K;

    public SnsVideoPlayTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = new Object();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
    public void F(SurfaceTexture surfaceTexture, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("handleOnSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        m2.j("MicroMsg.Sns.SnsVideoPlayTextureView", "%d surface[%d] available [%d, %d] pauseByDestroyed[%b]", Integer.valueOf(hashCode()), Integer.valueOf(surfaceTexture.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(this.D));
        try {
            C();
            Surface surface = new Surface(surfaceTexture);
            this.f181015t = surface;
            j jVar = this.f181008m;
            if (jVar == null || !this.f181012q) {
                H();
            } else {
                jVar.b(surface);
                if (h.c(23)) {
                    if (this.D) {
                        this.f181008m.n();
                    } else {
                        this.E = true;
                        this.f181016u = 0L;
                        this.f181008m.k(true);
                        this.f181008m.n();
                    }
                } else if (this.D) {
                    a(this.f181008m.c(), true);
                } else {
                    a(this.f181008m.c(), false);
                }
                this.D = false;
            }
            J();
            u3 u3Var = this.f181021z;
            if (u3Var != null) {
                u3Var.l();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Sns.SnsVideoPlayTextureView", e16, "onSurfaceTextureAvailable failed", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("handleOnSurfaceTextureAvailable", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
    public void G(SurfaceTexture surfaceTexture) {
        SnsMethodCalculate.markStartTimeMs("handleOnSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        if (h.c(23) && this.E && this.f181016u > 0) {
            j jVar = this.f181008m;
            if (jVar != null) {
                jVar.f();
                this.f181008m.k(this.f181013r);
            }
            this.E = false;
        }
        if (this.f181016u > 0 && this.f181019x != null) {
            m2.j("MicroMsg.Sns.SnsVideoPlayTextureView", "%d notify surface update", Integer.valueOf(hashCode()));
            this.f181019x.q();
            this.f181019x = null;
        }
        this.f181016u = System.currentTimeMillis();
        SnsMethodCalculate.markEndTimeMs("handleOnSurfaceTextureUpdated", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
    public void H() {
        SnsMethodCalculate.markStartTimeMs("openVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        m2.j("MicroMsg.Sns.SnsVideoPlayTextureView", "%d open video [%s]", Integer.valueOf(hashCode()), this.f181007i);
        synchronized (this.K) {
            try {
                j jVar = this.f181008m;
                if (jVar != null) {
                    jVar.f259376g = null;
                    jVar.o();
                    this.f181008m.h();
                    this.f181008m = null;
                }
                if (x8.K0(this.f181007i)) {
                    m2.s("MicroMsg.Sns.SnsVideoPlayTextureView", "%d open video but path is null.", Integer.valueOf(hashCode()));
                    SnsMethodCalculate.markEndTimeMs("openVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                    return;
                }
                try {
                    this.f181012q = false;
                    j jVar2 = new j(Looper.getMainLooper(), false, 0);
                    this.f181008m = jVar2;
                    jVar2.m(this.f181007i);
                    j jVar3 = this.f181008m;
                    b bVar = this.A;
                    if (bVar != null) {
                        n nVar = jVar3.f259375f;
                        if (nVar != null) {
                            nVar.f259396l.f259354g = bVar;
                        }
                    } else {
                        jVar3.getClass();
                    }
                    this.f181008m.l(this.B);
                    this.f181008m.j(this.C);
                    j jVar4 = this.f181008m;
                    jVar4.f259376g = this.H;
                    Surface surface = this.f181015t;
                    if (surface != null) {
                        n nVar2 = jVar4.f259375f;
                        m2.j("MicroMsg.VideoPlayerImpl", "%s set surface[%d] ", nVar2.a(), Integer.valueOf(surface.hashCode()));
                        nVar2.f259396l.f259403w = surface;
                    }
                    this.f181008m.f259375f.f259396l.getClass();
                    if (this.f181015t != null || this.f181017v) {
                        this.f181008m.g();
                    }
                    SnsMethodCalculate.markEndTimeMs("openVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                } catch (Exception e16) {
                    m2.n("MicroMsg.Sns.SnsVideoPlayTextureView", e16, "prepare async error %s", e16.getMessage());
                    r3 r3Var = this.f181018w;
                    if (r3Var != null) {
                        r3Var.onError(-1, -1);
                    }
                    SnsMethodCalculate.markEndTimeMs("openVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("openVideo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                throw th6;
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        SnsMethodCalculate.markStartTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        synchronized (this.K) {
            try {
                a(d16, true);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("seekTo", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        synchronized (this.K) {
            try {
                super.pause();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setMute", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        synchronized (this.K) {
            try {
                super.setMute(z16);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setMute", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        SnsMethodCalculate.markStartTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        super.setVideoPath(str);
        SnsMethodCalculate.markEndTimeMs("setVideoPath", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() {
        boolean zStart;
        SnsMethodCalculate.markStartTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        synchronized (this.K) {
            try {
                zStart = super.start();
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("start", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        return zStart;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
        synchronized (this.K) {
            try {
                SnsMethodCalculate.markStartTimeMs("access$001", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                super.stop();
                SnsMethodCalculate.markEndTimeMs("access$001", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.video.SnsVideoPlayTextureView");
    }

    public SnsVideoPlayTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = new Object();
    }
}
