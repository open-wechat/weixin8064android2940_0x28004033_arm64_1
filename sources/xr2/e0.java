package xr2;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import nt0.w1;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f427236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f427237e;

    public e0(l0 l0Var, b4 b4Var) {
        this.f427236d = l0Var;
        this.f427237e = b4Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        l0 l0Var = this.f427236d;
        l0Var.getClass();
        boolean z16 = kc.c() - l0Var.f427256f > 1800000;
        if (z16) {
            l0Var.f427256f = kc.c();
        }
        if (z16) {
            zr2.a.f447209d.x0();
        }
        l0Var.getClass();
        b4 b4Var = this.f427237e;
        Map mapC = da.c(b4Var.f395292p, "ForcePushId", null);
        String str = mapC != null ? (String) mapC.get(".ForcePushId") : null;
        if (str != null) {
            m2.j("MicroMsg.ForceNotifyService", "received msg! MsgSource:%s FromUserName:%s source:%s", b4Var.f395292p, b4Var.f395284e, str);
            String strG = j1.g(b4Var.f395284e);
            boolean zB = kotlin.jvm.internal.o.b(w1.s(), strG);
            ConcurrentLinkedQueue concurrentLinkedQueue = l0Var.f427259i;
            if (zB || concurrentLinkedQueue.contains(strG)) {
                m2.s("MicroMsg.ForceNotifyService", "ERROR! no show! notifyList=" + concurrentLinkedQueue, null);
            } else if (l0Var.ma(str)) {
                m2.j("MicroMsg.ForceNotifyService", "fromUser=" + strG + " isNeedNotify=true", null);
                yr2.j jVarG0 = zr2.a.f447209d.G0(str);
                if (jVarG0 != null) {
                    l0Var.f427258h.post(new g0(l0Var, jVarG0));
                }
            } else {
                m2.s("MicroMsg.ForceNotifyService", "ERROR! no show!", null);
            }
        }
        l0Var.getClass();
        yr2.o oVarIa = l0Var.Ia(j1.g(b4Var.f395287h));
        if (oVarIa == null) {
            m2.s("MicroMsg.ForceNotifyService", "ERROR! no show!", null);
            return;
        }
        String str2 = oVarIa.f438946d;
        m2.j("MicroMsg.ForceNotifyService", "receive msg! livePushId:%s", str2);
        if (l0Var.ma(str2)) {
            l0Var.f427258h.post(new f0(l0Var, oVarIa));
        } else {
            m2.s("MicroMsg.ForceNotifyService", "ERROR! no show!", null);
        }
    }
}
