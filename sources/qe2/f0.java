package qe2;

import wq4.tr1;

/* loaded from: classes3.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f336147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tr1 f336148e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(v0 v0Var, tr1 tr1Var) {
        super(1);
        this.f336147d = v0Var;
        this.f336148e = tr1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        v0 v0Var = this.f336147d;
        d05.e.launch$default(v0Var, kotlinx.coroutines.p1.f293216c, null, new e0(v0Var, it, this.f336148e, null), 2, null);
        return oh5.f0.f319900a;
    }
}
