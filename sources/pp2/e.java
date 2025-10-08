package pp2;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.Map;
import wq4.wm2;

/* loaded from: classes4.dex */
public final class e extends rn0.h {

    /* renamed from: b, reason: collision with root package name */
    public wm2 f329422b = new wm2();

    @Override // rn0.h
    public rn0.h a() {
        e eVar = new e();
        eVar.f329422b = this.f329422b;
        return eVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, rn0.q qVar, String str, dm.g gVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(sb6, "sb");
        int iB = h4.b(qVar != null ? qVar.D2 : null, qVar != null ? qVar.A2 : 0);
        if (iB == 3) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            a20 a20Var = a20.f118939a;
            sb6.append(h4.a(((Number) ((o32.g) ((oh5.n) a20.f119212s3).getValue()).p()).intValue(), h4.h(this.f329422b)));
        } else if (iB == 4) {
            sb6.append(h4.a(4, h4.h(this.f329422b)));
        } else if (iB == 5) {
            sb6.append(h4.a(5, h4.h(this.f329422b)));
        } else {
            if (iB != 6) {
                return;
            }
            sb6.append(h4.a(6, h4.h(this.f329422b)));
        }
    }

    @Override // rn0.h
    public void d(Map values, rn0.q qVar) {
        kotlin.jvm.internal.o.g(values, "values");
        this.f329422b = h4.p(".msg.appmsg.finder.detail", values);
    }

    public final wm2 f() {
        return this.f329422b;
    }
}
