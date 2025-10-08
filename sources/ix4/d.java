package ix4;

/* loaded from: classes14.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f274991a;

    /* renamed from: b, reason: collision with root package name */
    public final long f274992b;

    /* renamed from: c, reason: collision with root package name */
    public final String f274993c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f274994d;

    /* renamed from: e, reason: collision with root package name */
    public final int f274995e;

    public d(int i16, long j16, String itemClass, boolean z16, int i17) {
        kotlin.jvm.internal.o.g(itemClass, "itemClass");
        this.f274991a = i16;
        this.f274992b = j16;
        this.f274993c = itemClass;
        this.f274994d = z16;
        this.f274995e = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f274991a == dVar.f274991a && this.f274992b == dVar.f274992b && kotlin.jvm.internal.o.b(this.f274993c, dVar.f274993c) && this.f274994d == dVar.f274994d && this.f274995e == dVar.f274995e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f274991a) * 31) + Long.hashCode(this.f274992b)) * 31) + this.f274993c.hashCode()) * 31) + Boolean.hashCode(this.f274994d)) * 31) + Integer.hashCode(this.f274995e);
    }

    public String toString() {
        return "ItemCostInfo(msgType=" + this.f274991a + ", cost=" + this.f274992b + ", itemClass=" + this.f274993c + ", isInChat=" + this.f274994d + ", count=" + this.f274995e + ')';
    }

    public /* synthetic */ d(int i16, long j16, String str, boolean z16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, j16, str, z16, (i18 & 16) != 0 ? 0 : i17);
    }
}
