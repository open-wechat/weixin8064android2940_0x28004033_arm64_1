package fl0;

import com.tencent.mm.repairer.config.matrix.RepairerConfigBinderCallCollect;

/* loaded from: classes11.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final f1 f231054d = new f1();

    public f1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        if (u1.f231191a.e()) {
            v55.c1 c1Var = v55.c1.f378898a;
            if ((c1Var.g(new RepairerConfigBinderCallCollect()) != 0) && c1Var.g(new RepairerConfigBinderCallCollect()) == 1) {
                if (!((c1Var.g(new RepairerConfigBinderCallCollect()) != 0) && c1Var.g(new RepairerConfigBinderCallCollect()) == 2)) {
                    z16 = true;
                }
            }
        }
        return Boolean.valueOf(z16);
    }
}
