package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wo extends androidx.recyclerview.widget.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f128213a;

    public wo(FinderImmersiveImageUIC finderImmersiveImageUIC) {
        this.f128213a = finderImmersiveImageUIC;
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) throws Exception {
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f128213a;
        com.tencent.mm.plugin.finder.convert.dk dkVarC3 = finderImmersiveImageUIC.C3();
        c75.s0 s0Var = finderImmersiveImageUIC.f125573p;
        if (s0Var == null) {
            kotlin.jvm.internal.o.o("holder");
            throw null;
        }
        if (s0Var == null) {
            kotlin.jvm.internal.o.o("holder");
            throw null;
        }
        Object obj = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        dkVarC3.h(s0Var, (sf2.c1) obj, 0, 2, false, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) throws Exception {
        boolean z16 = obj instanceof oh5.l;
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f128213a;
        if (z16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((oh5.l) obj);
            com.tencent.mm.plugin.finder.convert.dk dkVarC3 = finderImmersiveImageUIC.C3();
            c75.s0 s0Var = finderImmersiveImageUIC.f125573p;
            if (s0Var == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            if (s0Var == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            Object obj2 = s0Var.f20435i;
            kotlin.jvm.internal.o.f(obj2, "getAssociatedObject(...)");
            dkVarC3.h(s0Var, (sf2.c1) obj2, 0, 2, false, ph5.n0.T0(arrayList));
            return;
        }
        if (obj != null) {
            new ArrayList().add(obj);
            com.tencent.mm.plugin.finder.convert.dk dkVarC32 = finderImmersiveImageUIC.C3();
            c75.s0 s0Var2 = finderImmersiveImageUIC.f125573p;
            if (s0Var2 == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            if (s0Var2 == null) {
                kotlin.jvm.internal.o.o("holder");
                throw null;
            }
            Object obj3 = s0Var2.f20435i;
            kotlin.jvm.internal.o.f(obj3, "getAssociatedObject(...)");
            dkVarC32.h(s0Var2, (sf2.c1) obj3, 0, 2, false, null);
        }
    }
}
