package com.tencent.mm.feature.performance.adpf;

import android.os.Process;
import com.tencent.matrix.hook.junwind.PthreadHackJni;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class l2 implements Runnable {

    /* renamed from: d */
    public static final l2 f63501d = new l2();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        r6[] r6VarArrE;
        boolean z16 = p2.f63519a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        wn.b bVar = wn.b.f393993a;
        String strB = bVar.b(0);
        linkedHashMap.put("cgroup", strB);
        String str = (String) bVar.a(strB).get("cpuset");
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int iMyTid = Process.myTid();
        ph5.p0 p0Var = ph5.p0.f327427d;
        r6 r6Var = new r6("/proc/" + iMyTid + "/task/");
        try {
            if (r6Var.w() && (r6VarArrE = r6Var.E()) != null) {
                ArrayList arrayList = new ArrayList(r6VarArrE.length);
                for (r6 r6Var2 : r6VarArrE) {
                    if (r6Var2.w()) {
                        try {
                            String name = r6Var2.getName();
                            kotlin.jvm.internal.o.f(name, "getName(...)");
                            arrayList.add(Integer.valueOf(Integer.parseInt(name)));
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LinuxFileSamplerForTestOnly", e16, "parse thread error: " + r6Var2.getName(), new Object[0]);
                        }
                    }
                }
                p0Var = arrayList;
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LinuxFileSamplerForTestOnly", e17, "list thread dir error", new Object[0]);
        }
        Iterator<E> it = p0Var.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            String str3 = (String) bVar.a(bVar.b(iIntValue)).get("cpuset");
            if (str3 != null) {
                String strConcat = PthreadHackJni.d() ? str3 + '-' + gh.c.b(PthreadHackJni.b(iIntValue)) : str3.concat("-?");
                Object atomicInteger = linkedHashMap2.get(strConcat);
                if (atomicInteger == null) {
                    atomicInteger = new AtomicInteger(0);
                    linkedHashMap2.put(strConcat, atomicInteger);
                }
                ((AtomicInteger) atomicInteger).incrementAndGet();
            }
        }
        List<Map.Entry> listD0 = ph5.n0.D0(linkedHashMap2.entrySet(), new m2());
        int iC = ph5.b1.c(ph5.d0.q(listD0, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iC);
        for (Map.Entry entry : listD0) {
            linkedHashMap3.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
            linkedHashMap.put((String) entry2.getKey(), (AtomicInteger) entry2.getValue());
        }
        String[] strArr = new String[4];
        strArr[0] = "cgroupCpuSet";
        strArr[1] = AppExplicitBackgroundOwner.INSTANCE.isBackground() ? "bg" : "fg";
        strArr[2] = str2;
        strArr[3] = String.valueOf(linkedHashMap2.size());
        zn.a.a(10002, "ThreadProfiler", null, linkedHashMap, strArr);
    }
}
