package cu1;

import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class o extends q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ di5.l f206135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(di5.l lVar) {
        super(2);
        this.f206135d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zv4 zv4Var = (zv4) obj;
        if (zv4Var != null) {
            p pVar = p.f206136a;
            pVar.e(zv4Var, "");
            if (!pVar.d(zv4Var)) {
                zv4Var = null;
            }
        }
        this.f206135d.invoke(zv4Var);
        return f0.f319900a;
    }
}
