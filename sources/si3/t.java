package si3;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class t implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ n0 f356631d;

    public t(n0 n0Var) {
        this.f356631d = n0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16 = ((li3.b) obj).f298291a;
        n0 n0Var = this.f356631d;
        if (i16 == 1) {
            n0Var.f356594e.F3(5, new m(n0Var));
            q qVar = new q(n0Var);
            li3.a aVar = n0Var.f356594e;
            aVar.F3(6, qVar);
            aVar.F3(7, new r(n0Var));
            return;
        }
        if (i16 == 3) {
            m2.j("MicroMsg.ProfessionalTemplateCorePlugin", "EVENT_CAMERA_FIRST_FRAME >> " + n0Var.D, null);
            if (n0Var.D) {
                n0Var.D = false;
                n0.b(n0Var).setVisibility(0);
                n0Var.m();
                x0 x0Var = n0Var.f356596g;
                kotlinx.coroutines.o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new s(n0Var, null), 2, null);
            }
        }
    }
}
