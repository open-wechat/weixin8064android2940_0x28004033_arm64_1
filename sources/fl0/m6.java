package fl0;

import com.tencent.matrix.hook.junwind.JUnwindJni;
import com.tencent.matrix.hook.junwind.PthreadHackJni;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final m6 f231120d = new m6();

    @Override // java.lang.Runnable
    public final void run() {
        gh.h hVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        wn.b bVar = wn.b.f393993a;
        String strB = bVar.b(0);
        linkedHashMap.put("cgroup", strB);
        for (Map.Entry entry : bVar.a(strB).entrySet()) {
            String str = (String) entry.getKey();
            linkedHashMap.put("cgroup-" + str, (String) entry.getValue());
        }
        AtomicInteger atomicInteger = new AtomicInteger(0);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Thread thread = new Thread(new gh.g(atomicInteger, atomicBoolean, "Matrix.JUnwindJNI.test.offsetOnce"), "Matrix.JUnwindJNI.test.offsetOnce");
        thread.start();
        while (atomicInteger.get() == 0) {
        }
        try {
            PthreadHackJni.e(true);
            if (PthreadHackJni.f34066b != 0) {
                hVar = new gh.h(-1, "NoThreadListLock", "");
            } else if (JUnwindJni.f34061d <= 0) {
                String reason = "NoOffset:" + JUnwindJni.f34061d;
                kotlin.jvm.internal.o.g(reason, "reason");
                hVar = new gh.h(-2, reason, "");
            } else {
                hVar = JUnwindJni.a(JUnwindJni.f34064g, thread, JUnwindJni.f34061d) != atomicInteger.get() ? new gh.h(-3, "Mismatch", "") : new gh.h(0, "", "");
            }
            PthreadHackJni.e(false);
            atomicBoolean.set(true);
            gh.h hVarB = gh.e.b();
            gh.h hVarA = gh.e.a();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(hVar.f247105a);
            sb6.append('_');
            String str2 = hVar.f247106b;
            sb6.append(str2);
            sb6.append('_');
            sb6.append(hVar.f247107c);
            linkedHashMap.put("smokeGetThreadByTidOffsetOnce", sb6.toString());
            StringBuilder sb7 = new StringBuilder();
            sb7.append(hVarB.f247105a);
            sb7.append('_');
            String str3 = hVarB.f247106b;
            sb7.append(str3);
            sb7.append('_');
            sb7.append(hVarB.f247107c);
            linkedHashMap.put("smokeTidPriority", sb7.toString());
            StringBuilder sb8 = new StringBuilder();
            sb8.append(hVarA.f247105a);
            sb8.append('_');
            String str4 = hVarA.f247106b;
            sb8.append(str4);
            sb8.append('_');
            sb8.append(hVarA.f247107c);
            linkedHashMap.put("smokeTidAffinity", sb8.toString());
            zn.a.a(1, "ThreadProfiler", null, linkedHashMap, "pthreadCompat", str2, str3, str4);
        } catch (Throwable th6) {
            PthreadHackJni.e(false);
            atomicBoolean.set(true);
            throw th6;
        }
    }
}
