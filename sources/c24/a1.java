package c24;

import java.util.Iterator;

/* loaded from: classes4.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e24.j f19104d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z14.a f19105e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f19106f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(e24.j jVar, z14.a aVar, j1 j1Var) {
        super(0);
        this.f19104d = jVar;
        this.f19105e = aVar;
        this.f19106f = j1Var;
    }

    @Override // di5.a
    public Object invoke() {
        e24.j jVar = this.f19104d;
        if ((jVar == null || jVar.I0()) ? false : true) {
            x14.l.f419421d.n(false, false);
        }
        z14.a aVar = this.f19105e;
        aVar.f441060f = false;
        Iterator it = aVar.f441062h.iterator();
        while (it.hasNext()) {
            ((x14.a) it.next()).f419402f = false;
        }
        ((j24.a1) this.f19106f.f19172f).d();
        return oh5.f0.f319900a;
    }
}
