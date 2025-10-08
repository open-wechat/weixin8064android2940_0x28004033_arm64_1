package f63;

import di5.l;
import kotlin.jvm.internal.q;
import wq4.lk2;
import wq4.mq2;

/* loaded from: classes9.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f226099d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16 = false;
        lk2 lk2Var = (lk2) ((mq2) obj).getCustom(0);
        if (lk2Var != null && lk2Var.f404135e == 700005) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
