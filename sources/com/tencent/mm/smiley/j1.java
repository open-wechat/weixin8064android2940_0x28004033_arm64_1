package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public final class j1 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f182810a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182811b;

    public j1(int i16, kotlin.jvm.internal.f0 f0Var) {
        this.f182810a = i16;
        this.f182811b = f0Var;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        int i18 = this.f182810a;
        if (i17 <= i18) {
            return false;
        }
        if (i16 >= i18) {
            return true;
        }
        this.f182811b.f292775d = i17;
        return true;
    }
}
