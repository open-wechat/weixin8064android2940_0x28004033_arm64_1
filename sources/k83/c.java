package k83;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f287317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(1);
        this.f287317d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object obj2;
        HashSet hashSet;
        String usrName = (String) obj;
        kotlin.jvm.internal.o.g(usrName, "usrName");
        d dVar = this.f287317d;
        Iterator it = dVar.f287332e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            s73.c cVar = (s73.c) next;
            if (kotlin.jvm.internal.o.b(cVar != null ? cVar.f353545e : null, usrName)) {
                obj2 = next;
                break;
            }
        }
        s73.c cVar2 = (s73.c) obj2;
        if (cVar2 != null && (hashSet = dVar.f287336i) != null) {
            hashSet.add(cVar2.f353541a.f67488d);
        }
        return oh5.f0.f319900a;
    }
}
