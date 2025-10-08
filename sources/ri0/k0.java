package ri0;

import android.graphics.SurfaceTexture;

/* loaded from: classes13.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l0 f346197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var) {
        super(0);
        this.f346197d = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SurfaceTexture surfaceTextureB;
        l0 l0Var = this.f346197d;
        in0.d dVar = l0Var.f346179m;
        if (dVar != null && (surfaceTextureB = dVar.b()) != null) {
            surfaceTextureB.updateTexImage();
        }
        in0.d dVar2 = l0Var.f346179m;
        if (dVar2 != null) {
            dVar2.d(null);
        }
        return oh5.f0.f319900a;
    }
}
