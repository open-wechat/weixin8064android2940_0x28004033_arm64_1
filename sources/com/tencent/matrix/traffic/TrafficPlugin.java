package com.tencent.matrix.traffic;

import com.tencent.cso.CsoLoader;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ui.a;
import vi.j;
import vi.m;
import xh.b;

/* loaded from: classes11.dex */
public class TrafficPlugin extends b {

    /* renamed from: i */
    public static final Map f34499i = new ConcurrentHashMap();

    /* renamed from: m */
    public static final Map f34500m = new ConcurrentHashMap();

    /* renamed from: h */
    public final a f34501h;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("matrix-traffic");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/matrix/traffic/TrafficPlugin", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/matrix/traffic/TrafficPlugin", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public TrafficPlugin(a aVar) {
        this.f34501h = aVar;
    }

    private static native void nativeClearTrafficInfo();

    private static native String nativeGetAllStackTraceTrafficInfo();

    private static native String nativeGetNativeBackTraceByKey(String str);

    private static native String nativeGetTrafficInfo();

    private static native HashMap<String, String> nativeGetTrafficInfoMap(int i16);

    private static native void nativeInitMatrixTraffic(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, String[] strArr);

    private static native void nativeReleaseMatrixTraffic();

    private static void setFdStackTrace(String str) {
        StringBuilder sb6 = new StringBuilder();
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            sb6.append(stackTraceElement.toString());
            sb6.append("\n");
        }
        String string = sb6.toString();
        String str2 = m.f381933a;
        byte[] bArrDigest = ((MessageDigest) m.f381936d.get()).digest(string.getBytes());
        int length = bArrDigest.length;
        StringBuffer stringBuffer = new StringBuffer(length * 2);
        int i16 = length + 0;
        for (int i17 = 0; i17 < i16; i17++) {
            byte b16 = bArrDigest[i17];
            char[] cArr = m.f381935c;
            char c16 = cArr[(b16 & 240) >> 4];
            char c17 = cArr[b16 & 15];
            stringBuffer.append(c16);
            stringBuffer.append(c17);
        }
        String string2 = stringBuffer.toString();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f34499i;
        if (!concurrentHashMap.containsKey(string2)) {
            concurrentHashMap.put(string2, sb6.toString());
        }
        ((ConcurrentHashMap) f34500m).put(str, string2);
    }

    @Override // xh.b
    public void e() {
        if (this.f423598g == 2) {
            return;
        }
        super.e();
        j.c("TrafficPlugin", "start", new Object[0]);
        a aVar = this.f34501h;
        ArrayList arrayList = (ArrayList) aVar.f373068f;
        nativeInitMatrixTraffic(aVar.f373063a, aVar.f373064b, aVar.f373065c, aVar.f373066d, aVar.f373067e, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public void f() {
        ((ConcurrentHashMap) f34500m).clear();
        ((ConcurrentHashMap) f34499i).clear();
        nativeClearTrafficInfo();
    }

    public String g(String str) {
        return !this.f34501h.f373066d ? "" : nativeGetNativeBackTraceByKey(str);
    }

    public HashMap h(int i16) {
        return nativeGetTrafficInfoMap(i16);
    }
}
