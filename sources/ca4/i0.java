package ca4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.plugin.trafficmonitor.TrafficClickFlowReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

@cv4.b
/* loaded from: classes11.dex */
public class i0 extends bv4.w implements ab0.t, ab0.u {

    /* renamed from: d, reason: collision with root package name */
    public static final String f21394d = y9.a();

    /* renamed from: e, reason: collision with root package name */
    public static final List f21395e = new ArrayList();

    public void aa(int i16, Map map, long j16) {
        List list = f21395e;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((ab0.s) it.next()).a(i16, map, j16);
            }
        }
    }

    public final void da(String str, int i16) {
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.Intent.ACTION_NET_STATS");
        intent.setPackage(a3.f181961b);
        intent.putExtra("ui", str);
        intent.putExtra("opCode", i16);
        ((t0) t0.f344539d).h(new k0(this, intent), "TrafficMonitorBroadcast");
    }

    @Override // bv4.w
    public void onCreate(final Context context) {
        ((t0) t0.f344539d).g(new Runnable() { // from class: ca4.i0$$a
            @Override // java.lang.Runnable
            public final void run() {
                zh1.x xVarDa;
                i0 i0Var = this.f21396d;
                Context context2 = context;
                i0Var.getClass();
                IntentFilter intentFilter = new IntentFilter("com.tencent.mm.Intent.ACTION_NET_STATS");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                if (eo.h.a(33)) {
                    context2.registerReceiver(new TrafficClickFlowReceiver(), intentFilter);
                } else {
                    context2.registerReceiver(new TrafficClickFlowReceiver(), intentFilter, 2);
                }
                for (g0 g0Var : ((ConcurrentHashMap) o0.b().f21420a).values()) {
                    synchronized (g0Var) {
                        if (!g0Var.f21382j) {
                            g0Var.f21382j = true;
                            g0Var.f21380h = new f0(g0Var);
                            try {
                                g0Var.f21381i = ((t0) t0.f344539d).d(g0Var.f21380h, 0L, g0Var.f21351b);
                            } catch (IllegalArgumentException e16) {
                                m2.e("MicroMsg.TrafficInspector", "timer.schedule got an IllegalArgumentException, %s", e16.getMessage());
                            }
                        }
                    }
                }
                j0 j0Var = new j0(i0Var);
                if (eo.h.a(33)) {
                    context2.registerReceiver(j0Var, new IntentFilter("com.tencent.mm.Intent.ACTION_START_TRAFFIC_COLLECTOR"));
                } else {
                    context2.registerReceiver(j0Var, new IntentFilter("com.tencent.mm.Intent.ACTION_START_TRAFFIC_COLLECTOR"), 2);
                }
                v vVar = v.f21439a;
                wt.e0 e0Var = (wt.e0) bv4.n0.c(wt.e0.class);
                if (e0Var == null || (xVarDa = ((vt.i0) e0Var).da()) == null) {
                    return;
                }
                xVarDa.a0(0, vVar);
            }
        });
    }
}
