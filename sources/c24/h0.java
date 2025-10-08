package c24;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z14.a f19157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f19158e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(z14.a aVar, q0 q0Var) {
        super(0);
        this.f19157d = aVar;
        this.f19158e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        z14.a aVar = this.f19157d;
        aVar.f441060f = false;
        Iterator it = aVar.f441062h.iterator();
        while (it.hasNext()) {
            ((x14.a) it.next()).f419402f = false;
        }
        ((j24.a1) this.f19158e.f19215f).d();
        return oh5.f0.f319900a;
    }
}
