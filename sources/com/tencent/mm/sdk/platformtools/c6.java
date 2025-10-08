package com.tencent.mm.sdk.platformtools;

/* loaded from: classes6.dex */
public final class c6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a6 f182008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(a6 a6Var) {
        super(0);
        this.f182008d = a6Var;
    }

    @Override // di5.a
    public Object invoke() {
        a6 a6Var = this.f182008d;
        if (a6Var != null) {
            a6Var.onCompletion();
        }
        return oh5.f0.f319900a;
    }
}
