package pq0;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class s implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final s f329852d = new s();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        r rVar = (r) obj;
        r rVar2 = (r) obj2;
        if (rVar.h().smallThan(rVar2.h())) {
            return -1;
        }
        if (!rVar.h().bigThan(rVar2.h())) {
            if (rVar.g().smallThan(rVar2.g())) {
                return -1;
            }
            if (!rVar.g().bigThan(rVar2.g())) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                return 0;
            }
        }
        return 1;
    }
}
