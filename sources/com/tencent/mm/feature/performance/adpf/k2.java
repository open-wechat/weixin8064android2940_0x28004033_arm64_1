package com.tencent.mm.feature.performance.adpf;

import com.tencent.matrix.lifecycle.IStatefulOwner;
import com.tencent.mm.feature.performance.adpf.IAdpfState;
import java.util.Map;

/* loaded from: classes10.dex */
public final class k2 {

    /* renamed from: a */
    public static final /* synthetic */ k2 f63494a = new k2();

    /* renamed from: b */
    public static final oh5.g f63495b = oh5.h.a(g2.f63477d);

    /* renamed from: c */
    public static final oh5.g f63496c = oh5.h.a(i2.f63484d);

    public final IAdpfState a(final String stateName, final IStatefulOwner statefulOwner) {
        IAdpfState iAdpfState;
        kotlin.jvm.internal.o.g(stateName, "stateName");
        kotlin.jvm.internal.o.g(statefulOwner, "statefulOwner");
        synchronized (c()) {
            k2 k2Var = f63494a;
            if (k2Var.c().containsKey(stateName)) {
                throw new IllegalStateException("Already created: ".concat(stateName).toString());
            }
            iAdpfState = new IAdpfState() { // from class: com.tencent.mm.feature.performance.adpf.IAdpfState$Companion$createCompositeState$1$1
                @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner, com.tencent.matrix.lifecycle.l
                public boolean active() {
                    return statefulOwner.active();
                }

                @Override // com.tencent.mm.feature.performance.adpf.IAdpfState
                /* renamed from: getName, reason: from getter */
                public String get$stateName() {
                    return stateName;
                }

                @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner
                public void observeForever(com.tencent.matrix.lifecycle.k observer) {
                    kotlin.jvm.internal.o.g(observer, "observer");
                    statefulOwner.observeForever(observer);
                }

                @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner
                public void observeWithLifecycle(androidx.lifecycle.y lifecycleOwner, com.tencent.matrix.lifecycle.k observer) {
                    kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
                    kotlin.jvm.internal.o.g(observer, "observer");
                    statefulOwner.observeWithLifecycle(lifecycleOwner, observer);
                }

                @Override // com.tencent.mm.feature.performance.adpf.IAdpfState, com.tencent.matrix.lifecycle.IStatefulOwner
                public void removeObserver(com.tencent.matrix.lifecycle.k observer) {
                    kotlin.jvm.internal.o.g(observer, "observer");
                    statefulOwner.removeObserver(observer);
                }
            };
            iAdpfState.observeForever(new j2(iAdpfState));
            k2Var.c().put(stateName, iAdpfState);
        }
        return iAdpfState;
    }

    public final IAdpfState.IMutableAdpfState b(String stateName) {
        AdpfStateImpl adpfStateImpl;
        kotlin.jvm.internal.o.g(stateName, "stateName");
        synchronized (c()) {
            k2 k2Var = f63494a;
            if (k2Var.c().containsKey(stateName)) {
                throw new IllegalStateException("Already created: ".concat(stateName).toString());
            }
            adpfStateImpl = new AdpfStateImpl(stateName);
            adpfStateImpl.observeForever(new j2(adpfStateImpl));
            k2Var.c().put(stateName, adpfStateImpl);
        }
        return adpfStateImpl;
    }

    public final Map c() {
        return (Map) ((oh5.n) f63495b).getValue();
    }

    public final IAdpfState.IMutableAdpfState d(String stateName) {
        kotlin.jvm.internal.o.g(stateName, "stateName");
        return e(stateName).asMutable();
    }

    public final IAdpfState e(String stateName) {
        IAdpfState iAdpfState;
        kotlin.jvm.internal.o.g(stateName, "stateName");
        synchronized (c()) {
            Object obj = f63494a.c().get(stateName);
            kotlin.jvm.internal.o.d(obj);
            iAdpfState = (IAdpfState) obj;
        }
        return iAdpfState;
    }
}
