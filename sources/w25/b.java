package w25;

import kotlin.jvm.internal.o;
import s25.j;

/* loaded from: classes.dex */
public final class b implements t25.c {

    /* renamed from: a, reason: collision with root package name */
    public final long f388672a;

    /* renamed from: b, reason: collision with root package name */
    public final long f388673b;

    public b(long j16, long j17) {
        this.f388672a = j16;
        this.f388673b = j17;
    }

    @Override // t25.c
    public boolean a(t25.c other) {
        o.g(other, "other");
        if (!(other instanceof b)) {
            return false;
        }
        b bVar = (b) other;
        return this.f388672a == bVar.f388672a && this.f388673b == bVar.f388673b;
    }

    @Override // t25.c
    public int b(j thisItem, j otherItem, t25.c other) {
        o.g(thisItem, "thisItem");
        o.g(otherItem, "otherItem");
        o.g(other, "other");
        if (!(other instanceof b)) {
            return 0;
        }
        b bVar = (b) other;
        int iJ = o.j(bVar.f388673b, this.f388673b);
        return iJ == 0 ? o.j(bVar.f388672a, this.f388672a) : iJ;
    }

    @Override // t25.c
    public int c() {
        return 0;
    }

    @Override // t25.c
    public boolean d(j item) {
        o.g(item, "item");
        return false;
    }
}
