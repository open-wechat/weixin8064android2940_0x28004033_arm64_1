package wh;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f391950a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f391951b = new ConcurrentHashMap();

    public static e a(int i16) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f391950a;
        Throwable th6 = (Throwable) concurrentHashMap.get(Integer.valueOf(i16));
        if (th6 == null) {
            return new e();
        }
        String stackTraceString = Log.getStackTraceString(th6);
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) f391951b;
        e eVar = (e) concurrentHashMap2.get(stackTraceString);
        if (eVar != null) {
            concurrentHashMap.remove(Integer.valueOf(i16));
            eVar.f391949b++;
            return eVar;
        }
        e eVar2 = new e(stackTraceString);
        eVar2.f391949b++;
        concurrentHashMap2.put(stackTraceString, eVar2);
        concurrentHashMap.remove(Integer.valueOf(i16));
        return eVar2;
    }
}
