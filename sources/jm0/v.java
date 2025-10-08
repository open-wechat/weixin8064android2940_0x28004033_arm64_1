package jm0;

import android.media.ImageReader;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f281009d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageReader f281010e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ um0.h f281011f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f281012g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f281013h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f281014i;

    public v(w wVar, ImageReader imageReader, um0.h hVar, int i16, int i17, int i18) {
        this.f281009d = wVar;
        this.f281010e = imageReader;
        this.f281011f = hVar;
        this.f281012g = i16;
        this.f281013h = i17;
        this.f281014i = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        um0.g gVar = um0.i.f374260a;
        Surface surface = this.f281010e.getSurface();
        um0.h hVar = this.f281011f;
        um0.h hVarL = um0.g.l(gVar, surface, null, 0, 0, hVar.f374258c, 14, null);
        w wVar = this.f281009d;
        wVar.f281023i = hVarL;
        wVar.f281022h = new rm0.g(0, 0, 0, 0, 1, 15, null);
        rm0.g gVar2 = wVar.f281022h;
        if (gVar2 != null) {
            gVar2.u(wVar.f281024j, wVar.f281025k);
        }
        rm0.g gVar3 = wVar.f281022h;
        int i16 = this.f281012g;
        if (gVar3 != null) {
            gVar3.U = i16;
        }
        int i17 = this.f281014i;
        int i18 = this.f281013h;
        if (gVar3 != null) {
            gVar3.w(i18, i17);
        }
        m2.j("MicroMsg.X264TransImageReaderEncoder", "create rgb2yuvEGLEnvironment:" + wVar.f281023i + ", shareEGLContext:" + hVar.f374258c + ", texId:" + i16 + ", texSize:[" + i18 + ", " + i17 + ']', null);
    }
}
