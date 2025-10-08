package c24;

import java.util.List;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f19201d;

    /* renamed from: e */
    public final /* synthetic */ int f19202e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(b0 b0Var, int i16) {
        super(0);
        this.f19201d = b0Var;
        this.f19202e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f19201d;
        List list = b0Var.f19114n;
        int i16 = this.f19202e;
        list.remove(i16);
        ((j24.a1) b0Var.f19108e).a(i16);
        return oh5.f0.f319900a;
    }
}
