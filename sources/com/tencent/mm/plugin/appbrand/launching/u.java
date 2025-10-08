package com.tencent.mm.plugin.appbrand.launching;

import java.util.Iterator;

/* loaded from: classes8.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f80345a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static final zc1.m f80346b = new zc1.m();

    /* renamed from: c, reason: collision with root package name */
    public static final zc1.m f80347c = new zc1.m();

    public final v a(int i16, String instanceId, boolean z16) {
        Object next;
        Object next2;
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        zc1.m mVar = f80347c;
        zc1.m mVar2 = f80346b;
        if (z16) {
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            q qVar = new q(i16, instanceId, h0Var);
            if (mVar2.d(qVar)) {
                Object obj = h0Var.f292782d;
                kotlin.jvm.internal.o.d(obj);
                return (v) obj;
            }
            if (mVar.d(qVar)) {
                Object obj2 = h0Var.f292782d;
                kotlin.jvm.internal.o.d(obj2);
                return (v) obj2;
            }
        } else {
            Iterator<E> it = mVar2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                v vVar = (v) next;
                if (vVar.f80374d == i16 && kotlin.jvm.internal.o.b(vVar.f80371a, instanceId)) {
                    break;
                }
            }
            v vVar2 = (v) next;
            if (vVar2 != null) {
                return vVar2;
            }
            Iterator<E> it5 = mVar.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                v vVar3 = (v) next2;
                if (vVar3.f80374d == i16 && kotlin.jvm.internal.o.b(vVar3.f80371a, instanceId)) {
                    break;
                }
            }
            v vVar4 = (v) next2;
            if (vVar4 != null) {
                return vVar4;
            }
        }
        return null;
    }
}
