package jr2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f283208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f283209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(k0 k0Var, long j16) {
        super(0);
        this.f283208d = k0Var;
        this.f283209e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f283208d;
        m2.j(k0Var.f283171g, "setOnBufferingEndListener", null);
        ah0.v.V(new q(this.f283209e, k0Var));
        return oh5.f0.f319900a;
    }
}
