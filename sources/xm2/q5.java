package xm2;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerPostProcessor$CachedSurface;

/* loaded from: classes13.dex */
public final class q5 {

    /* renamed from: a */
    public final long f425127a;

    /* renamed from: b */
    public final SurfaceTexture f425128b;

    /* renamed from: c */
    public final FinderThumbPlayerPostProcessor$CachedSurface f425129c;

    /* renamed from: d */
    public di5.a f425130d;

    public q5(long j16, int i16, Handler handler) {
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f425127a = j16;
        SurfaceTexture surfaceTexture = new SurfaceTexture(i16);
        surfaceTexture.setOnFrameAvailableListener(new p5(this), handler);
        this.f425128b = surfaceTexture;
        this.f425129c = new FinderThumbPlayerPostProcessor$CachedSurface(surfaceTexture);
    }
}
