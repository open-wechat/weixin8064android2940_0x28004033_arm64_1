package s64;

import java.util.HashMap;
import oh5.f0;

/* loaded from: classes14.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f352318d;

    /* renamed from: e */
    public final /* synthetic */ String f352319e;

    /* renamed from: f */
    public final /* synthetic */ y f352320f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, String str, y yVar) {
        super(0);
        this.f352318d = rVar;
        this.f352319e = str;
        this.f352320f = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        f0 f0Var;
        r rVar = this.f352318d;
        HashMap map = rVar.f352323a;
        String str = this.f352319e;
        dm.n nVar = (dm.n) map.get(str);
        f0 f0Var2 = f0.f319900a;
        y yVar = this.f352320f;
        if (nVar != null) {
            dm.b bVar = new dm.b();
            int iH = rVar.h(str, bVar);
            if (yVar != null) {
                yVar.b(iH, nVar, bVar);
            }
            if (nVar.Z <= 1) {
                r.b(rVar);
            }
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            dm.n nVar2 = (dm.n) rVar.f352325c.remove(str);
            dm.g gVar = (dm.g) rVar.f352326d.remove(str);
            if (yVar != null) {
                yVar.b(gVar != null ? gVar.field_retCode : 0, nVar2, gVar);
            }
            if (nVar2 != null && nVar2.Z == 1) {
                r.b(rVar);
            }
        }
        return f0Var2;
    }
}
