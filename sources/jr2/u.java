package jr2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f283219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f283220e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(k0 k0Var, long j16) {
        super(0);
        this.f283219d = k0Var;
        this.f283220e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        k0 k0Var = this.f283219d;
        m2.j(k0Var.f283171g, "setOnBufferingStartListener", null);
        ah0.v.V(new t(this.f283220e, k0Var));
        return oh5.f0.f319900a;
    }
}
