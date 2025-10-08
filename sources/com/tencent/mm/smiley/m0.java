package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public final class m0 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f182827a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182828b;

    public m0(int i16, kotlin.jvm.internal.f0 f0Var) {
        this.f182827a = i16;
        this.f182828b = f0Var;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        int i18 = this.f182827a;
        if (!(i16 <= i18 && i18 <= i17)) {
            return i16 >= i18 && i17 >= i18;
        }
        this.f182828b.f292775d = i16 - 1;
        return true;
    }
}
