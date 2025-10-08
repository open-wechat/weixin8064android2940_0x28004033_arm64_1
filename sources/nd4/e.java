package nd4;

import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f310402a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f310403b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f310404c;

    /* renamed from: d, reason: collision with root package name */
    public final String f310405d;

    /* renamed from: e, reason: collision with root package name */
    public final String f310406e;

    /* renamed from: f, reason: collision with root package name */
    public final String f310407f;

    /* renamed from: g, reason: collision with root package name */
    public final String f310408g;

    public e(JSONObject BTBatteryTemp, JSONObject CTCpuTemp, JSONObject PTDeviceTemp, String avgCurrentValue, String avgMemoryPss, String avgCpuLoad, String cpuLoadInfo) {
        kotlin.jvm.internal.o.g(BTBatteryTemp, "BTBatteryTemp");
        kotlin.jvm.internal.o.g(CTCpuTemp, "CTCpuTemp");
        kotlin.jvm.internal.o.g(PTDeviceTemp, "PTDeviceTemp");
        kotlin.jvm.internal.o.g(avgCurrentValue, "avgCurrentValue");
        kotlin.jvm.internal.o.g(avgMemoryPss, "avgMemoryPss");
        kotlin.jvm.internal.o.g(avgCpuLoad, "avgCpuLoad");
        kotlin.jvm.internal.o.g(cpuLoadInfo, "cpuLoadInfo");
        this.f310402a = BTBatteryTemp;
        this.f310403b = CTCpuTemp;
        this.f310404c = PTDeviceTemp;
        this.f310405d = avgCurrentValue;
        this.f310406e = avgMemoryPss;
        this.f310407f = avgCpuLoad;
        this.f310408g = cpuLoadInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f310402a, eVar.f310402a) && kotlin.jvm.internal.o.b(this.f310403b, eVar.f310403b) && kotlin.jvm.internal.o.b(this.f310404c, eVar.f310404c) && kotlin.jvm.internal.o.b(this.f310405d, eVar.f310405d) && kotlin.jvm.internal.o.b(this.f310406e, eVar.f310406e) && kotlin.jvm.internal.o.b(this.f310407f, eVar.f310407f) && kotlin.jvm.internal.o.b(this.f310408g, eVar.f310408g);
    }

    public int hashCode() {
        return (((((((((((this.f310402a.hashCode() * 31) + this.f310403b.hashCode()) * 31) + this.f310404c.hashCode()) * 31) + this.f310405d.hashCode()) * 31) + this.f310406e.hashCode()) * 31) + this.f310407f.hashCode()) * 31) + this.f310408g.hashCode();
    }

    public String toString() {
        return "ProfileReportInfo(BTBatteryTemp=" + this.f310402a + ", CTCpuTemp=" + this.f310403b + ", PTDeviceTemp=" + this.f310404c + ", avgCurrentValue=" + this.f310405d + ", avgMemoryPss=" + this.f310406e + ", avgCpuLoad=" + this.f310407f + ",cpuLoadInfo:" + this.f310408g + ')';
    }
}
