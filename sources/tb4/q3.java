package tb4;

/* loaded from: classes7.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a4 f363288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(a4 a4Var) {
        super(1);
        this.f363288d = a4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            a4 a4Var = this.f363288d;
            boolean z16 = a4Var.f363035r;
            di5.l lVar = a4Var.f363037t;
            if (z16) {
                if (lVar != null) {
                    ((t3) lVar).invoke(a4Var.f363032o.get(a4Var.f363036s));
                }
            } else if (lVar != null) {
                ((t3) lVar).invoke(Float.valueOf(a4Var.f363034q));
            }
        }
        return oh5.f0.f319900a;
    }
}
