package u75;

import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o6 f370918d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(o6 o6Var) {
        super(0);
        this.f370918d = o6Var;
    }

    @Override // di5.a
    public Object invoke() {
        o85.b bVar = new o85.b(true);
        bVar.c(nd4.b0.f310384a.a(), nd4.b0.h() == 2);
        o6 o6Var = this.f370918d;
        bVar.e(o6Var.f371099o);
        o6Var.f371100p = new WeakReference(bVar);
        return bVar;
    }
}
