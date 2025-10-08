package je0;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final List f279564a = new ArrayList();

    public Object[] a() {
        List list = this.f279564a;
        Object[] array = ((ArrayList) list).toArray();
        ((ArrayList) list).clear();
        return array;
    }

    public void b(int i16) {
        c(Integer.valueOf(i16));
    }

    public void c(Object obj) {
        ((ArrayList) this.f279564a).add(obj);
    }
}
