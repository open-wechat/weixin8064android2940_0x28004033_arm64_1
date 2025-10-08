package je0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final List f279563a = new ArrayList();

    public Object a(int i16) {
        return ((ArrayList) this.f279563a).get(i16);
    }

    public Object[] b() {
        List list = this.f279563a;
        Collections.reverse(list);
        return ((ArrayList) list).toArray();
    }

    public a c(Object obj) {
        ((ArrayList) this.f279563a).add(obj);
        return this;
    }
}
