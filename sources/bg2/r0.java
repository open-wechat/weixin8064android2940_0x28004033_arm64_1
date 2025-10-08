package bg2;

import com.tencent.mm.plugin.finder.assist.n3;

/* loaded from: classes9.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f15615d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(v0 v0Var) {
        super(0);
        this.f15615d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zD = n3.f96932a.d();
        v0 v0Var = this.f15615d;
        v0Var.f15660z = false;
        ah0.v.V(new q0(zD, v0Var));
        return oh5.f0.f319900a;
    }
}
