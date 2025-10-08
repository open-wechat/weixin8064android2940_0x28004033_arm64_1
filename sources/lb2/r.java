package lb2;

import tw4.d5;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f297376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar) {
        super(0);
        this.f297376d = sVar;
    }

    @Override // di5.a
    public Object invoke() {
        d5 d5Var = new d5(this.f297376d.f297379h.f379757a, -1, -1, true);
        d5Var.setOnDismissListener(q.f297375d);
        return d5Var;
    }
}
