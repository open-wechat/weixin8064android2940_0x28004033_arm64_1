package sd2;

import java.util.Iterator;
import java.util.List;
import zd2.d4;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f354914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(tb2.e eVar) {
        super(1);
        this.f354914d = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object next;
        String uId = (String) obj;
        kotlin.jvm.internal.o.g(uId, "uId");
        List listL3 = ((d4) this.f354914d.a(d4.class)).L3();
        kotlin.jvm.internal.o.f(listL3, "<get-allLinkMicUserList>(...)");
        synchronized (listL3) {
            Iterator it = listL3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((xd2.p) next).f422719a, uId)) {
                    break;
                }
            }
        }
        return (xd2.p) next;
    }
}
