package com.tencent.mm.booter;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.service.ProcessService$MMProcessService;

/* loaded from: classes11.dex */
public final class t2 {

    /* renamed from: a, reason: collision with root package name */
    public static final t2 f60664a = new t2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f60665b = oh5.h.a(r2.f60650d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f60666c = oh5.h.b(oh5.i.f319903d, q2.f60646d);

    public static final boolean a() {
        return ((Boolean) f60666c.getValue()).booleanValue();
    }

    public final void b(Context context, Intent intent, String str) {
        if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            c(context, intent, str);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new s2(context, intent, str));
    }

    public final long c(Context context, Intent intent, String str) {
        long jC = CoreService.c();
        intent.putExtra("notfiy_sync_num", jC);
        intent.putExtra("notfiy_recv_time", System.currentTimeMillis());
        ph5.c0.i(268369921, 138, 2147480001, 1000000205).contains(Integer.valueOf(u2.b(intent)));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain", "sendToNotifyReceiver: " + u2.a(intent), null);
        if (com.tencent.mm.sdk.platformtools.a3.f181967h) {
            try {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain", "quitMainProcStandby", null);
                ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).getClass();
                ((r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
                gl0.p1.f254161d.a().k(false);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain", "quitMainProcStandby failed: " + e16.getMessage(), null);
            }
        }
        try {
            d(context, intent);
            e(context, intent);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PushToMain", "sendMsgToNotifyReceiver failed:%s", c4.c(th6));
        }
        if (kotlin.jvm.internal.o.b(str, "msg")) {
            nu0.b.b(u2.b(intent), jC);
        }
        return jC;
    }

    public final void d(Context context, Intent intent) {
        intent.putExtra("notify_from", "broadcast");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain", "sendViaBroadCast: syncNum=" + intent.getLongExtra("notfiy_sync_num", 0L), null);
        if (((Boolean) ((oh5.n) f60665b).getValue()).booleanValue()) {
            context.sendOrderedBroadcast(intent, null);
        } else {
            context.sendBroadcast(intent);
        }
        ql3.f.INSTANCE.idkeyStat(1042L, 60L, 1L, false);
    }

    public final void e(Context context, Intent intent) {
        intent.setClass(context, NotifyReceiver.NotifyReceiverService.class);
        intent.putExtra("notify_from", "service");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain", "sendViaService: syncNum=" + intent.getLongExtra("notfiy_sync_num", 0L), null);
        k0 k0Var = o0.f60626a;
        o0 o0Var = (o0) o0.f60627b.getValue();
        Intent intent2 = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) ProcessService$MMProcessService.class);
        boolean z16 = gu4.h0.f256195a;
        gu4.h0.b("MicroMsg.PushToMain", intent2);
        o0Var.b(context, intent, "mm", true, intent2);
        ql3.f.INSTANCE.idkeyStat(1042L, 62L, 1L, false);
    }
}
