package i9;

import java.util.Comparator;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public final class p implements j, Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final long f268457d;

    /* renamed from: e, reason: collision with root package name */
    public final TreeSet f268458e = new TreeSet(this);

    /* renamed from: f, reason: collision with root package name */
    public long f268459f;

    public p(long j16) {
        this.f268457d = j16;
    }

    @Override // i9.b
    public void a(c cVar, k kVar) {
        TreeSet treeSet = this.f268458e;
        treeSet.add(kVar);
        this.f268459f += kVar.f268440f;
        while (this.f268459f + 0 > this.f268457d && !treeSet.isEmpty()) {
            try {
                cVar.g((k) treeSet.first());
            } catch (a unused) {
            }
        }
    }

    @Override // i9.b
    public void b(c cVar, k kVar, k kVar2) {
        c(cVar, kVar);
        a(cVar, kVar2);
    }

    @Override // i9.b
    public void c(c cVar, k kVar) {
        this.f268458e.remove(kVar);
        this.f268459f -= kVar.f268440f;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        k kVar = (k) obj;
        k kVar2 = (k) obj2;
        long j16 = kVar.f268443i;
        long j17 = kVar2.f268443i;
        return j16 - j17 == 0 ? kVar.compareTo(kVar2) : j16 < j17 ? -1 : 1;
    }
}
