package com.tencent.mm.feature.performance.adpf;

import com.tencent.matrix.lifecycle.ImmutableMultiSourceStatefulOwner;
import java.util.List;

/* loaded from: classes10.dex */
public final class c1 extends x1 implements com.tencent.matrix.lifecycle.k {

    /* renamed from: m, reason: collision with root package name */
    public final List f63459m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f63460n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f63461o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f63462p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f63463q;

    public c1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public x0 c(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        return ((IAdpfState) ((oh5.n) this.f63460n).getValue()).active() ? a() ? new x0(2, source, "bounded") : ((IAdpfState) ((oh5.n) this.f63462p).getValue()).active() ? new x0(1, source, "emergency") : ((ImmutableMultiSourceStatefulOwner) ((oh5.n) this.f63461o).getValue()).active() ? new x0(3, source, "restricted") : new x0(2, source, "fg") : ((IAdpfState) ((oh5.n) this.f63463q).getValue()).active() ? new x0(3, source, "idle-charging") : new x0(1, source, null, 4, null);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public List d() {
        return this.f63459m;
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void h() {
        ((IAdpfState) ((oh5.n) this.f63460n).getValue()).removeObserver(this);
        ((ImmutableMultiSourceStatefulOwner) ((oh5.n) this.f63461o).getValue()).removeObserver(this);
        ((IAdpfState) ((oh5.n) this.f63462p).getValue()).removeObserver(this);
        ((IAdpfState) ((oh5.n) this.f63463q).getValue()).removeObserver(this);
    }

    @Override // com.tencent.mm.feature.performance.adpf.x1
    public void k() {
        ((IAdpfState) ((oh5.n) this.f63460n).getValue()).observeForever(this);
        ((ImmutableMultiSourceStatefulOwner) ((oh5.n) this.f63461o).getValue()).observeForever(this);
        ((IAdpfState) ((oh5.n) this.f63462p).getValue()).observeForever(this);
        ((IAdpfState) ((oh5.n) this.f63463q).getValue()).observeForever(this);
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
    public c1(List<String> bindingUiList) {
        super("SchedBatch", bindingUiList);
        kotlin.jvm.internal.o.g(bindingUiList, "bindingUiList");
        this.f63459m = bindingUiList;
        this.f63460n = oh5.h.a(z0.f63576d);
        this.f63461o = oh5.h.a(a1.f63445d);
        this.f63462p = oh5.h.a(y0.f63570d);
        this.f63463q = oh5.h.a(b1.f63455d);
    }

    public /* synthetic */ c1(List list, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? ph5.p0.f327427d : list);
    }
}
