package vi;

import android.os.Debug;
import android.os.Process;
import com.tencent.matrix.util.MemInfo;
import com.tencent.matrix.util.PssInfo;

/* loaded from: classes10.dex */
public final class o {
    public o(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.matrix.util.MemInfo[] a() {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi.o.a():com.tencent.matrix.util.MemInfo[]");
    }

    public final MemInfo b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        y yVar = PssInfo.f34526s;
        Debug.MemoryInfo[] processMemoryInfo = p.f381937a.getProcessMemoryInfo(new int[]{new Integer[]{Integer.valueOf(Process.myPid())}[0].intValue()});
        kotlin.jvm.internal.o.f(processMemoryInfo, "MemInfoFactory.activityM\u2026ss.myPid()).toIntArray())");
        Debug.MemoryInfo memoryInfo = (Debug.MemoryInfo) ph5.z.L(processMemoryInfo);
        MemInfo memInfo = new MemInfo(null, null, null, null, null, memoryInfo != null ? yVar.a(memoryInfo) : new PssInfo(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, null), yVar.b(), null, com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, null);
        memInfo.f34509d = System.currentTimeMillis() - jCurrentTimeMillis;
        return memInfo;
    }
}
