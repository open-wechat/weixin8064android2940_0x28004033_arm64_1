package qf1;

import java.util.Iterator;
import oh5.f0;

/* loaded from: classes14.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c0 f336496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c0 c0Var) {
        super(1);
        this.f336496d = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v it = (v) obj;
        kotlin.jvm.internal.o.g(it, "it");
        c0 c0Var = this.f336496d;
        Iterator it5 = c0Var.f336455o.iterator();
        while (it5.hasNext()) {
            ((w65.d) it5.next()).b();
        }
        c0Var.f336455o.clear();
        return f0.f319900a;
    }
}
