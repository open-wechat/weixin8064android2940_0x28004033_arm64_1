package wk5;

/* loaded from: classes10.dex */
public final class g {

    /* renamed from: i, reason: collision with root package name */
    public static final g f393275i = new g(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");

    /* renamed from: a, reason: collision with root package name */
    public final int f393276a;

    /* renamed from: b, reason: collision with root package name */
    public final int f393277b;

    /* renamed from: c, reason: collision with root package name */
    public final String f393278c;

    /* renamed from: d, reason: collision with root package name */
    public final String f393279d;

    /* renamed from: e, reason: collision with root package name */
    public final String f393280e;

    /* renamed from: f, reason: collision with root package name */
    public final String f393281f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f393282g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f393283h;

    public g(int i16, int i17, String groupSeparator, String byteSeparator, String bytePrefix, String byteSuffix) {
        kotlin.jvm.internal.o.g(groupSeparator, "groupSeparator");
        kotlin.jvm.internal.o.g(byteSeparator, "byteSeparator");
        kotlin.jvm.internal.o.g(bytePrefix, "bytePrefix");
        kotlin.jvm.internal.o.g(byteSuffix, "byteSuffix");
        this.f393276a = i16;
        this.f393277b = i17;
        this.f393278c = groupSeparator;
        this.f393279d = byteSeparator;
        this.f393280e = bytePrefix;
        this.f393281f = byteSuffix;
        boolean z16 = false;
        this.f393282g = i16 == Integer.MAX_VALUE && i17 == Integer.MAX_VALUE;
        if (bytePrefix.length() == 0) {
            if ((byteSuffix.length() == 0) && byteSeparator.length() <= 1) {
                z16 = true;
            }
        }
        this.f393283h = z16;
        if (j.a(groupSeparator) || j.a(byteSeparator) || j.a(bytePrefix)) {
            return;
        }
        j.a(byteSuffix);
    }

    public final StringBuilder a(StringBuilder sb6, String indent) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        kotlin.jvm.internal.o.g(indent, "indent");
        sb6.append(indent);
        sb6.append("bytesPerLine = ");
        sb6.append(this.f393276a);
        sb6.append(",");
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("bytesPerGroup = ");
        sb6.append(this.f393277b);
        sb6.append(",");
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("groupSeparator = \"");
        sb6.append(this.f393278c);
        sb6.append("\",");
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("byteSeparator = \"");
        sb6.append(this.f393279d);
        sb6.append("\",");
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("bytePrefix = \"");
        sb6.append(this.f393280e);
        sb6.append("\",");
        sb6.append('\n');
        sb6.append(indent);
        sb6.append("byteSuffix = \"");
        sb6.append(this.f393281f);
        sb6.append("\"");
        return sb6;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("BytesHexFormat(\n");
        a(sb6, "    ");
        sb6.append('\n');
        sb6.append(")");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
