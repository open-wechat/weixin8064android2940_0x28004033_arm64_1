package d94;

import java.util.Iterator;

/* loaded from: classes14.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i0 f209274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(i0 i0Var) {
        super(1);
        this.f209274d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b0 it = (b0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i0 i0Var = this.f209274d;
        Iterator it5 = i0Var.f209292o.iterator();
        while (it5.hasNext()) {
            ((w65.d) it5.next()).b();
        }
        i0Var.f209292o.clear();
        return oh5.f0.f319900a;
    }
}
