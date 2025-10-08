package ve;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f381178a;

    /* renamed from: b, reason: collision with root package name */
    public final List f381179b;

    public a(long j16, List sortedFreeRegionList) {
        kotlin.jvm.internal.o.g(sortedFreeRegionList, "sortedFreeRegionList");
        this.f381178a = j16;
        this.f381179b = sortedFreeRegionList;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        String[] strArr = {"B", "KB", "MB", "GB", "TB"};
        double d16 = this.f381178a;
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
        sb6.append(": ");
        List list = this.f381179b;
        int size = list.size();
        if (10 <= size) {
            size = 10;
        }
        String string = Arrays.toString(list.subList(0, size).toArray(new c[0]));
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        return sb6.toString();
    }
}
