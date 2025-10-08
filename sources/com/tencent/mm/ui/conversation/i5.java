package com.tencent.mm.ui.conversation;

/* loaded from: classes3.dex */
public final class i5 implements c5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f194862a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f194863b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o5 f194864c;

    public i5(kotlin.jvm.internal.f0 f0Var, int i16, o5 o5Var) {
        this.f194862a = f0Var;
        this.f194863b = i16;
        this.f194864c = o5Var;
    }

    public void a(b4 b4Var) {
        kotlin.jvm.internal.f0 f0Var = this.f194862a;
        if (f0Var.f292775d == this.f194863b - 1) {
            this.f194864c.y(false);
        }
        f0Var.f292775d++;
    }
}
