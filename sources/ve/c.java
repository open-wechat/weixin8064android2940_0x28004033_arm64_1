package ve;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class c implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final long f381182d;

    /* renamed from: e, reason: collision with root package name */
    public final long f381183e;

    /* renamed from: f, reason: collision with root package name */
    public final long f381184f;

    public c(long j16, long j17, long j18) {
        this.f381182d = j16;
        this.f381183e = j17;
        this.f381184f = j18;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        c other = (c) obj;
        kotlin.jvm.internal.o.g(other, "other");
        long j16 = this.f381182d;
        long j17 = other.f381182d;
        if (j16 > j17) {
            return 1;
        }
        return j16 < j17 ? -1 : 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        String[] strArr = {"B", "KB", "MB", "GB", "TB"};
        double d16 = this.f381182d;
        int i16 = 0;
        while (d16 >= 1024.0d) {
            d16 /= 1024.0f;
            i16++;
            if (i16 == 4) {
                break;
            }
        }
        String str = String.format("%.2f%s", Arrays.copyOf(new Object[]{Double.valueOf(d16), strArr[i16]}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        sb6.append(str);
        sb6.append(": [0x");
        wk5.a.a(16);
        String string = Long.toString(this.f381183e, 16);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", 0x");
        wk5.a.a(16);
        String string2 = Long.toString(this.f381184f, 16);
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        sb6.append(string2);
        sb6.append(')');
        return sb6.toString();
    }
}
