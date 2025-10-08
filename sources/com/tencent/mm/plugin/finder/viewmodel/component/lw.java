package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class lw extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f127053d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw(String str) {
        super(4);
        this.f127053d = str;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        com.tencent.mm.modelbase.n1 n1Var = (com.tencent.mm.modelbase.n1) obj4;
        if (iIntValue == 0 && iIntValue2 == 0) {
            Object next = null;
            g32.r6 r6Var = n1Var instanceof g32.r6 ? (g32.r6) n1Var : null;
            if (r6Var != null) {
                cl2.g0 g0Var = cl2.g0.f24678a;
                String userName = this.f127053d;
                kotlin.jvm.internal.o.g(userName, "userName");
                synchronized (g0Var) {
                    Map map = cl2.g0.f24679b;
                    if (map.containsKey(userName)) {
                        cl2.f0 f0Var = (cl2.f0) ((LinkedHashMap) map).get(userName);
                        if (f0Var != null) {
                            f0Var.f24674b = r6Var;
                        }
                    } else {
                        if (map.size() >= cl2.g0.f24680c) {
                            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    long j16 = ((cl2.f0) ((Map.Entry) next).getValue()).f24673a;
                                    do {
                                        Object next2 = it.next();
                                        long j17 = ((cl2.f0) ((Map.Entry) next2).getValue()).f24673a;
                                        if (j16 > j17) {
                                            next = next2;
                                            j16 = j17;
                                        }
                                    } while (it.hasNext());
                                }
                            }
                            Map.Entry entry = (Map.Entry) next;
                            if (entry != null && (str = (String) entry.getKey()) != null) {
                            }
                        }
                        Map map2 = cl2.g0.f24679b;
                        cl2.f0 f0Var2 = new cl2.f0(0L, null, null, null, 15, null);
                        f0Var2.f24674b = r6Var;
                        map2.put(userName, f0Var2);
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
