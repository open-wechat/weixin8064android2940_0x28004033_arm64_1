package d2;

import a2.d;
import a2.g0;
import a2.z;
import c2.h;
import i3.m;
import i3.q;
import i3.r;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import z1.k;

/* loaded from: classes12.dex */
public final class a extends c {

    /* renamed from: i, reason: collision with root package name */
    public final g0 f207560i;

    /* renamed from: m, reason: collision with root package name */
    public final long f207561m;

    /* renamed from: n, reason: collision with root package name */
    public final long f207562n;

    /* renamed from: o, reason: collision with root package name */
    public int f207563o;

    /* renamed from: p, reason: collision with root package name */
    public final long f207564p;

    /* renamed from: q, reason: collision with root package name */
    public float f207565q;

    /* renamed from: r, reason: collision with root package name */
    public z f207566r;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(g0 g0Var, long j16, long j17, int i16, i iVar) {
        if ((i16 & 2) != 0) {
            int i17 = m.f266506c;
            j16 = m.f266505b;
        }
        long j18 = j16;
        if ((i16 & 4) != 0) {
            d dVar = (d) g0Var;
            j17 = r.a(dVar.b(), dVar.a());
        }
        this(g0Var, j18, j17, null);
    }

    @Override // d2.c
    public boolean b(float f16) {
        this.f207565q = f16;
        return true;
    }

    @Override // d2.c
    public boolean e(z zVar) {
        this.f207566r = zVar;
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!o.b(this.f207560i, aVar.f207560i)) {
            return false;
        }
        int i16 = m.f266506c;
        if ((this.f207561m == aVar.f207561m) && q.a(this.f207562n, aVar.f207562n)) {
            return this.f207563o == aVar.f207563o;
        }
        return false;
    }

    @Override // d2.c
    public long h() {
        return r.b(this.f207564p);
    }

    public int hashCode() {
        int iHashCode = this.f207560i.hashCode() * 31;
        int i16 = m.f266506c;
        return ((((iHashCode + Long.hashCode(this.f207561m)) * 31) + Long.hashCode(this.f207562n)) * 31) + Integer.hashCode(this.f207563o);
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        o.g(iVar, "<this>");
        h.c(iVar, this.f207560i, this.f207561m, this.f207562n, 0L, r.a(fi5.d.b(k.d(iVar.a())), fi5.d.b(k.b(iVar.a()))), this.f207565q, null, this.f207566r, 0, this.f207563o, 328, null);
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("BitmapPainter(image=");
        sb6.append(this.f207560i);
        sb6.append(", srcOffset=");
        sb6.append((Object) m.c(this.f207561m));
        sb6.append(", srcSize=");
        sb6.append((Object) q.c(this.f207562n));
        sb6.append(", filterQuality=");
        int i16 = this.f207563o;
        if (i16 == 0) {
            str = "None";
        } else {
            if (i16 == 1) {
                str = "Low";
            } else {
                if (i16 == 2) {
                    str = "Medium";
                } else {
                    str = i16 == 3 ? "High" : "Unknown";
                }
            }
        }
        sb6.append((Object) str);
        sb6.append(')');
        return sb6.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(a2.g0 r4, long r5, long r7, kotlin.jvm.internal.i r9) {
        /*
            r3 = this;
            r3.<init>()
            r3.f207560i = r4
            r3.f207561m = r5
            r3.f207562n = r7
            r9 = 1
            r3.f207563o = r9
            int r0 = i3.m.f266506c
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            if (r1 < 0) goto L39
            int r5 = i3.m.b(r5)
            if (r5 < 0) goto L39
            long r5 = r7 >> r0
            int r5 = (int) r5
            if (r5 < 0) goto L39
            int r6 = i3.q.b(r7)
            if (r6 < 0) goto L39
            a2.d r4 = (a2.d) r4
            int r6 = r4.b()
            if (r5 > r6) goto L39
            int r5 = i3.q.b(r7)
            int r4 = r4.a()
            if (r5 > r4) goto L39
            goto L3a
        L39:
            r9 = 0
        L3a:
            if (r9 == 0) goto L43
            r3.f207564p = r7
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.f207565q = r4
            return
        L43:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Failed requirement."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.a.<init>(a2.g0, long, long, kotlin.jvm.internal.i):void");
    }
}
