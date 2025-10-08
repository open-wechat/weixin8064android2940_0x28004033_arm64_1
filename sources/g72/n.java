package g72;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import ph5.d0;

/* loaded from: classes9.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n f236564d = new n();

    public n() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = ae2.l.f2659a;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new b((ae2.k) it.next(), false));
        }
        linkedList.addAll(arrayList2);
        return linkedList;
    }
}
