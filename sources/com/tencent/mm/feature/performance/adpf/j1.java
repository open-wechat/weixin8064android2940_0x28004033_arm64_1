package com.tencent.mm.feature.performance.adpf;

import java.util.List;

/* loaded from: classes10.dex */
public final class j1 extends x1 implements com.tencent.matrix.lifecycle.k {

    /* renamed from: m, reason: collision with root package name */
    public final List f63487m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f63488n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f63489o;

    public j1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public x0 c(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        oh5.g gVar = this.f63488n;
        if (((IAdpfState) ((oh5.n) gVar).getValue()).active() || ((IAdpfState) ((oh5.n) this.f63489o).getValue()).active()) {
            return new x0(2, source, ((IAdpfState) ((oh5.n) gVar).getValue()).active() ? "fg" : "idle-charging");
        }
        return new x0(1, source, null, 4, null);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public List d() {
        return this.f63487m;
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void h() {
        ((IAdpfState) ((oh5.n) this.f63488n).getValue()).removeObserver(this);
        ((IAdpfState) ((oh5.n) this.f63489o).getValue()).removeObserver(this);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void k() {
        ((IAdpfState) ((oh5.n) this.f63488n).getValue()).observeForever(this);
        ((IAdpfState) ((oh5.n) this.f63489o).getValue()).observeForever(this);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        g(this.f63566d);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        g(this.f63566d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(List<String> bindingUiList) {
        super("SchedCritical", bindingUiList);
        kotlin.jvm.internal.o.g(bindingUiList, "bindingUiList");
        this.f63487m = bindingUiList;
        this.f63488n = oh5.h.a(h1.f63480d);
        this.f63489o = oh5.h.a(i1.f63483d);
    }

    public /* synthetic */ j1(List list, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? ph5.p0.f327427d : list);
    }
}
