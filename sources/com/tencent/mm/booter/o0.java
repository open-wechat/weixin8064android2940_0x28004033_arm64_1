package com.tencent.mm.booter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tencent.mars.comm.WakerLock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f60626a = new k0(null);

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f60627b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f60628c;

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f60629d;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f60627b = oh5.h.b(iVar, i0.f60486d);
        f60628c = oh5.h.b(iVar, h0.f60482d);
        f60629d = oh5.h.b(iVar, j0.f60492d);
    }

    public final void a(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        gu4.l lVar = (gu4.l) gu4.f0.f256187a.get(str);
        if (lVar != null) {
            synchronized (((o0) f60627b.getValue())) {
                List list = (List) ((Map) f60628c.getValue()).get(str);
                if (list != null) {
                    ph5.h0.A(list, new m0(lVar, arrayList));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l0 l0Var = (l0) it.next();
            b(context, l0Var.f60501c, l0Var.f60500b, false, l0Var.f60503e);
        }
    }

    public final void b(Context context, Intent serviceIntent, String processName, boolean z16, Intent processServiceIntent) {
        WakerLock wakerLockA;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(serviceIntent, "serviceIntent");
        kotlin.jvm.internal.o.g(processName, "processName");
        kotlin.jvm.internal.o.g(processServiceIntent, "processServiceIntent");
        ComponentName component = serviceIntent.getComponent();
        String className = component != null ? component.getClassName() : null;
        if (className == null || className.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.MMServiceHelperKt", "null class: class=" + className + ", process=" + processName, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.MMServiceHelperKt", "startService: class=" + className + ", process=" + processName, null);
        serviceIntent.putExtra("class_name", className);
        gu4.j0.a(0L, 1L, false);
        k0 k0Var = f60626a;
        WakerLock wakerLockA2 = k0.a(k0Var);
        if (wakerLockA2 != null) {
            wakerLockA2.lock(1000L, "MMServiceHelperKt");
        }
        gu4.l lVar = (gu4.l) gu4.f0.f256187a.get(processName);
        if (lVar == null) {
            synchronized (((o0) f60627b.getValue())) {
                Map map = (Map) f60628c.getValue();
                Object linkedList = map.get(processName);
                if (linkedList == null) {
                    linkedList = new LinkedList();
                    map.put(processName, linkedList);
                }
                serviceIntent.putExtra("notify_service_pending", true);
                l0 l0Var = new l0(processName, serviceIntent, z16, processServiceIntent);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.MMServiceHelperKt", "add pending " + l0Var.f60499a + ": syncNum=" + l0Var.f60501c.getLongExtra("notfiy_sync_num", 0L), null);
                ((List) linkedList).add(l0Var);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.MMServiceHelperKt", "startProcessService: process=".concat(processName), null);
            gu4.f0.c(context, processName, processServiceIntent);
            gu4.j0.a(1L, 1L, false);
            try {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.MMServiceHelperKt", "startProcessService: result=" + context.getApplicationContext().bindService(processServiceIntent, new n0(processServiceIntent, className, processName, this, context), 1), null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.MMServiceHelperKt", "startProcessService err: " + e16.getMessage(), null);
            }
            return;
        }
        try {
            try {
                a(context, processName);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.MMServiceHelperKt", "startService: syncNum=" + serviceIntent.getLongExtra("notfiy_sync_num", 0L), null);
                lVar.startService(serviceIntent);
                wakerLockA = k0.a(k0Var);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.MMServiceHelperKt", "startService err: " + e17.getMessage(), null);
                gu4.f0.f256187a.remove(processName);
                if (z16) {
                    serviceIntent.putExtra("notify_service_retry", serviceIntent.getIntExtra("notify_service_retry", 0) + 1);
                    b(context, serviceIntent, processName, false, processServiceIntent);
                    gu4.j0.a(5L, 1L, false);
                }
                wakerLockA = k0.a(f60626a);
                if (wakerLockA != null) {
                }
            }
            if (wakerLockA != null) {
                wakerLockA.unLock();
            }
            gu4.j0.a(6L, 1L, false);
        } catch (Throwable th6) {
            WakerLock wakerLockA3 = k0.a(f60626a);
            if (wakerLockA3 != null) {
                wakerLockA3.unLock();
            }
            throw th6;
        }
    }
}
