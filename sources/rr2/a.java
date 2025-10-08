package rr2;

import io.flutter.view.TextureRegistry;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f348719a;

    /* renamed from: b, reason: collision with root package name */
    public final TextureRegistry.SurfaceTextureEntry f348720b;

    /* renamed from: c, reason: collision with root package name */
    public final tr2.c f348721c;

    /* renamed from: d, reason: collision with root package name */
    public int f348722d;

    /* renamed from: e, reason: collision with root package name */
    public int f348723e;

    /* renamed from: f, reason: collision with root package name */
    public int f348724f;

    public a(long j16, TextureRegistry.SurfaceTextureEntry flutterTexture, tr2.c voipSurfaceTexture, int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        i16 = (i19 & 8) != 0 ? 0 : i16;
        i17 = (i19 & 16) != 0 ? 0 : i17;
        i18 = (i19 & 32) != 0 ? 0 : i18;
        o.g(flutterTexture, "flutterTexture");
        o.g(voipSurfaceTexture, "voipSurfaceTexture");
        this.f348719a = j16;
        this.f348720b = flutterTexture;
        this.f348721c = voipSurfaceTexture;
        this.f348722d = i16;
        this.f348723e = i17;
        this.f348724f = i18;
    }
}
