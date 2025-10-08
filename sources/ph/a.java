package ph;

import java.util.Arrays;
import kotlin.jvm.internal.o;
import qh.h;
import qh.p;

/* loaded from: classes11.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final h[] f327118a;

    /* renamed from: b, reason: collision with root package name */
    public final p[] f327119b;

    /* renamed from: c, reason: collision with root package name */
    public final rh.b f327120c;

    public a(h[] appBgSumPssMonitorConfigs, p[] processBgMemoryMonitorConfigs, rh.b trimMemoryConfig) {
        o.g(appBgSumPssMonitorConfigs, "appBgSumPssMonitorConfigs");
        o.g(processBgMemoryMonitorConfigs, "processBgMemoryMonitorConfigs");
        o.g(trimMemoryConfig, "trimMemoryConfig");
        this.f327118a = appBgSumPssMonitorConfigs;
        this.f327119b = processBgMemoryMonitorConfigs;
        this.f327120c = trimMemoryConfig;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f327118a, aVar.f327118a) && o.b(this.f327119b, aVar.f327119b) && o.b(this.f327120c, aVar.f327120c);
    }

    public int hashCode() {
        h[] hVarArr = this.f327118a;
        int iHashCode = (hVarArr != null ? Arrays.hashCode(hVarArr) : 0) * 31;
        p[] pVarArr = this.f327119b;
        int iHashCode2 = (iHashCode + (pVarArr != null ? Arrays.hashCode(pVarArr) : 0)) * 31;
        rh.b bVar = this.f327120c;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "MemoryCanaryConfig(appBgSumPssMonitorConfigs=" + Arrays.toString(this.f327118a) + ", processBgMemoryMonitorConfigs=" + Arrays.toString(this.f327119b) + ", trimMemoryConfig=" + this.f327120c + ")";
    }
}
