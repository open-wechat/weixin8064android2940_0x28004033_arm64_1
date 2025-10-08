package cc2;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(p8 p8Var) {
        super(2);
        this.f22438d = p8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        d7 d7Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        if (zBooleanValue) {
            p8 p8Var = this.f22438d;
            e8 e8Var = p8Var.f22525f;
            if (e8Var != null && (d7Var = e8Var.f22200a) != null) {
                d72.y.f208552a.f(((m8) d7Var).f22446a.getStore());
            }
            p8Var.j(aj0.b.f3742b4, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Qb(1, 0);
        }
        return oh5.f0.f319900a;
    }
}
