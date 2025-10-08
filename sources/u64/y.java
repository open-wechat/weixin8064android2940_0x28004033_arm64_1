package u64;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f370387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f370388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(SurfaceTexture surfaceTexture, h0 h0Var) {
        super(0);
        this.f370387d = surfaceTexture;
        this.f370388e = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f370388e;
        SurfaceTexture surfaceTexture = this.f370387d;
        try {
            surfaceTexture.updateTexImage();
        } catch (Exception e16) {
            m2.n(h0Var.f370306a, e16, "updateTexImage error", new Object[0]);
        }
        h0.b(h0Var, surfaceTexture.getTimestamp());
        return oh5.f0.f319900a;
    }
}
