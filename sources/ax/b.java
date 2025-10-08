package ax;

import android.os.SystemClock;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.ipc.GetSimpleDnsRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements CronetLogic.CronetDnsCallback {

    /* renamed from: a */
    public static final b f10195a = new b();

    @Override // com.tencent.mars.cdn.CronetLogic.CronetDnsCallback
    public final String[] dns(String str) throws InterruptedException {
        String[] strArr;
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (str == null || str.length() == 0) {
            strArr = new String[0];
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            AtomicReference atomicReference = new AtomicReference();
            String PROCESS_PUSH = z9.f182650b;
            o.f(PROCESS_PUSH, "PROCESS_PUSH");
            o.d(str);
            com.tencent.mm.ipcinvoker.f.a(PROCESS_PUSH, new GetSimpleDnsRequest(str, 2000, true, 0, false), new se0.c(), new a(atomicReference, countDownLatch));
            try {
                countDownLatch.await(10L, TimeUnit.SECONDS);
            } catch (Exception e16) {
                m2.e("MicroMsg.CronetSetupSplashPreloadService", "SimpleDnsCallback, await ipc result get exception:" + e16, null);
            }
            strArr = (String[]) atomicReference.get();
            if (strArr == null) {
                strArr = new String[0];
            }
        }
        StringBuilder sb6 = new StringBuilder("SimpleDnsCallback complete, ");
        sb6.append(str);
        sb6.append(" -> ");
        String string = Arrays.toString(strArr);
        o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", cost:");
        sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb6.append("ms");
        m2.j("MicroMsg.CronetSetupSplashPreloadService", sb6.toString(), null);
        return strArr;
    }
}
