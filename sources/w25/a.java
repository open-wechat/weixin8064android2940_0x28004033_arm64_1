package w25;

import kotlin.jvm.internal.o;
import s25.j;

/* loaded from: classes.dex */
public final class a implements t25.c {

    /* renamed from: a, reason: collision with root package name */
    public final long f388670a;

    /* renamed from: b, reason: collision with root package name */
    public final long f388671b;

    public a(long j16, long j17) {
        this.f388670a = j16;
        this.f388671b = j17;
    }

    @Override // t25.c
    public boolean a(t25.c other) {
        o.g(other, "other");
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return this.f388670a == aVar.f388670a && this.f388671b == aVar.f388671b;
    }

    @Override // t25.c
    public int b(j thisItem, j otherItem, t25.c other) {
        o.g(thisItem, "thisItem");
        o.g(otherItem, "otherItem");
        o.g(other, "other");
        if (!(other instanceof a)) {
            return 0;
        }
        a aVar = (a) other;
        int iJ = o.j(aVar.f388671b, this.f388671b);
        return iJ == 0 ? o.j(aVar.f388670a, this.f388670a) : iJ;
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
