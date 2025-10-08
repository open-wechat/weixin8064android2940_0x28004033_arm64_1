package nh;

/* loaded from: classes11.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ boolean f311289d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(boolean z16) {
        super(1);
        this.f311289d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dh.s0 it = (dh.s0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object value = ((oh5.n) it.f211441f).getValue();
        boolean z16 = this.f311289d;
        synchronized (value) {
            if (it.k()) {
                it.m();
                if (z16) {
                    dh.f.a("Matrix.battery.ThreadWatch", "CallStack", "dump callstacks sampling from Thread WatchDog:\n".concat(dh.s0.e(it, null, 0.0f, false, 7, null)), 0, 8, null);
                }
            }
        }
        return Boolean.TRUE;
    }
}
