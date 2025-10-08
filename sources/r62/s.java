package r62;

import java.util.ArrayList;
import java.util.LinkedList;
import ph5.z;
import wq4.g21;
import wq4.xa1;

/* loaded from: classes3.dex */
public abstract class s extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f342852a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f342853b;

    public s(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f342852a = liveContext;
        this.f342853b = oh5.h.a(new r(this));
    }

    @Override // r62.q
    public boolean b(b respWrapper) {
        ArrayList arrayList;
        LinkedList list;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null || (list = g21Var.getList(14)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : list) {
                xa1 xa1Var = (xa1) obj;
                if (z.D((int[]) ((oh5.n) this.f342853b).getValue(), xa1Var.getInteger(1)) && f(xa1Var)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null) {
            return false;
        }
        ArrayList arrayList2 = (arrayList.isEmpty() ^ true) || e() ? arrayList : null;
        if (arrayList2 == null) {
            return false;
        }
        d(new LinkedList(arrayList2));
        return true;
    }

    public abstract void d(LinkedList linkedList);

    public boolean e() {
        return this instanceof s62.c;
    }

    public boolean f(xa1 appMsg) {
        kotlin.jvm.internal.o.g(appMsg, "appMsg");
        return true;
    }

    public abstract int[] g();
}
