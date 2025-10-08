package v0;

import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class i2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k2 f377479d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(k2 k2Var) {
        super(0);
        this.f377479d = k2Var;
    }

    @Override // di5.a
    public Object invoke() {
        k2 k2Var = this.f377479d;
        ListIterator listIterator = k2Var.f377499h.listIterator();
        long jMax = 0;
        while (true) {
            t1.s0 s0Var = (t1.s0) listIterator;
            if (!s0Var.hasNext()) {
                break;
            }
            jMax = Math.max(jMax, ((e2) s0Var.next()).b().f377667h);
        }
        ListIterator listIterator2 = k2Var.f377500i.listIterator();
        while (true) {
            t1.s0 s0Var2 = (t1.s0) listIterator2;
            if (!s0Var2.hasNext()) {
                return Long.valueOf(jMax);
            }
            jMax = Math.max(jMax, ((Number) ((j1.w1) ((k2) s0Var2.next()).f377503l).getValue()).longValue());
        }
    }
}
