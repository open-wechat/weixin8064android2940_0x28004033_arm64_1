package ln1;

import com.tencent.mm.modelbase.k0;
import eo.j;
import hu0.c3;
import hu0.y2;
import hu0.z2;
import java.util.Objects;
import rd5.t0;
import wq4.zp;

/* loaded from: classes7.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ zp f298828d;

    /* renamed from: e */
    public final /* synthetic */ zp f298829e;

    /* renamed from: f */
    public final /* synthetic */ zp f298830f;

    public e(zp zpVar, zp zpVar2, zp zpVar3) {
        this.f298828d = zpVar;
        this.f298829e = zpVar2;
        this.f298830f = zpVar3;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = new j();
        c3 c3VarIa = c3.Ia();
        if (c3VarIa.f264881q == null) {
            c3VarIa.f264881q = new z2(c3VarIa);
        }
        if (c3VarIa.f264881q != null && this.f298828d != null) {
            c3 c3VarIa2 = c3.Ia();
            if (c3VarIa2.f264881q == null) {
                c3VarIa2.f264881q = new z2(c3VarIa2);
            }
            k0 k0Var = c3VarIa2.f264881q;
            zp zpVar = this.f298828d;
            zp zpVar2 = this.f298829e;
            zp zpVar3 = this.f298830f;
            z2 z2Var = (z2) k0Var;
            z2Var.getClass();
            zpVar.getClass();
            Objects.toString(c3.Ka());
            if (c3.Ka() != null) {
                c3.Ka().g(zpVar, zpVar2, zpVar3, null, null, null, "");
                ((t0) t0.f344539d).h(new y2(z2Var), "MicroMsg.Cdn.ThreadName");
            }
            jVar.a();
        }
        jVar.a();
    }
}
