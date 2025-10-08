package bc5;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f14181a;

    /* renamed from: b, reason: collision with root package name */
    public int f14182b;

    /* renamed from: c, reason: collision with root package name */
    public double f14183c;

    public b(String name) {
        o.g(name, "name");
        this.f14181a = name;
    }

    public final void a(double d16) {
        if (d16 > 2.147483647E9d || d16 < -2.147483648E9d) {
            m2.j("CollectAvgData", "averageData error value: " + d16, null);
            return;
        }
        int i16 = this.f14182b + 1;
        this.f14182b = i16;
        double d17 = this.f14183c;
        this.f14183c = d17 + ((d16 - d17) / i16);
        m2.j("CollectAvgData", "averageData name: " + this.f14181a + " value: " + d16 + " count: " + this.f14182b + " avgData: " + this.f14183c, null);
    }
}
