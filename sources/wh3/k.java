package wh3;

import oh5.f0;

/* loaded from: classes13.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f392099d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar) {
        super(1);
        this.f392099d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fn0.b it = (fn0.b) obj;
        kotlin.jvm.internal.o.g(it, "it");
        l lVar = this.f392099d;
        t63.j jVar = lVar.f392108s;
        if (jVar != null) {
            jVar.a(false);
        }
        dn0.j jVar2 = lVar.f392105p;
        if (jVar2 != null) {
            jVar2.e();
        }
        return f0.f319900a;
    }
}
