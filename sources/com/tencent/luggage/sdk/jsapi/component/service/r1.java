package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.BatchCheckParameterModel;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class r1 {
    public r1(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(long j16, long j17, String udrProjectId) {
        kotlin.jvm.internal.o.g(udrProjectId, "udrProjectId");
        if (j16 == 0) {
            return true;
        }
        Map map = p1.f29018a;
        Map map2 = p1.f29018a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map2.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((1 << ((Number) entry.getKey()).intValue()) & j16) != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(udrProjectId, ((t1) entry2.getValue()).f29040a);
            int i16 = wxUdrResourceMa != null ? wxUdrResourceMa.version : 0;
            if (i16 <= 0 || ((t1) entry2.getValue()).f29041b == 0 || i16 < ((t1) entry2.getValue()).f29041b) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap2.size());
        Iterator it5 = linkedHashMap2.entrySet().iterator();
        while (it5.hasNext()) {
            arrayList.add(((t1) ((Map.Entry) it5.next()).getValue()).f29040a);
        }
        ArrayList arrayList2 = new ArrayList();
        ph5.n0.M0(arrayList, arrayList2);
        m2.j("Luggage.NativeDependLibHelper", "check for depend libs, bit flag: " + j16 + ", checkList: " + arrayList2, null);
        if (arrayList2.isEmpty()) {
            return true;
        }
        CountDownLatch countDownLatch = new CountDownLatch(arrayList2.size());
        AtomicReference atomicReference = new AtomicReference(Boolean.TRUE);
        ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).aa(new BatchCheckParameterModel(ph5.c0.d(udrProjectId), ph5.b1.d(new oh5.l(udrProjectId, arrayList2)), 0, null), new q1(atomicReference, countDownLatch));
        try {
            if (!countDownLatch.await(j17, TimeUnit.MILLISECONDS)) {
                m2.e("Luggage.NativeDependLibHelper", "download timeout", null);
                return false;
            }
        } catch (InterruptedException e16) {
            m2.e("Luggage.NativeDependLibHelper", "await got exception: " + e16, null);
            atomicReference.set(Boolean.FALSE);
        }
        Object obj = atomicReference.get();
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    public final boolean b(String libName, long j16, String udrProjectId) {
        kotlin.jvm.internal.o.g(libName, "libName");
        kotlin.jvm.internal.o.g(udrProjectId, "udrProjectId");
        Map map = p1.f29018a;
        Map map2 = p1.f29018a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map2.entrySet()) {
            if (kotlin.jvm.internal.o.b(((t1) entry.getValue()).f29040a, libName)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(1 << ((Number) ((Map.Entry) it.next()).getKey()).intValue()));
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!arrayList.isEmpty()) {
            return a(((Number) arrayList.get(0)).longValue(), j16, udrProjectId);
        }
        m2.e("Luggage.NativeDependLibHelper", "haven't match any lib for this libName: ".concat(libName), null);
        return false;
    }
}
