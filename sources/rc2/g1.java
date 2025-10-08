package rc2;

import wq4.jx1;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f344202d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(j1 j1Var) {
        super(2);
        this.f344202d = j1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        jx1 jx1Var = (jx1) obj;
        jx1 jx1Var2 = (jx1) obj2;
        this.f344202d.getClass();
        boolean z16 = true;
        if (jx1Var == null || jx1Var2 == null ? jx1Var != null || jx1Var2 != null : jx1Var.getLong(0) != jx1Var2.getLong(0) || jx1Var.getInteger(1) != jx1Var2.getInteger(1)) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
