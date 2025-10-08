package s64;

import java.util.HashMap;
import oh5.f0;

/* loaded from: classes14.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f352321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f352322e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, String str) {
        super(0);
        this.f352321d = rVar;
        this.f352322e = str;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        r rVar = this.f352321d;
        HashMap map = rVar.f352323a;
        String str = this.f352322e;
        dm.n nVar = (dm.n) map.get(str);
        f0 f0Var2 = f0.f319900a;
        if (nVar != null) {
            rVar.h(str, new dm.b());
            if (nVar.Z <= 1) {
                r.b(rVar);
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            dm.n nVar2 = (dm.n) rVar.f352325c.remove(str);
            if (nVar2 != null && nVar2.Z == 1) {
                r.b(rVar);
            }
        }
        return f0Var2;
    }
}
