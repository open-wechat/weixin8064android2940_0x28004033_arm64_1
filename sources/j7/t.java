package j7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public List f277976a = null;

    public void a(r rVar) {
        if (this.f277976a == null) {
            this.f277976a = new ArrayList();
        }
        for (int i16 = 0; i16 < this.f277976a.size(); i16++) {
            if (((r) this.f277976a.get(i16)).f277928a.f277984b > rVar.f277928a.f277984b) {
                this.f277976a.add(i16, rVar);
                return;
            }
        }
        this.f277976a.add(rVar);
    }

    public void b(t tVar) {
        if (tVar.f277976a == null) {
            return;
        }
        if (this.f277976a == null) {
            this.f277976a = new ArrayList(tVar.f277976a.size());
        }
        Iterator it = tVar.f277976a.iterator();
        while (it.hasNext()) {
            a((r) it.next());
        }
    }

    public String toString() {
        if (this.f277976a == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f277976a.iterator();
        while (it.hasNext()) {
            sb6.append(((r) it.next()).toString());
            sb6.append('\n');
        }
        return sb6.toString();
    }
}
