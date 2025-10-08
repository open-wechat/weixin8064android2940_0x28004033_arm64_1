package sb0;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb0.q0 f354274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(tb0.q0 q0Var) {
        super(2);
        this.f354274d = q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String status = (String) obj;
        kotlin.jvm.internal.o.g(status, "status");
        boolean zB = kotlin.jvm.internal.o.b(status, "dismiss");
        oh5.f0 f0Var = oh5.f0.f319900a;
        tb0.q0 q0Var = this.f354274d;
        if (zB) {
            if (q0Var != null) {
                q0Var.onDismiss();
                return f0Var;
            }
        } else {
            if (!kotlin.jvm.internal.o.b(status, "enter")) {
                return f0Var;
            }
            if (q0Var != null) {
                q0Var.onEnter();
                return f0Var;
            }
        }
        return null;
    }
}
