package q3;

import java.util.ArrayList;
import java.util.HashSet;
import t0.n;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final f4.e f332805a = new f4.f(10);

    /* renamed from: b, reason: collision with root package name */
    public final n f332806b = new n();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f332807c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f332808d = new HashSet();

    public final void a(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.f332806b.getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i16 = 0; i16 < size; i16++) {
                a(arrayList2.get(i16), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }
}
