package mn2;

import android.graphics.SurfaceTexture;
import oh5.f0;

/* loaded from: classes10.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SurfaceTexture f305978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f305979e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(SurfaceTexture surfaceTexture, t tVar) {
        super(0);
        this.f305978d = surfaceTexture;
        this.f305979e = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTexture = this.f305978d;
        surfaceTexture.updateTexImage();
        t.a(this.f305979e, surfaceTexture.getTimestamp());
        return f0.f319900a;
    }
}
