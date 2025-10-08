package rc2;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.kx1;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344172d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f344173e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f0 f0Var, Context context) {
        super(1);
        this.f344172d = f0Var;
        this.f344173e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        long jLongValue = ((Number) obj).longValue();
        f0 f0Var = this.f344172d;
        LinkedList linkedList = f0Var.Q.f318560f;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                boolean z16 = false;
                if (((kx1) next).getLong(0) == jLongValue) {
                    z16 = true;
                }
                if (z16) {
                    break;
                }
            }
            kx1 kx1Var = (kx1) next;
            if (kx1Var != null) {
                yk2.a aVar = f0Var.I;
                if (aVar == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                aVar.Q(kx1Var, new d(this.f344173e, f0Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
