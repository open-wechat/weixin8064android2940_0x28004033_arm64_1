package d84;

import oh5.f0;
import z74.e0;

/* loaded from: classes9.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f209037d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar) {
        super(1);
        this.f209037d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String errorMsg = (String) obj;
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        q qVar = this.f209037d;
        q.e(qVar);
        a84.a aVar = qVar.f209055d;
        if (aVar != null) {
            ((e0) aVar).b(12, errorMsg);
        }
        return f0.f319900a;
    }
}
