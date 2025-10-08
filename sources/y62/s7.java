package y62;

import wq4.wo1;

/* loaded from: classes.dex */
public final class s7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ t7 f431680d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(t7 t7Var) {
        super(2);
        this.f431680d = t7Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        wo1 wo1Var = (wo1) obj;
        wo1 wo1Var2 = (wo1) obj2;
        this.f431680d.getClass();
        boolean z16 = false;
        if (wo1Var == null || wo1Var2 == null ? !(wo1Var != null || wo1Var2 != null) : !(wo1Var.getBoolean(0) != wo1Var2.getBoolean(0) || wo1Var.getLong(3) != wo1Var2.getLong(3) || wo1Var.getLong(4) != wo1Var2.getLong(4))) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
