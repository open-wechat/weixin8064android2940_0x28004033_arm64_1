package bc5;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f14178a;

    /* renamed from: b, reason: collision with root package name */
    public int f14179b;

    /* renamed from: c, reason: collision with root package name */
    public double f14180c;

    public a(String name) {
        o.g(name, "name");
        this.f14178a = name;
    }

    public final void a(double d16) {
        String str = this.f14178a;
        if (d16 > 2.147483647E9d || d16 < -2.147483648E9d) {
            m2.j("CollectAccumulationData", "accumulationData error name: " + str + " value: " + d16, null);
            return;
        }
        this.f14179b++;
        this.f14180c += d16;
        m2.j("CollectAccumulationData", "accumulationData name: " + str + " value: " + d16 + " count: " + this.f14179b + " totalData: " + this.f14180c, null);
    }
}
