package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public final class c7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c6 f199568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(c6 c6Var) {
        super(1);
        this.f199568d = c6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return wk5.i0.r(it, "${dir}", this.f199568d.f199560b, false);
    }
}
