package cl2;

import sf2.e3;
import sf2.j5;
import wq4.fx0;
import wq4.y72;

/* loaded from: classes2.dex */
public final class n0 extends l0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(fx0 source) {
        super(source);
        kotlin.jvm.internal.o.g(source, "source");
    }

    @Override // cl2.l0
    public j5 a() {
        y72 y72Var;
        fx0 data = this.f24708a;
        kotlin.jvm.internal.o.g(data, "data");
        if (!(data.getInteger(5) == 4) || (y72Var = (y72) data.getCustom(9)) == null) {
            return null;
        }
        return new e3(y72Var);
    }

    public n0(int i16, e3 memberCardData) {
        kotlin.jvm.internal.o.g(memberCardData, "memberCardData");
        fx0 fx0Var = this.f24708a;
        fx0Var.set(0, Integer.valueOf(i16));
        fx0Var.set(5, 4);
        fx0Var.set(9, memberCardData.f355329d);
    }
}
