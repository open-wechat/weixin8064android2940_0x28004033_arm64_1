package c64;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a extends g {
    @Override // pb3.d
    public boolean N(Object obj) {
        g other = (g) obj;
        o.g(other, "other");
        return true;
    }

    @Override // c64.g, pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        g other = (g) obj;
        o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return -3;
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(hashCode());
    }
}
