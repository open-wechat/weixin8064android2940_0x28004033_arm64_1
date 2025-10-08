package sl5;

import java.io.IOException;
import pl5.a1;
import pl5.l0;
import pl5.m0;
import pl5.q0;
import pl5.w0;

/* loaded from: classes14.dex */
public final class a implements m0 {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f357269a;

    public a(q0 q0Var) {
        this.f357269a = q0Var;
    }

    @Override // pl5.m0
    public a1 a(l0 l0Var) {
        tl5.i iVar = (tl5.i) l0Var;
        w0 w0Var = iVar.f365736f;
        j jVar = iVar.f365732b;
        boolean z16 = !w0Var.f328657b.equals("GET");
        q0 q0Var = this.f357269a;
        jVar.getClass();
        tl5.i iVar2 = (tl5.i) l0Var;
        try {
            tl5.d dVarH = jVar.e(iVar2.f365739i, iVar2.f365740j, iVar2.f365741k, q0Var.H, q0Var.C, z16).h(q0Var, l0Var, jVar);
            synchronized (jVar.f357305d) {
                jVar.f357315n = dVarH;
            }
            return iVar.a(w0Var, jVar, dVarH, jVar.b());
        } catch (IOException e16) {
            throw new f(e16);
        }
    }
}
