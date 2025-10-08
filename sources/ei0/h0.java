package ei0;

import android.graphics.SurfaceTexture;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f221408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f221409e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(v0 v0Var, String str) {
        super(1);
        this.f221408d = v0Var;
        this.f221409e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0 v0Var = this.f221408d;
        v0Var.f221486f.post(new g0(v0Var, (SurfaceTexture) obj, this.f221409e));
        return oh5.f0.f319900a;
    }
}
