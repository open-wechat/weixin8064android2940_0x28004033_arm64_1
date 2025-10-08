package c24;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z14.a f19251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f19252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z14.a aVar, b0 b0Var) {
        super(0);
        this.f19251d = aVar;
        this.f19252e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        z14.a aVar = this.f19251d;
        aVar.f441059e = false;
        Iterator it = aVar.f441064j.iterator();
        while (it.hasNext()) {
            ((x14.a) it.next()).f419402f = false;
        }
        ((j24.a1) this.f19252e.f19108e).d();
        return oh5.f0.f319900a;
    }
}
