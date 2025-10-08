package f1;

import java.util.List;

/* loaded from: classes12.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f224949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c5 c5Var) {
        super(1);
        this.f224949d = c5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        List it = (List) obj;
        kotlin.jvm.internal.o.g(it, "it");
        d5 d5Var = this.f224949d.f224979g;
        if (d5Var != null) {
            it.add(d5Var.f225005a);
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
