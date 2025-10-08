package com.tencent.mm.plugin.magicbrush;

import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

@cv4.b
/* loaded from: classes8.dex */
public final class n5 extends bv4.w implements x3 {

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f139340d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f139341e;

    public n5() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f139341e = concurrentHashMap;
        concurrentHashMap.put(o4.f139343e, new t23.b(this));
        concurrentHashMap.put(o4.f139344f, new t23.a(this));
    }

    public final void aa(o4 o4Var) {
        ConcurrentHashMap concurrentHashMap = this.f139340d;
        if (concurrentHashMap.get(o4Var) != null) {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) concurrentHashMap.get(o4Var);
            boolean z16 = false;
            if (concurrentLinkedQueue != null && concurrentLinkedQueue.size() == 0) {
                z16 = true;
            }
            if (!z16) {
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushJsEventExtFeatureService", "register eventName:" + o4Var, null);
        k4 k4Var = (k4) this.f139341e.get(o4Var);
        if (k4Var != null) {
            k4Var.a();
        }
    }

    public final void da(o4 o4Var) {
        ConcurrentHashMap concurrentHashMap = this.f139340d;
        if (concurrentHashMap.get(o4Var) != null) {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) concurrentHashMap.get(o4Var);
            boolean z16 = false;
            if (concurrentLinkedQueue != null && concurrentLinkedQueue.size() == 0) {
                z16 = true;
            }
            if (!z16) {
                return;
            }
        }
        concurrentHashMap.remove(o4Var);
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushJsEventExtFeatureService", "unRegister eventName:" + o4Var, null);
        k4 k4Var = (k4) this.f139341e.get(o4Var);
        if (k4Var != null) {
            k4Var.b();
        }
    }

    public void fa(o4 eventName, String data) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(data, "data");
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f139340d.get(eventName);
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                l23.h0 h0Var = (l23.h0) ((m5) it.next()).f139329b.get();
                if (h0Var != null) {
                    h0Var.C(new MBJsEventBase(eventName.name(), data));
                }
            }
        }
    }

    public synchronized void ga(String instanceName, o4 eventName) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        ConcurrentLinkedQueue concurrentLinkedQueue2;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(eventName, "eventName");
        com.tencent.mm.sdk.platformtools.m2.j("MagicBrushJsEventExtFeatureService", "unregisterEventCallback instanceName:" + instanceName + " eventName:" + eventName, null);
        if (eventName == o4.f139342d) {
            for (Map.Entry entry : this.f139340d.entrySet()) {
                for (m5 m5Var : (Iterable) entry.getValue()) {
                    if (kotlin.jvm.internal.o.b(instanceName, m5Var.f139328a) && (concurrentLinkedQueue2 = (ConcurrentLinkedQueue) this.f139340d.get(entry.getKey())) != null) {
                        concurrentLinkedQueue2.remove(m5Var);
                    }
                    da((o4) entry.getKey());
                }
            }
        } else {
            ConcurrentLinkedQueue<m5> concurrentLinkedQueue3 = (ConcurrentLinkedQueue) this.f139340d.get(eventName);
            if (concurrentLinkedQueue3 != null) {
                for (m5 m5Var2 : concurrentLinkedQueue3) {
                    if (kotlin.jvm.internal.o.b(m5Var2.f139328a, instanceName) && (concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f139340d.get(eventName)) != null) {
                        concurrentLinkedQueue.remove(m5Var2);
                    }
                }
            }
            da(eventName);
        }
    }
}
