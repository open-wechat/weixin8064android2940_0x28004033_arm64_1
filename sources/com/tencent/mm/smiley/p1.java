package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public final class p1 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f182856a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f182857b;

    public p1(int i16, kotlin.jvm.internal.h0 h0Var) {
        this.f182856a = i16;
        this.f182857b = h0Var;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        if (i16 != this.f182856a || !(item instanceof g1)) {
            return true;
        }
        this.f182857b.f292782d = item;
        return true;
    }
}
