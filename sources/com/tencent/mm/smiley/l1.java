package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public final class l1 {

    /* renamed from: a, reason: collision with root package name */
    public final v1 f182824a = d0.f182747a.f182759a;

    /* renamed from: b, reason: collision with root package name */
    public int f182825b;

    public final void a(g1 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f182824a.b(item, 0, i1.f182801d);
        this.f182825b = Math.max(this.f182825b, item.f182780e.length);
    }

    public void b(CharSequence charSequence, int i16, int i17, a1 matchCallback) {
        kotlin.jvm.internal.o.g(matchCallback, "matchCallback");
        new r(this.f182824a).a(charSequence, i16, i17, matchCallback);
    }
}
