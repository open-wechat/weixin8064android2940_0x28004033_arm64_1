package com.tencent.mm.plugin.vlog.model;

import android.media.ImageReader;
import android.media.MediaFormat;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.decoder.RenderContext;

/* loaded from: classes13.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ImageReader f165656d;

    /* renamed from: e */
    public final /* synthetic */ w f165657e;

    public u(ImageReader imageReader, w wVar) {
        this.f165656d = imageReader;
        this.f165657e = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar;
        try {
            try {
                if (this.f165656d.getSurface().isValid()) {
                    w wVar2 = this.f165657e;
                    um0.g gVar = um0.i.f374260a;
                    Surface surface = this.f165656d.getSurface();
                    RenderContext renderContext = this.f165657e.f165681b;
                    wVar2.f165695p = um0.g.l(gVar, surface, null, 0, 0, renderContext != null ? renderContext.eglContext() : null, 14, null);
                    w wVar3 = this.f165657e;
                    rm0.g gVar2 = new rm0.g(0, 0, 0, 0, 1, 15, null);
                    w wVar4 = this.f165657e;
                    MediaFormat mediaFormat = wVar4.f165686g;
                    if (mediaFormat != null && mediaFormat.containsKey("color-range")) {
                        MediaFormat mediaFormat2 = wVar4.f165686g;
                        gVar2.V = mediaFormat2 != null && mediaFormat2.getInteger("color-range") == 1;
                        gVar2.x();
                    } else {
                        m2.s("MicroMsg.CompositionSoftwareEncoder", "initRgb2YuvImageReader: do not containsKey KEY_COLOR_RANGE ", null);
                    }
                    MediaFormat mediaFormat3 = wVar4.f165686g;
                    if (mediaFormat3 != null && mediaFormat3.containsKey("color-standard")) {
                        MediaFormat mediaFormat4 = wVar4.f165686g;
                        gVar2.W = mediaFormat4 != null && mediaFormat4.getInteger("color-standard") == 1;
                        gVar2.x();
                    } else {
                        m2.s("MicroMsg.CompositionSoftwareEncoder", "initRgb2YuvImageReader: do not containsKey KEY_COLOR_STANDARD ", null);
                    }
                    m2.j("MicroMsg.CompositionSoftwareEncoder", "initRgb2YuvImageReader: trans is fullRange " + gVar2.V + ", is yuv709 " + gVar2.W, null);
                    wVar3.f165694o = gVar2;
                    w wVar5 = this.f165657e;
                    rm0.g gVar3 = wVar5.f165694o;
                    if (gVar3 != null) {
                        gVar3.u(wVar5.f165697r, wVar5.f165698s);
                    }
                    StringBuilder sb6 = new StringBuilder("create rgb2yuvEGLEnvironment:");
                    sb6.append(this.f165657e.f165695p);
                    sb6.append(", shareEGLContext:");
                    RenderContext renderContext2 = this.f165657e.f165681b;
                    sb6.append(renderContext2 != null ? renderContext2.eglContext() : null);
                    m2.j("MicroMsg.CompositionSoftwareEncoder", sb6.toString(), null);
                } else {
                    m2.e("MicroMsg.CompositionSoftwareEncoder", "create rgb2yuvEGLEnvironment error surface invalid", null);
                }
                this.f165657e.f165693n = true;
                wVar = this.f165657e;
            } catch (Exception e16) {
                m2.n("MicroMsg.CompositionSoftwareEncoder", e16, "configure imageReader render error", new Object[0]);
                this.f165657e.f165693n = false;
                wVar = this.f165657e;
            }
            wVar.f165696q.open();
        } catch (Throwable th6) {
            this.f165657e.f165696q.open();
            throw th6;
        }
    }
}
