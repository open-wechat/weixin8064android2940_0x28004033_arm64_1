package py1;

import ah0.v;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Vector;
import kotlin.jvm.internal.o;
import py1.k;
import rg0.j1;

/* loaded from: classes11.dex */
public final class o {

    /* renamed from: a */
    public static final o f331843a = new o();

    /* renamed from: b */
    public static final HashMap f331844b = new HashMap();

    /* renamed from: c */
    public static final Vector f331845c = new Vector();

    /* renamed from: d */
    public static final BroadcastReceiver f331846d;

    /* renamed from: e */
    public static final oh5.g f331847e;

    /* renamed from: f */
    public static final oh5.g f331848f;

    static {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.tencent.mm.plugin.expt.resource.MMResReporter$reportReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Objects.toString(context);
                if (intent != null) {
                    intent.getAction();
                }
                if (o.b(intent != null ? intent.getAction() : null, "com.tencent.mm.plugin.expt.resource.MMResReporter")) {
                    py1.o.f331843a.d(k.f331837d);
                }
            }
        };
        f331846d = broadcastReceiver;
        if (eo.h.a(33)) {
            Context context = a3.f181960a;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.tencent.mm.plugin.expt.resource.MMResReporter");
            context.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            Context context2 = a3.f181960a;
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("com.tencent.mm.plugin.expt.resource.MMResReporter");
            context2.registerReceiver(broadcastReceiver, intentFilter2, 4);
        }
        f331847e = oh5.h.a(l.f331840d);
        f331848f = oh5.h.a(m.f331841d);
    }

    public final int a() {
        eo4.e eVar;
        r4 r4VarH = r4.H("startup_cost_info");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        int iN = r4VarH.n("device_benchmark_level", Integer.MIN_VALUE);
        if (iN != Integer.MIN_VALUE) {
            return iN;
        }
        int i16 = 0;
        if (!a3.q()) {
            return 0;
        }
        try {
            eVar = (eo4.e) j1.s(eo4.e.class);
        } catch (Throwable th6) {
            m2.n("MMResReporter", th6, "[tomys] Cannot get config value, return 0 as benchmark level.", new Object[0]);
        }
        if (eVar == null) {
            m2.e("MMResReporter", "[tomys] Cannot get config service on main process, return 0 as benchmark level.", null);
            return 0;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) eVar).b().b("ClientBenchmarkLevel", Integer.MIN_VALUE);
        if (iB >= 0) {
            r4VarH.x("device_benchmark_level", iB);
            i16 = iB;
        } else {
            m2.e("MMResReporter", "[tomys] Cannot get config value, return 0 as benchmark level.", null);
        }
        return i16;
    }

    public final int b(j item) {
        kotlin.jvm.internal.o.g(item, "item");
        HashMap map = f331844b;
        if (!map.containsKey(item.f331833d)) {
            map.put(item.f331833d, 1);
            return 1;
        }
        Integer num = (Integer) map.get(item.f331833d);
        if (num == null) {
            num = 0;
        }
        int iIntValue = 1 + num.intValue();
        map.put(item.f331833d, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public final boolean c(d0 sampleKey) {
        kotlin.jvm.internal.o.g(sampleKey, "sampleKey");
        try {
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(sampleKey, 10);
            if (iSa < 1000) {
                if (iSa < 1) {
                    return false;
                }
                if (Math.abs(j1.b().h() % 1000) > iSa) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th6) {
            m2.n("MMResReporter", th6, "get sample err:%s", sampleKey);
            return false;
        }
    }

    public final void d(k reportScene) {
        kotlin.jvm.internal.o.g(reportScene, "reportScene");
        boolean zC = c(d0.clicfg_activity_cost_sample_and);
        int iG = m2.g();
        Vector vector = f331845c;
        if (iG <= 1) {
            reportScene.toString();
            vector.size();
        }
        if (!vector.isEmpty()) {
            try {
                if (!zC) {
                    vector.clear();
                    return;
                }
                ArrayList arrayList = new ArrayList(vector);
                vector.clear();
                v.N("MMResRepThread", new n(arrayList));
            } catch (Throwable th6) {
                m2.n("MMResReporter", th6, "tryReport err", new Object[0]);
            }
        }
    }
}
