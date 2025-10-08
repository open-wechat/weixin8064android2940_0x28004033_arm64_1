package j7;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class m implements i {

    /* renamed from: a, reason: collision with root package name */
    public final List f277858a;

    public m(List list) {
        this.f277858a = list;
    }

    @Override // j7.i
    public boolean a(s sVar, y1 y1Var) {
        Iterator it = this.f277858a.iterator();
        while (it.hasNext()) {
            if (x.g(sVar, (u) it.next(), y1Var)) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "not(" + this.f277858a + ")";
    }
}
