package od2;

import java.util.Iterator;
import java.util.List;
import wq4.lg1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f318452d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(List list) {
        super(1);
        this.f318452d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        lg1 info = (lg1) obj;
        kotlin.jvm.internal.o.g(info, "info");
        Iterator it = this.f318452d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (qb2.q.c((su1) next, info)) {
                break;
            }
        }
        return Boolean.valueOf(next != null);
    }
}
