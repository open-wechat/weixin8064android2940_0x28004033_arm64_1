package j7;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public List f277983a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f277984b = 0;

    public u(b bVar) {
    }

    public void a() {
        this.f277984b += 1000;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f277983a.iterator();
        while (it.hasNext()) {
            sb6.append((v) it.next());
            sb6.append(' ');
        }
        sb6.append('[');
        sb6.append(this.f277984b);
        sb6.append(']');
        return sb6.toString();
    }
}
