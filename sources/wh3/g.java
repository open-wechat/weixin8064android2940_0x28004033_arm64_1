package wh3;

import oh5.f0;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f392093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar) {
        super(1);
        this.f392093d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l lVar = this.f392093d;
        if (zBooleanValue) {
            lVar.z();
            if (ei3.t.f221692e) {
                dn0.j jVar = lVar.f392105p;
                kotlin.jvm.internal.o.d(jVar);
                ei3.t.a(jVar.f215043b.w(true));
            }
        } else {
            t63.f fVar = lVar.f392110u;
            if (fVar != null) {
                fVar.a();
            }
        }
        return f0.f319900a;
    }
}
