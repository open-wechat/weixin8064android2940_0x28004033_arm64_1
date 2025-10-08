package md2;

import wq4.th1;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f303935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f303936e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(tb2.e eVar, di5.a aVar) {
        super(2);
        this.f303935d = eVar;
        this.f303936e = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        th1 th1Var = (th1) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((zd2.v0) this.f303935d.a(zd2.v0.class)).q5(th1Var != null ? th1Var.getList(11) : null);
        }
        di5.a aVar = this.f303936e;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
