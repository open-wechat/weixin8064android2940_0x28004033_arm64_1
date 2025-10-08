package fk;

import com.eclipsesource.mmv8.ExecuteDetails;

/* loaded from: classes8.dex */
public class k1 extends ExecuteDetails {

    /* renamed from: a, reason: collision with root package name */
    public long f230023a;

    /* renamed from: b, reason: collision with root package name */
    public long f230024b;

    /* renamed from: c, reason: collision with root package name */
    public int f230025c;

    public static void a(k1 k1Var) {
        k1Var.getClass();
        k1Var.f230024b = System.currentTimeMillis();
    }

    public String toString() {
        return "ExecuteDetails{evaluateJSStartTimestampMs=" + this.f230023a + ", evaluateJSEndTimestampMs=" + this.f230024b + ", cacheType=" + this.f230025c + ", codeCacheStatus=" + this.codeCacheStatus + ", flatJSCompileCost=" + this.flatJSCompileCost + ", flatJSRunCost=" + this.flatJSRunCost + ", sourceLength=" + this.sourceLength + '}';
    }
}
