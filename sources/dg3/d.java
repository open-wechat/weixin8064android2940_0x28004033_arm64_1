package dg3;

import wq4.il;

/* loaded from: classes4.dex */
public final class d extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final il f211162d;

    /* renamed from: e, reason: collision with root package name */
    public final int f211163e;

    public d(il recordInfo, int i16, int i17, kotlin.jvm.internal.i iVar) {
        recordInfo = (i17 & 1) != 0 ? new il() : recordInfo;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(recordInfo, "recordInfo");
        this.f211162d = recordInfo;
        this.f211163e = i16;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return this.f211162d.f401686e == other.f211162d.f401686e;
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f211163e;
    }

    @Override // pb3.d
    public String v() {
        return String.valueOf(this.f211162d.hashCode());
    }
}
