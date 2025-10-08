package t42;

import wq4.w26;

/* loaded from: classes2.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w26 f361137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(w26 w26Var) {
        super(1);
        this.f361137d = w26Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w26 w26Var = (w26) obj;
        w26 w26Var2 = this.f361137d;
        return Boolean.valueOf(w26Var2 != null && w26Var.getInteger(2) == w26Var2.getInteger(2));
    }
}
