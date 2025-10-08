package ei0;

import android.graphics.SurfaceTexture;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(v0 v0Var) {
        super(1);
        this.f221473d = v0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        v0 v0Var = this.f221473d;
        v0Var.f221499r.b(surfaceTexture, v0Var.J());
        return oh5.f0.f319900a;
    }
}
