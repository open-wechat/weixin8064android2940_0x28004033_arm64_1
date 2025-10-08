package xj2;

import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class o2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ p2 f424209d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(p2 p2Var) {
        super(0);
        this.f424209d = p2Var;
    }

    @Override // di5.a
    public Object invoke() {
        p2 p2Var = this.f424209d;
        return new n2(p2Var.f424214m, new WeakReference(p2Var));
    }
}
