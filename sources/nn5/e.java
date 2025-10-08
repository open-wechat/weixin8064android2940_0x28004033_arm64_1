package nn5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f312917a;

    public e() {
        this.f312917a = new ArrayList();
    }

    public String a() {
        List list = this.f312917a;
        if (((ArrayList) list).size() == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            sb6.append('&');
            sb6.append(pn5.b.b(dVar.f312915d).concat("=").concat(pn5.b.b(dVar.f312916e)));
        }
        return sb6.toString().substring(1);
    }

    public e(List list) {
        this.f312917a = new ArrayList(list);
    }
}
