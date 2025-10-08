package al5;

import kotlinx.coroutines.flow.e3;
import kotlinx.coroutines.flow.p2;

/* loaded from: classes12.dex */
public final class s0 extends p2 implements e3 {
    public s0(int i16) {
        super(1, Integer.MAX_VALUE, zk5.u.DROP_OLDEST);
        e(Integer.valueOf(i16));
    }

    @Override // kotlinx.coroutines.flow.e3
    public Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.f293016n;
            kotlin.jvm.internal.o.d(objArr);
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.f293017o + ((int) ((o() + this.f293019q) - this.f293017o))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }
}
