package com.tencent.mm.feature.performance.adpf;

import com.tencent.matrix.lifecycle.IStatefulOwner;
import com.tencent.matrix.lifecycle.ImmutableMultiSourceStatefulOwner;
import java.util.List;

/* loaded from: classes10.dex */
public class o1 extends x1 implements com.tencent.matrix.lifecycle.k {

    /* renamed from: m, reason: collision with root package name */
    public final String f63511m;

    /* renamed from: n, reason: collision with root package name */
    public final List f63512n;

    /* renamed from: o, reason: collision with root package name */
    public final IStatefulOwner f63513o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f63514p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f63515q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(String policyName, List<String> bindingUiList, IStatefulOwner compositeFgStatus) {
        super(policyName, ph5.p0.f327427d);
        kotlin.jvm.internal.o.g(policyName, "policyName");
        kotlin.jvm.internal.o.g(bindingUiList, "bindingUiList");
        kotlin.jvm.internal.o.g(compositeFgStatus, "compositeFgStatus");
        this.f63511m = policyName;
        this.f63512n = bindingUiList;
        this.f63513o = compositeFgStatus;
        this.f63514p = oh5.h.a(n1.f63507d);
        this.f63515q = oh5.h.a(m1.f63504d);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public x0 c(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return this.f63513o.active() ? a() ? new x0(2, source, "bounded") : ((IAdpfState) ((oh5.n) this.f63515q).getValue()).active() ? new x0(1, source, "emergency") : ((ImmutableMultiSourceStatefulOwner) ((oh5.n) this.f63514p).getValue()).active() ? new x0(3, source, "restricted") : new x0(2, source, "fg") : new x0(1, source, null, 4, null);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public List d() {
        return this.f63512n;
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public String e() {
        return this.f63511m;
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void h() {
        this.f63513o.removeObserver(this);
        ((ImmutableMultiSourceStatefulOwner) ((oh5.n) this.f63514p).getValue()).removeObserver(this);
        ((IAdpfState) ((oh5.n) this.f63515q).getValue()).removeObserver(this);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdpfFeatureService", this.f63511m + " startScheduling", null);
        this.f63513o.observeForever(this);
        ((ImmutableMultiSourceStatefulOwner) ((oh5.n) this.f63514p).getValue()).observeForever(this);
        ((IAdpfState) ((oh5.n) this.f63515q).getValue()).observeForever(this);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        g(this.f63511m);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        g(this.f63511m);
    }

    public /* synthetic */ o1(String str, List list, IStatefulOwner iStatefulOwner, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? ph5.p0.f327427d : list, iStatefulOwner);
    }
}
