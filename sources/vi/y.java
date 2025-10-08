package vi;

import android.os.Debug;
import com.tencent.matrix.util.PssInfo;
import java.util.Map;

/* loaded from: classes10.dex */
public final class y {
    public y(kotlin.jvm.internal.i iVar) {
    }

    public final PssInfo a(Debug.MemoryInfo memoryInfo) {
        kotlin.jvm.internal.o.g(memoryInfo, "memoryInfo");
        PssInfo pssInfo = new PssInfo(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null);
        pssInfo.f34527d = memoryInfo.getTotalPss();
        Map<String, String> memoryStats = memoryInfo.getMemoryStats();
        x xVar = x.f381945d;
        pssInfo.f34528e = xVar.a(memoryStats, "summary.java-heap");
        pssInfo.f34529f = xVar.a(memoryStats, "summary.native-heap");
        pssInfo.f34533m = xVar.a(memoryStats, "summary.code");
        pssInfo.f34534n = xVar.a(memoryStats, "summary.stack");
        pssInfo.f34530g = xVar.a(memoryStats, "summary.graphics");
        pssInfo.f34535o = xVar.a(memoryStats, "summary.private-other");
        pssInfo.f34531h = xVar.a(memoryStats, "summary.system");
        pssInfo.f34532i = xVar.a(memoryStats, "summary.total-swap");
        int i16 = pssInfo.f34528e;
        Object objA = c0.a(Debug.MemoryInfo.class, "dalvikSwappedOut", memoryInfo);
        if (objA == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        pssInfo.f34536p = i16 + ((Integer) objA).intValue();
        int i17 = pssInfo.f34529f;
        Object objA2 = c0.a(Debug.MemoryInfo.class, "nativeSwappedOut", memoryInfo);
        if (objA2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        pssInfo.f34537q = i17 + ((Integer) objA2).intValue();
        int i18 = pssInfo.f34535o;
        Object objA3 = c0.a(Debug.MemoryInfo.class, "otherSwappedOut", memoryInfo);
        if (objA3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        pssInfo.f34538r = i18 + ((Integer) objA3).intValue();
        return pssInfo;
    }

    public final PssInfo b() {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        return a(memoryInfo);
    }
}
