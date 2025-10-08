package com.tencent.mm.smiley;

/* loaded from: classes10.dex */
public final class l0 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f182821a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182822b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182823c;

    public l0(int i16, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2) {
        this.f182821a = i16;
        this.f182822b = f0Var;
        this.f182823c = f0Var2;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        int i18 = i17 - 1;
        if (i18 <= this.f182821a) {
            this.f182822b.f292775d = i18;
        }
        this.f182823c.f292775d = i18;
        return true;
    }
}
