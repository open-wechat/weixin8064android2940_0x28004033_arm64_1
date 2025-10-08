package r62;

import java.util.ArrayList;
import java.util.LinkedList;
import ph5.z;
import wq4.g21;
import wq4.ku1;

/* loaded from: classes3.dex */
public abstract class u extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f342855a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f342856b;

    public u(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f342855a = liveContext;
        this.f342856b = oh5.h.a(new t(this));
    }

    @Override // r62.q
    public boolean b(b respWrapper) {
        ArrayList arrayList;
        LinkedList list;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null || (list = g21Var.getList(2)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list) {
                ku1 ku1Var = (ku1) obj;
                if (z.D((int[]) ((oh5.n) this.f342856b).getValue(), ku1Var.getInteger(3)) && e(ku1Var)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null) {
            return false;
        }
        ArrayList arrayList2 = (arrayList.isEmpty() ^ true) || (this instanceof t62.c) ? arrayList : null;
        if (arrayList2 == null) {
            return false;
        }
        d(new LinkedList(arrayList2));
        return true;
    }

    public abstract void d(LinkedList linkedList);

    public boolean e(ku1 appMsg) {
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        return true;
    }

    public abstract int[] f();
}
