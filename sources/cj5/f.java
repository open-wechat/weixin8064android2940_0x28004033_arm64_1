package cj5;

import ti5.v1;

/* loaded from: classes14.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f24272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(v1 v1Var) {
        super(1);
        this.f24272d = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.d it = (ti5.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(g1.f24290j.containsKey(lj5.w0.b(this.f24272d)));
    }
}
