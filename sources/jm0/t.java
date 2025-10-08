package jm0;

import android.opengl.EGLExt;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f281006d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f281007e;

    public t(w wVar, long j16) {
        this.f281006d = wVar;
        this.f281007e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f281006d.f281026l) {
            m2.j("MicroMsg.X264TransImageReaderEncoder", "render gpu rgb2yuv, already stop", null);
            return;
        }
        if (this.f281006d.f281023i == null) {
            m2.j("MicroMsg.X264TransImageReaderEncoder", "render gpu rgb2yuv, rgb2yuvEGLEnvironment already relase", null);
            return;
        }
        m2.j("MicroMsg.X264TransImageReaderEncoder", "render gpu rgb2yuv, timestamp:" + this.f281007e, null);
        rm0.g gVar = this.f281006d.f281022h;
        if (gVar != null) {
            gVar.o();
        }
        um0.h hVar = this.f281006d.f281023i;
        EGLExt.eglPresentationTimeANDROID(hVar != null ? hVar.f374256a : null, hVar != null ? hVar.f374257b : null, this.f281007e);
        um0.g gVar2 = um0.i.f374260a;
        um0.h hVar2 = this.f281006d.f281023i;
        gVar2.v(hVar2 != null ? hVar2.f374256a : null, hVar2 != null ? hVar2.f374257b : null);
        this.f281006d.f281028n++;
    }
}
