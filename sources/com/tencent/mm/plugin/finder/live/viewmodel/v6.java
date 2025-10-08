package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes3.dex */
public final class v6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f111001d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f111002e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f111003f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(boolean z16, w7 w7Var, int i16) {
        super(0);
        this.f111001d = z16;
        this.f111002e = w7Var;
        this.f111003f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f111001d;
        w7 w7Var = this.f111002e;
        if (z16) {
            d6 d6Var = w7Var.E;
            d6Var.f110587b = this.f111003f;
            d6Var.f110586a = 0;
        } else {
            d6 d6Var2 = w7Var.E;
            d6Var2.f110587b = 0;
            d6Var2.f110586a = w7Var.L;
        }
        return oh5.f0.f319900a;
    }
}
