package wk5;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static final h f393284e = new h("", "", false, 1);

    /* renamed from: a, reason: collision with root package name */
    public final String f393285a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393286b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f393287c;

    /* renamed from: d, reason: collision with root package name */
    public final int f393288d;

    public h(String prefix, String suffix, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        this.f393285a = prefix;
        this.f393286b = suffix;
        this.f393287c = z16;
        this.f393288d = i16;
        if (!(prefix.length() == 0) || suffix.length() == 0) {
        }
        if (j.a(prefix)) {
            return;
        }
        j.a(suffix);
    }

    public final StringBuilder a(StringBuilder sb6, String indent) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        kotlin.jvm.internal.o.g(indent, "indent");
        sb6.append(indent);
        sb6.append("prefix = \"");
        sb6.append(this.f393285a);
        sb6.append("\",");
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("suffix = \"");
        sb6.append(this.f393286b);
        sb6.append("\",");
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("removeLeadingZeros = ");
        sb6.append(this.f393287c);
        sb6.append(',');
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("minLength = ");
        sb6.append(this.f393288d);
        return sb6;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("NumberHexFormat(\n");
        a(sb6, "    ");
        sb6.append('\n');
        sb6.append(")");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
