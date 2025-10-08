package cu1;

import kotlin.jvm.internal.q;
import oh5.f0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class n extends q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f206134d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(di5.l lVar) {
        super(2);
        this.f206134d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zv4 zv4Var = (zv4) obj;
        String str = (String) obj2;
        if (zv4Var != null) {
            p pVar = p.f206136a;
            if (str == null) {
                str = "";
            }
            pVar.e(zv4Var, str);
            if (!pVar.d(zv4Var)) {
                zv4Var = null;
            }
        }
        this.f206134d.invoke(zv4Var);
        return f0.f319900a;
    }
}
