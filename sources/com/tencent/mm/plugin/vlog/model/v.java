package com.tencent.mm.plugin.vlog.model;

import android.opengl.EGLExt;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f165678d;

    /* renamed from: e */
    public final /* synthetic */ long f165679e;

    public v(w wVar, long j16) {
        this.f165678d = wVar;
        this.f165679e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f165678d;
        Object obj = wVar.f165702w;
        long j16 = this.f165679e;
        synchronized (obj) {
            if (wVar.f165695p != null && wVar.f165694o != null) {
                m2.j("MicroMsg.CompositionSoftwareEncoder", "render gpu rgb2yuv, timestamp:" + j16, null);
                rm0.g gVar = wVar.f165694o;
                if (gVar != null) {
                    gVar.o();
                }
                um0.h hVar = wVar.f165695p;
                EGLExt.eglPresentationTimeANDROID(hVar != null ? hVar.f374256a : null, hVar != null ? hVar.f374257b : null, j16 * 1000);
                um0.g gVar2 = um0.i.f374260a;
                um0.h hVar2 = wVar.f165695p;
                gVar2.v(hVar2 != null ? hVar2.f374256a : null, hVar2 != null ? hVar2.f374257b : null);
                wVar.f165704y++;
            }
        }
    }
}
