package ub;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class e extends j implements Comparable {

    /* renamed from: h */
    public final String f371702h;

    /* renamed from: i */
    public final long f371703i;

    /* renamed from: m */
    public long f371704m;

    /* renamed from: n */
    public f[] f371705n;

    /* renamed from: o */
    public f[] f371706o;

    /* renamed from: p */
    public int f371707p;

    /* renamed from: q */
    public final wb.n f371708q;

    /* renamed from: r */
    public final Set f371709r;

    public e(long j16, o oVar, String str, long j17) {
        super(j16, oVar);
        this.f371708q = new wb.n();
        this.f371709r = new HashSet();
        this.f371702h = str;
        this.f371703i = j17;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && compareTo((e) obj) == 0;
    }

    public int hashCode() {
        return this.f371702h.hashCode();
    }

    @Override // java.lang.Comparable
    /* renamed from: m */
    public final int compareTo(e eVar) {
        long j16 = eVar.f371727d;
        long j17 = this.f371727d;
        if (j17 == j16) {
            return 0;
        }
        int iCompareTo = this.f371702h.compareTo(eVar.f371702h);
        return iCompareTo != 0 ? iCompareTo : j17 - eVar.f371727d > 0 ? 1 : -1;
    }

    public Map n() {
        HashMap map = new HashMap();
        ((vb.b) h()).f380739d = this.f371703i;
        int iF = ((vb.b) h()).f() & 65535;
        for (int i16 = 0; i16 < iF; i16++) {
            f fVar = this.f371706o[i16];
            k();
            ((vb.b) h()).c();
            map.put(fVar, l(fVar.f371710a));
        }
        return map;
    }

    public e o() {
        return this.f371729f.f371721i.b(this.f371704m);
    }

    public final String toString() {
        return this.f371702h.replace('/', '.');
    }
}
