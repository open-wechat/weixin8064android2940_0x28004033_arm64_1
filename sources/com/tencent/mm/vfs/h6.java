package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f199666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f199667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m6 f199668f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(l6 l6Var, int i16, m6 m6Var) {
        super(1);
        this.f199666d = l6Var;
        this.f199667e = i16;
        this.f199668f = m6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x1 fe6 = (x1) obj;
        kotlin.jvm.internal.o.g(fe6, "fe");
        return Boolean.valueOf(this.f199666d.c(this.f199667e, this.f199668f.f199761b, fe6));
    }
}
