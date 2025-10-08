package ne;

/* loaded from: classes8.dex */
public final class z1 implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public static final y1 f310708e = new y1(null);

    /* renamed from: f, reason: collision with root package name */
    public static final z1 f310709f = new z1(0);

    /* renamed from: g, reason: collision with root package name */
    public static final z1 f310710g = new z1(Integer.MAX_VALUE);

    /* renamed from: h, reason: collision with root package name */
    public static final z1 f310711h = new z1(com.tencent.mm.sdk.platformtools.z.f182623h >> 8);

    /* renamed from: d, reason: collision with root package name */
    public final int f310712d;

    public z1(int i16) {
        this.f310712d = i16;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        z1 other = (z1) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return this.f310712d - other.f310712d;
    }

    public String toString() {
        return "WxClientVersion(" + Integer.toHexString(this.f310712d) + ')';
    }
}
