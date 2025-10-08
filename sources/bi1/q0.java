package bi1;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.qc0;
import gf5.u20;

/* loaded from: classes9.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qc0 f16280d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(qc0 qc0Var) {
        super(0);
        this.f16280d = qc0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = true;
        qc0 qc0Var = this.f16280d;
        u20 u20Var = qc0Var != null ? qc0Var.f243668f[1] ? qc0Var.f243666d : new u20() : null;
        if (u20Var != null) {
            r0 r0Var = r0.f16282a;
            int i16 = u20Var.f244842e;
            if (i16 != 4 && i16 != 5 && i16 != 6 && i16 != 7) {
                z16 = false;
            }
            if (z16) {
                r0.f16289h = qc0Var;
                zh1.q qVar = r0.f16287f;
                if (qVar != null) {
                    String title = u20Var.getTitle();
                    kotlin.jvm.internal.o.f(title, "getTitle(...)");
                    String str = u20Var.f244850p[9] ? u20Var.f244849o : "";
                    f44.j jVar = ((f44.b) qVar).f225872a;
                    jVar.getClass();
                    ah0.v.V(new f44.i(title, jVar, str));
                }
            } else {
                m2.s("MicroMsg.AudioPanelTaskBarController", "syncItem is not valid, type:" + u20Var.f244842e + ", title:" + u20Var.getTitle(), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
