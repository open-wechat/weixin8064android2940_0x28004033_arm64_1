package r54;

import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f342611d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(a0 a0Var) {
        super(0);
        this.f342611d = a0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f342611d;
        return Integer.valueOf(s65.x.a(a0Var.s(), 32.0f) + oj.p(a0Var.s()));
    }
}
