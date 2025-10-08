package hv4;

import android.media.AudioManager;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;
import pn.o;

/* loaded from: classes11.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e f265349d = new e();

    public e() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            if (eo.h.a(31)) {
                TelephonyManager telephonyManager = k.f265353e;
                if (telephonyManager != null) {
                    k.f265352d.getClass();
                    g gVar = (g) ((n) k.f265362q).getValue();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(256);
                    arrayList.add(gVar);
                    Collections.reverse(arrayList);
                    ie0.a.d(telephonyManager, arrayList.toArray(), "com/tencent/mm/telephony/feature/TelephonyFeatureService$1", "invoke", "()V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                    telephonyManager.listen((PhoneStateListener) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.f(telephonyManager, "com/tencent/mm/telephony/feature/TelephonyFeatureService$1", "invoke", "()V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
                }
            } else {
                TelephonyManager telephonyManager2 = k.f265353e;
                if (telephonyManager2 != null) {
                    Executor executorA = o.f328977a.a("MicroMsg.TelephonyFeatureService.telephony", null);
                    k.f265352d.getClass();
                    telephonyManager2.registerTelephonyCallback(executorA, (f) ((n) k.f265363r).getValue());
                }
                Object systemService = a3.f181960a.getSystemService("audio");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                Executor executorA2 = o.f328977a.a("MicroMsg.TelephonyFeatureService.audio", null);
                k.f265352d.getClass();
                ((AudioManager) systemService).addOnModeChangedListener(executorA2, (f) ((n) k.f265363r).getValue());
            }
        } catch (SecurityException e16) {
            m2.e("MicroMsg.TelephonyFeatureService", "listen telephony failed cause %s", e16.getCause());
        }
        return f0.f319900a;
    }
}
