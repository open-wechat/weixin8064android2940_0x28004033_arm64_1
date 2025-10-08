package fd;

import android.app.ActivityManager;
import android.os.Debug;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes8.dex */
public enum b0 {
    INST;


    /* renamed from: e, reason: collision with root package name */
    public static final String[] f227818e = {"summary.native-heap", "summary.graphics"};

    public static a0 a(Debug.MemoryInfo memoryInfo) {
        a0 a0Var = new a0();
        if (memoryInfo == null) {
            return a0Var;
        }
        a0Var.f227805a = memoryInfo.getTotalPss() / 1024;
        a0Var.f227806b = memoryInfo.nativePss / 1024;
        a0Var.f227807c = memoryInfo.dalvikPss / 1024;
        a0Var.f227808d = x8.D1(memoryInfo.getMemoryStat("summary.graphics"), 0) / 1024;
        a0Var.f227809e = x8.D1(memoryInfo.getMemoryStat("summary.system"), 0) / 1024;
        a0Var.f227810f = x8.D1(memoryInfo.getMemoryStat("summary.total-swap"), 0) / 1024;
        a0Var.f227811g = x8.D1(memoryInfo.getMemoryStat("summary.java-heap"), 0) / 1024;
        a0Var.f227812h = x8.D1(memoryInfo.getMemoryStat("summary.private-other"), 0) / 1024;
        a0Var.f227813i = x8.D1(memoryInfo.getMemoryStat("summary.code"), 0) / 1024;
        a0Var.f227814j = x8.D1(memoryInfo.getMemoryStat("summary.stack"), 0) / 1024;
        StringBuilder sb6 = new StringBuilder(100);
        Map<String, String> memoryStats = memoryInfo.getMemoryStats();
        for (String str : memoryStats.keySet()) {
            if (!x8.K0(str) && xn.a.b(f227818e, str)) {
                sb6.append(str);
                sb6.append(":");
                String str2 = memoryStats.get(str);
                Objects.requireNonNull(str2);
                sb6.append(x8.D1(str2, 0) / 1024);
                sb6.append("m ");
                sb6.append(System.getProperty("line.separator"));
            }
        }
        a0Var.f227815k = sb6.toString();
        return a0Var;
    }

    public a0 h() {
        Debug.MemoryInfo[] processMemoryInfo;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        return a((activityManager == null || (processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{iMyPid})) == null || processMemoryInfo.length <= 0) ? null : processMemoryInfo[0]);
    }
}
