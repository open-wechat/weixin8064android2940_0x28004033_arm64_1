package pl3;

/* loaded from: classes.dex */
public final class i1 extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.vfs.x1 f328229d;

    /* renamed from: e, reason: collision with root package name */
    public final int f328230e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f328231f;

    public i1(com.tencent.mm.vfs.x1 fileEntry, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(fileEntry, "fileEntry");
        this.f328229d = fileEntry;
        this.f328230e = i16;
        this.f328231f = z16;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        i1 other = (i1) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this.f328229d.f199918b, other.f328229d.f199918b);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        i1 other = (i1) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f328230e, other.f328230e);
    }

    @Override // pb3.d
    public String v() {
        String name = this.f328229d.f199918b;
        kotlin.jvm.internal.o.f(name, "name");
        return name;
    }
}
