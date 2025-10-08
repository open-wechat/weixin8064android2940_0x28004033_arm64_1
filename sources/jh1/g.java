package jh1;

import com.tencent.wechat.aff.affroam.n1;

/* loaded from: classes7.dex */
public final class g implements n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f279964a;

    public g(f0 f0Var) {
        this.f279964a = f0Var;
    }

    @Override // com.tencent.wechat.aff.affroam.n1
    public final void complete(int i16) {
        boolean z16 = i16 == 0;
        rd5.u0 u0Var = rd5.t0.f344539d;
        f0 f0Var = this.f279964a;
        ((rd5.t0) u0Var).q(new f(z16, f0Var), f0Var.n());
    }
}
