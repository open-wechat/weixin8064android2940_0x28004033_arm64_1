package c24;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z14.a f19243d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f19244e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(z14.a aVar, b0 b0Var) {
        super(0);
        this.f19243d = aVar;
        this.f19244e = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        z14.a aVar = this.f19243d;
        aVar.f441059e = false;
        aVar.f441060f = false;
        aVar.f441058d = false;
        Iterator it = aVar.f441061g.iterator();
        while (it.hasNext()) {
            ((x14.a) it.next()).f419402f = false;
        }
        ((j24.a1) this.f19244e.f19108e).d();
        return oh5.f0.f319900a;
    }
}
