package or1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final List f321491a = new ArrayList();

    public List a(boolean z16) {
        ArrayList arrayList = new ArrayList();
        if (z16) {
            synchronized (this.f321491a) {
                for (int size = ((ArrayList) this.f321491a).size() - 1; size >= 0; size--) {
                    a aVar = (a) ((ArrayList) this.f321491a).get(size);
                    if (aVar != null) {
                        arrayList.add(aVar);
                    }
                }
            }
        } else {
            synchronized (this.f321491a) {
                for (int i16 = 0; i16 <= ((ArrayList) this.f321491a).size() - 1; i16++) {
                    a aVar2 = (a) ((ArrayList) this.f321491a).get(i16);
                    if (aVar2 != null) {
                        arrayList.add(aVar2);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean b(a aVar) {
        boolean zRemove;
        synchronized (this.f321491a) {
            zRemove = ((ArrayList) this.f321491a).remove(aVar);
        }
        return zRemove;
    }

    public int c() {
        int size;
        synchronized (this.f321491a) {
            size = ((ArrayList) this.f321491a).size();
        }
        return size;
    }
}
