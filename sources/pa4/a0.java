package pa4;

import wq4.c96;

/* loaded from: classes9.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c96 f326171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c96 c96Var) {
        super(1);
        this.f326171d = c96Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q it = (q) obj;
        kotlin.jvm.internal.o.g(it, "it");
        c0 c0Var = c0.f326176a;
        c96 c96Var = this.f326171d;
        String cdnUrl = c96Var.f396253p;
        kotlin.jvm.internal.o.f(cdnUrl, "cdnUrl");
        it.d(c0Var.g(cdnUrl), c96Var);
        return oh5.f0.f319900a;
    }
}
