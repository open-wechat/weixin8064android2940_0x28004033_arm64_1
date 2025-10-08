package gx3;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.UUID;

/* loaded from: classes4.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q0 f256897d = new q0();

    public q0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iD;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startSession$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startSession$1");
        synchronized (r0.d()) {
            try {
                Context context = a3.f181960a;
                if (!nt4.d.f314665h) {
                    iD = w4.d(context);
                } else if (nt4.d.f314662e == -100) {
                    iD = w4.d(context);
                    nt4.d.f314662e = iD;
                } else {
                    ((rd5.t0) rd5.t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
                    m2.j("NetWorkCache", "getIOSNetTypeFromCache, iosNetworkType = " + nt4.d.f314662e, null);
                    iD = nt4.d.f314662e;
                }
                SnsMethodCalculate.markStartTimeMs("access$setNetType$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                r0.f256907h = iD;
                SnsMethodCalculate.markEndTimeMs("access$setNetType$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                r0 r0Var = r0.f256900a;
                SnsMethodCalculate.markStartTimeMs("access$checkSessionValid", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                boolean zI = r0Var.i();
                SnsMethodCalculate.markEndTimeMs("access$checkSessionValid", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                if (zI) {
                    m2.j("MicroMsg.Image.SnsImageLoadReporter", "startSession, already has currentSession", null);
                    SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startSession$1");
                } else {
                    r0.e().clear();
                    SnsMethodCalculate.markStartTimeMs("access$getSessionLock$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    Object obj = r0.f256905f;
                    SnsMethodCalculate.markEndTimeMs("access$getSessionLock$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                    synchronized (obj) {
                        try {
                            String string = UUID.randomUUID().toString();
                            kotlin.jvm.internal.o.f(string, "toString(...)");
                            SnsMethodCalculate.markStartTimeMs("access$setCurrentSession$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                            r0.f256906g = string;
                            SnsMethodCalculate.markEndTimeMs("access$setCurrentSession$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                            StringBuilder sb6 = new StringBuilder("start new session:");
                            SnsMethodCalculate.markStartTimeMs("access$getCurrentSession$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                            String str = r0.f256906g;
                            SnsMethodCalculate.markEndTimeMs("access$getCurrentSession$p", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter");
                            sb6.append(str);
                            m2.j("MicroMsg.Image.SnsImageLoadReporter", sb6.toString(), null);
                        } finally {
                            SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startSession$1");
                        }
                    }
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startSession$1");
                throw th6;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.report.SnsImageLoadReporter$startSession$1");
        return f0Var;
    }
}
