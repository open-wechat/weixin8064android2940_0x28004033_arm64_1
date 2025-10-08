package u64;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* loaded from: classes13.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f370385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f370386e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(SurfaceTexture surfaceTexture, h0 h0Var) {
        super(0);
        this.f370385d = surfaceTexture;
        this.f370386e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f370386e;
        SurfaceTexture surfaceTexture = this.f370385d;
        if (surfaceTexture != null) {
            h0Var.f370312g = um0.g.l(um0.i.f374260a, new Surface(surfaceTexture), null, 0, 0, null, 28, null);
        } else {
            h0Var.f370312g = um0.g.m(um0.i.f374260a, null, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
