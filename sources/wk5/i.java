package wk5;

/* loaded from: classes10.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f393289d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f393290a;

    /* renamed from: b, reason: collision with root package name */
    public final g f393291b;

    /* renamed from: c, reason: collision with root package name */
    public final h f393292c;

    static {
        g gVar = g.f393275i;
        h hVar = h.f393284e;
        f393289d = new i(false, gVar, hVar);
        new i(true, gVar, hVar);
    }

    public i(boolean z16, g bytes, h number) {
        kotlin.jvm.internal.o.g(bytes, "bytes");
        kotlin.jvm.internal.o.g(number, "number");
        this.f393290a = z16;
        this.f393291b = bytes;
        this.f393292c = number;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("HexFormat(\n    upperCase = ");
        sb6.append(this.f393290a);
        sb6.append(",\n    bytes = BytesHexFormat(\n");
        this.f393291b.a(sb6, "        ");
        sb6.append('\n');
        sb6.append("    ),");
        sb6.append('\n');
        sb6.append("    number = NumberHexFormat(");
        sb6.append('\n');
        this.f393292c.a(sb6, "        ");
        sb6.append('\n');
        sb6.append("    )");
        sb6.append('\n');
        sb6.append(")");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
