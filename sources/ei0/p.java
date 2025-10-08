package ei0;

import android.graphics.SurfaceTexture;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f221464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(v0 v0Var, int i16) {
        super(1);
        this.f221463d = v0Var;
        this.f221464e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0 v0Var = this.f221463d;
        v0Var.f221486f.post(new o(v0Var, (SurfaceTexture) obj, this.f221464e));
        return oh5.f0.f319900a;
    }
}
