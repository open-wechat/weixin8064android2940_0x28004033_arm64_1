package cl2;

import sf2.j5;
import wq4.fx0;
import wq4.q61;

/* loaded from: classes2.dex */
public final class j0 extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(fx0 source) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
    }

    @Override // cl2.l0
    public j5 a() {
        q61 q61Var;
        fx0 data = this.f24708a;
        kotlin.jvm.internal.o.g(data, "data");
        if (!(data.getInteger(5) == 6) || (q61Var = (q61) data.getCustom(10)) == null) {
            return null;
        }
        return new sf2.a0(q61Var);
    }

    public j0(int i16, sf2.a0 collectInfoFeed) {
        kotlin.jvm.internal.o.g(collectInfoFeed, "collectInfoFeed");
        fx0 fx0Var = this.f24708a;
        fx0Var.set(0, Integer.valueOf(i16));
        fx0Var.set(5, 6);
        fx0Var.set(10, collectInfoFeed.f355242d);
    }
}
