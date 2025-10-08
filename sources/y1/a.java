package y1;

import j1.u2;

/* loaded from: classes3.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f428631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f428632e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(u2 u2Var, di5.l lVar) {
        super(1);
        this.f428631d = u2Var;
        this.f428632e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i0 it = (i0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        u2 u2Var = this.f428631d;
        if (!kotlin.jvm.internal.o.b(u2Var.getValue(), it)) {
            u2Var.setValue(it);
            this.f428632e.invoke(it);
        }
        return oh5.f0.f319900a;
    }
}
