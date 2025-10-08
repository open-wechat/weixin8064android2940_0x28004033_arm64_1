package f71;

import java.util.Comparator;
import java.util.TreeSet;

/* loaded from: classes8.dex */
public class k implements g, Comparator {

    /* renamed from: d */
    public volatile long f226206d;

    /* renamed from: e */
    public final TreeSet f226207e = new TreeSet(this);

    /* renamed from: f */
    public long f226208f;

    public k(long j16) {
        this.f226206d = j16;
    }

    public final void a(b bVar, long j16) {
        while (this.f226208f + j16 > this.f226206d && !this.f226207e.isEmpty()) {
            ((m) bVar).f((i) this.f226207e.first());
        }
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        i iVar = (i) obj;
        i iVar2 = (i) obj2;
        long j16 = iVar.f226205n;
        long j17 = iVar2.f226205n;
        return j16 - j17 == 0 ? iVar.compareTo(iVar2) : j16 < j17 ? -1 : 1;
    }
}
