package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class rp extends androidx.recyclerview.widget.e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f127675a;

    public rp(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        this.f127675a = finderImmersiveVideoUIC;
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) throws Exception {
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f127675a;
        com.tencent.mm.plugin.finder.convert.hk hkVarC3 = finderImmersiveVideoUIC.C3();
        c75.s0 s0Var = finderImmersiveVideoUIC.f125587q;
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
        hkVarC3.h(s0Var, (sf2.r1) obj, 0, 4, false, null);
    }

    @Override // androidx.recyclerview.widget.e2
    public void d(int i16, int i17, Object obj) throws Exception {
        boolean z16 = obj instanceof oh5.l;
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f127675a;
        if (z16) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((oh5.l) obj);
            com.tencent.mm.plugin.finder.convert.hk hkVarC3 = finderImmersiveVideoUIC.C3();
            c75.s0 s0Var = finderImmersiveVideoUIC.f125587q;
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
            hkVarC3.h(s0Var, (sf2.r1) obj2, 0, 4, true, ph5.n0.T0(arrayList));
            return;
        }
        if (obj != null) {
            new ArrayList().add(obj);
            com.tencent.mm.plugin.finder.convert.hk hkVarC32 = finderImmersiveVideoUIC.C3();
            c75.s0 s0Var2 = finderImmersiveVideoUIC.f125587q;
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
            hkVarC32.h(s0Var2, (sf2.r1) obj3, 0, 4, true, null);
        }
    }
}
