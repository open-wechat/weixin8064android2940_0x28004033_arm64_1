package af1;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes5.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f2862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f2863e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar, di5.l lVar) {
        super(1);
        this.f2862d = sVar;
        this.f2863e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        m2.j(this.f2862d.f2873f, "replaceCallback#setupWebGLExtTextureIfNeed, extTexture: " + surfaceTexture, null);
        this.f2862d.f2883s = surfaceTexture;
        if (surfaceTexture != null) {
            this.f2863e.invoke(surfaceTexture);
        }
        return f0.f319900a;
    }
}
