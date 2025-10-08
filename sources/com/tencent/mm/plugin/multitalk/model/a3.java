package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class a3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f141079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f141080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(b3 b3Var, di5.q qVar) {
        super(0);
        this.f141079d = b3Var;
        this.f141080e = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        b3 b3Var = this.f141079d;
        rm0.c cVar = b3Var.f141095i;
        if (cVar != null) {
            cVar.f346949s = new z2(this.f141080e, b3Var);
        }
        return oh5.f0.f319900a;
    }
}
