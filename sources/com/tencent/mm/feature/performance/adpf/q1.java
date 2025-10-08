package com.tencent.mm.feature.performance.adpf;

import java.util.List;

/* loaded from: classes10.dex */
public final class q1 extends x1 implements com.tencent.matrix.lifecycle.k {

    /* renamed from: m, reason: collision with root package name */
    public final List f63522m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f63523n;

    public q1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public x0 c(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return ((IAdpfState) ((oh5.n) this.f63523n).getValue()).active() ? new x0(3, source, "idle-charging") : new x0(1, source, null, 4, null);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public List d() {
        return this.f63522m;
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void h() {
        ((IAdpfState) ((oh5.n) this.f63523n).getValue()).removeObserver(this);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void k() {
        ((IAdpfState) ((oh5.n) this.f63523n).getValue()).observeForever(this);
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
    public q1(List<String> bindingUiList) {
        super("SchedIdle", bindingUiList);
        kotlin.jvm.internal.o.g(bindingUiList, "bindingUiList");
        this.f63522m = bindingUiList;
        this.f63523n = oh5.h.a(p1.f63518d);
    }

    public /* synthetic */ q1(List list, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? ph5.p0.f327427d : list);
    }
}
