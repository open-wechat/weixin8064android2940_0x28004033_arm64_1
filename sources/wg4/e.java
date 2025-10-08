package wg4;

import i14.u;
import i14.v;
import i14.z;
import rg0.j1;

/* loaded from: classes10.dex */
public class e implements z {

    /* renamed from: a */
    public final /* synthetic */ f f391914a;

    public e(f fVar) {
        this.f391914a = fVar;
    }

    @Override // i14.z
    public void e(int i16, String str) {
        f fVar = this.f391914a;
        if (fVar.f391919h) {
            return;
        }
        if (i16 == 0) {
            v vVarA = u.a();
            j1.d().g(new i(vVarA.f266270a, vVarA.f266271b));
        } else {
            g gVar = fVar.f391915d;
            if (gVar != null) {
                gVar.e(2, "init soter failed");
            }
        }
    }
}
