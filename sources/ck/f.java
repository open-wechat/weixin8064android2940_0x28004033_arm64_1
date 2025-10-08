package ck;

import android.content.Context;
import com.tencent.mm.app.plugin.worker.DBDataCleanWorkManger;
import com.tencent.mm.repairer.config.msgrefactor.RepairerConfigDataCleanDelayTime;
import com.tencent.mm.repairer.config.msgrefactor.RepairerConfigDataCleanInterval;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Calendar;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import ph5.c0;
import sn0.f0;
import sn0.g0;
import t5.l0;
import t5.m0;
import t5.t0;

@cv4.b
/* loaded from: classes7.dex */
public final class f extends bv4.w implements sn0.p {

    /* renamed from: d, reason: collision with root package name */
    public final String f24384d = "MicroMsg.DBDataCleanService";

    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aa(android.content.Context r4, boolean r5) {
        /*
            r3 = this;
            sn0.f0 r0 = sn0.g0.U0
            r0.getClass()
            oh5.g r0 = sn0.f0.f357589b
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2b
            ck.m r0 = com.tencent.mm.app.plugin.worker.DBDataCleanWorkManger.f51104m
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            r1 = 11
            int r0 = r0.get(r1)
            r1 = 1
            if (r1 > r0) goto L28
            r2 = 7
            if (r0 > r2) goto L28
            goto L29
        L28:
            r1 = 0
        L29:
            if (r1 != 0) goto L2d
        L2b:
            if (r5 == 0) goto L39
        L2d:
            rd5.u0 r5 = rd5.t0.f344539d
            ck.e r0 = new ck.e
            r0.<init>(r4)
            rd5.t0 r5 = (rd5.t0) r5
            r5.g(r0)
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ck.f.aa(android.content.Context, boolean):void");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        boolean z16;
        kotlin.jvm.internal.o.g(context, "context");
        g0.U0.getClass();
        if (((Boolean) ((oh5.n) f0.f357589b).getValue()).booleanValue()) {
            try {
                u5.w.c(context);
                z16 = true;
            } catch (Exception e16) {
                m2.e(this.f24384d, "checkWorkManagerInit error", e16);
                z16 = false;
            }
            if (z16) {
                m mVar = DBDataCleanWorkManger.f51104m;
                DBDataCleanWorkManger.f51106o = c0.i(s.class, b.class, v.class, z.class, x.class, d.class);
                if (((Number) ((oh5.n) DBDataCleanWorkManger.f51105n).getValue()).intValue() != 1) {
                    m2.j("MicroMsg.DBDataCleanWorkManger", "[WorkManager]startAutoDBDataClean closed.", null);
                    return;
                }
                m2.j("MicroMsg.DBDataCleanWorkManger", "use workManager.", null);
                long jC = qy1.d.g().c(new RepairerConfigDataCleanInterval()) * 60 * 1000;
                if (DBDataCleanWorkManger.f51107p == jC) {
                    m2.j("MicroMsg.DBDataCleanWorkManger", "startAutoDBDataClean, timeThreshold not changed", null);
                    return;
                }
                DBDataCleanWorkManger.f51107p = jC;
                long jC2 = qy1.d.g().c(new RepairerConfigDataCleanDelayTime()) * 60 * 1000;
                if (jC2 <= 0) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(System.currentTimeMillis());
                    calendar.set(11, 1);
                    calendar.set(12, 0);
                    calendar.set(13, 0);
                    calendar.set(14, 0);
                    if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
                        calendar.add(6, 1);
                    }
                    jC2 = (calendar.getTimeInMillis() - System.currentTimeMillis()) + 300000;
                }
                long j16 = DBDataCleanWorkManger.f51107p;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                t0 t0VarA = ((l0) new l0(DBDataCleanWorkManger.class, j16, timeUnit).d(jC2, timeUnit)).a();
                kotlin.jvm.internal.o.f(t0VarA, "build(...)");
                new u5.h(u5.w.c(context), "auto_db_data_clean", t5.n.REPLACE, Collections.singletonList((m0) t0VarA), null).a();
                m2.j("MicroMsg.DBDataCleanWorkManger", "enqueue work, initialDelay: " + jC2, null);
            }
        }
    }
}
