package w2;

import java.util.List;

/* loaded from: classes12.dex */
public final class j1 {

    /* renamed from: a */
    public final d f388551a;

    /* renamed from: b */
    public final o1 f388552b;

    /* renamed from: c */
    public final List f388553c;

    /* renamed from: d */
    public final int f388554d;

    /* renamed from: e */
    public final boolean f388555e;

    /* renamed from: f */
    public final int f388556f;

    /* renamed from: g */
    public final i3.f f388557g;

    /* renamed from: h */
    public final i3.s f388558h;

    /* renamed from: i */
    public final b3.g f388559i;

    /* renamed from: j */
    public final long f388560j;

    public j1(d dVar, o1 o1Var, List list, int i16, boolean z16, int i17, i3.f fVar, i3.s sVar, b3.g gVar, long j16, kotlin.jvm.internal.i iVar) {
        this.f388551a = dVar;
        this.f388552b = o1Var;
        this.f388553c = list;
        this.f388554d = i16;
        this.f388555e = z16;
        this.f388556f = i17;
        this.f388557g = fVar;
        this.f388558h = sVar;
        this.f388559i = gVar;
        this.f388560j = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        if (kotlin.jvm.internal.o.b(this.f388551a, j1Var.f388551a) && kotlin.jvm.internal.o.b(this.f388552b, j1Var.f388552b) && kotlin.jvm.internal.o.b(this.f388553c, j1Var.f388553c) && this.f388554d == j1Var.f388554d && this.f388555e == j1Var.f388555e) {
            return (this.f388556f == j1Var.f388556f) && kotlin.jvm.internal.o.b(this.f388557g, j1Var.f388557g) && this.f388558h == j1Var.f388558h && kotlin.jvm.internal.o.b(this.f388559i, j1Var.f388559i) && i3.c.b(this.f388560j, j1Var.f388560j);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((this.f388551a.hashCode() * 31) + this.f388552b.hashCode()) * 31) + this.f388553c.hashCode()) * 31) + this.f388554d) * 31) + Boolean.hashCode(this.f388555e)) * 31) + Integer.hashCode(this.f388556f)) * 31) + this.f388557g.hashCode()) * 31) + this.f388558h.hashCode()) * 31) + this.f388559i.hashCode()) * 31) + Long.hashCode(this.f388560j);
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("TextLayoutInput(text=");
        sb6.append((Object) this.f388551a);
        sb6.append(", style=");
        sb6.append(this.f388552b);
        sb6.append(", placeholders=");
        sb6.append(this.f388553c);
        sb6.append(", maxLines=");
        sb6.append(this.f388554d);
        sb6.append(", softWrap=");
        sb6.append(this.f388555e);
        sb6.append(", overflow=");
        int i16 = this.f388556f;
        if (i16 == 1) {
            str = "Clip";
        } else {
            if (i16 == 2) {
                str = "Ellipsis";
            } else {
                str = i16 == 3 ? "Visible" : "Invalid";
            }
        }
        sb6.append((Object) str);
        sb6.append(", density=");
        sb6.append(this.f388557g);
        sb6.append(", layoutDirection=");
        sb6.append(this.f388558h);
        sb6.append(", fontFamilyResolver=");
        sb6.append(this.f388559i);
        sb6.append(", constraints=");
        sb6.append((Object) i3.c.k(this.f388560j));
        sb6.append(')');
        return sb6.toString();
    }
}
