package n33;

import bv4.n0;
import com.tencent.mm.plugin.magicbrush.m5;
import com.tencent.mm.plugin.magicbrush.n5;
import com.tencent.mm.plugin.magicbrush.o4;
import com.tencent.mm.plugin.magicbrush.x3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;

/* loaded from: classes8.dex */
public final class a extends b0 {
    @Override // l23.c0
    public String f() {
        return "startListenToEvent";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        String strOptString = data.optString("eventName");
        m2.j("MBJsApiStartListenToEvent", "eventName:" + strOptString, null);
        try {
            o.d(strOptString);
            t(o4.valueOf(strOptString));
            r().invoke(k());
        } catch (IllegalArgumentException unused) {
            m2.e("MBJsApiStartListenToEvent", "eventName error", null);
            r().invoke(i(x.f295370d));
        }
    }

    public final void t(o4 event) {
        o.g(event, "event");
        x3 x3Var = (x3) n0.c(x3.class);
        String instanceName = e().f302069a;
        WeakReference weakReference = new WeakReference(this.f295323a);
        n5 n5Var = (n5) x3Var;
        synchronized (n5Var) {
            o.g(instanceName, "instanceName");
            m2.j("MagicBrushJsEventExtFeatureService", "registerEventCallback instanceName:" + instanceName + " eventName:" + event, null);
            m5 m5Var = new m5(instanceName, weakReference);
            n5Var.aa(event);
            if (n5Var.f139340d.get(event) == null) {
                n5Var.f139340d.put(event, new ConcurrentLinkedQueue());
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) n5Var.f139340d.get(event);
            if (concurrentLinkedQueue != null) {
                concurrentLinkedQueue.add(m5Var);
            }
        }
    }
}
