package fl0;

import com.tencent.mm.repairer.config.matrix.RepairerConfigNetworkTrafficCollect;

/* loaded from: classes6.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final q3 f231153d = new q3();

    public q3() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = true;
        if (!nl.k.j(nl.k.f312576u, null, 1, null)) {
            if (!(v55.c1.f378898a.g(new RepairerConfigNetworkTrafficCollect()) != 0)) {
                z16 = false;
            }
        }
        return Boolean.valueOf(z16);
    }
}
