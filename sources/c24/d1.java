package c24;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z14.a f19133d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1 f19134e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(z14.a aVar, j1 j1Var) {
        super(0);
        this.f19133d = aVar;
        this.f19134e = j1Var;
    }

    @Override // di5.a
    public Object invoke() {
        z14.a aVar = this.f19133d;
        aVar.f441059e = false;
        aVar.f441060f = false;
        aVar.f441058d = false;
        Iterator it = aVar.f441061g.iterator();
        while (it.hasNext()) {
            ((x14.a) it.next()).f419402f = false;
        }
        ((j24.a1) this.f19134e.f19172f).d();
        return oh5.f0.f319900a;
    }
}
