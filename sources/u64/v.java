package u64;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f370381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f370382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ um0.h f370383f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(h0 h0Var, SurfaceTexture surfaceTexture, um0.h hVar) {
        super(0);
        this.f370381d = h0Var;
        this.f370382e = surfaceTexture;
        this.f370383f = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        um0.h hVar;
        h0 h0Var = this.f370381d;
        SurfaceTexture surfaceTexture = h0Var.f370309d;
        String str = h0Var.f370306a;
        if (surfaceTexture != null && (hVar = h0Var.f370312g) != null) {
            m2.j(str, "do detachSurface", null);
            um0.g gVar = um0.i.f374260a;
            EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
            kotlin.jvm.internal.o.f(EGL_NO_SURFACE, "EGL_NO_SURFACE");
            gVar.n(hVar, EGL_NO_SURFACE);
            hVar.f374257b = EGL14.EGL_NO_SURFACE;
        }
        StringBuilder sb6 = new StringBuilder("do attachSurface:");
        SurfaceTexture surfaceTexture2 = this.f370382e;
        sb6.append(surfaceTexture2.hashCode());
        m2.j(str, sb6.toString(), null);
        h0Var.f370309d = surfaceTexture2;
        um0.g gVar2 = um0.i.f374260a;
        um0.h hVar2 = this.f370383f;
        h0Var.f370312g = gVar2.h(hVar2.f374258c, hVar2.f374256a, new Surface(surfaceTexture2));
        return oh5.f0.f319900a;
    }
}
