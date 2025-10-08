package ve;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f381180a;

    /* renamed from: b, reason: collision with root package name */
    public final long f381181b;

    public b(String name, long j16) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f381180a = name;
        this.f381181b = j16;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f381180a);
        sb6.append(": ");
        String[] strArr = {"B", "KB", "MB", "GB", "TB"};
        double d16 = this.f381181b;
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
        return sb6.toString();
    }
}
