package com.tencent.mm.smiley;

/* loaded from: classes9.dex */
public final class q1 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f182864a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f182865b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f182866c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f182867d;

    public q1(StringBuilder sb6, String str, kotlin.jvm.internal.f0 f0Var, String str2) {
        this.f182864a = sb6;
        this.f182865b = str;
        this.f182866c = f0Var;
        this.f182867d = str2;
    }

    @Override // com.tencent.mm.smiley.a1
    public boolean a(z0 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(item, "item");
        if (!(item instanceof g1)) {
            return false;
        }
        String str = this.f182865b;
        kotlin.jvm.internal.f0 f0Var = this.f182866c;
        int i18 = f0Var.f292775d;
        StringBuilder sb6 = this.f182864a;
        sb6.append((CharSequence) str, i18, i16);
        sb6.append(this.f182867d);
        f0Var.f292775d = i17;
        return false;
    }
}
