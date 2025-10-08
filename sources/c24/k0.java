package c24;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z14.a f19187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f19188e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(z14.a aVar, q0 q0Var) {
        super(0);
        this.f19187d = aVar;
        this.f19188e = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        z14.a aVar = this.f19187d;
        aVar.f441059e = false;
        aVar.f441060f = false;
        aVar.f441058d = false;
        Iterator it = aVar.f441061g.iterator();
        while (it.hasNext()) {
            ((x14.a) it.next()).f419402f = false;
        }
        Iterator it5 = aVar.f441062h.iterator();
        while (it5.hasNext()) {
            ((x14.a) it5.next()).f419402f = false;
        }
        Iterator it6 = aVar.f441064j.iterator();
        while (it6.hasNext()) {
            ((x14.a) it6.next()).f419402f = false;
        }
        q0 q0Var = this.f19188e;
        q0Var.n();
        ((j24.a1) q0Var.f19215f).d();
        return oh5.f0.f319900a;
    }
}
