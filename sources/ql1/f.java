package ql1;

import aw0.o1;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelimage.d0;
import com.tencent.mm.modelimage.n2;
import dv0.n1;
import dv0.t1;
import gb0.x0;
import hb0.l0;
import rg0.j1;
import wq4.ap;

/* loaded from: classes7.dex */
public final class f extends g implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final a f337992d;

    public f(a sendMsgInterceptorsImpl) {
        kotlin.jvm.internal.o.g(sendMsgInterceptorsImpl, "sendMsgInterceptorsImpl");
        this.f337992d = sendMsgInterceptorsImpl;
        j1.n().f345592b.a(3862, this);
    }

    @Override // ql1.g, ql1.l
    public n1 b(t1 t1Var) {
        return new n1();
    }

    @Override // ql1.g, ql1.l
    public n1 f(t1 t1Var) {
        n1 n1Var = new n1();
        kotlin.jvm.internal.o.d(t1Var);
        String str = t1Var.f216431b;
        a aVar = this.f337992d;
        String strV = aVar.v(str);
        t1Var.f216432c = aVar.u(str);
        pl1.d dVar = new pl1.d(aVar.t(), str, t1Var.f216432c, strV, t1Var.f216433d, t1Var.f216436g);
        n1Var.f216388b = dVar.f328134p.getMsgId();
        n1Var.f216387a = dVar;
        return n1Var;
    }

    @Override // ql1.g, ql1.l
    public n1 l(t1 t1Var) {
        n1 n1Var = new n1();
        if (t1Var instanceof com.tencent.mm.modelimage.g) {
            com.tencent.mm.modelimage.g gVar = (com.tencent.mm.modelimage.g) t1Var;
            String str = gVar.f216431b;
            a aVar = this.f337992d;
            String strV = aVar.v(str);
            gVar.f216432c = aVar.u(str);
            n1Var.f216387a = new pl1.c(aVar.t(), str, gVar.f216432c, strV, gVar);
        }
        return n1Var;
    }

    @Override // ql1.g, ql1.l
    public void n() {
        j1.n().f345592b.s(3862, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof pl1.a) {
            ap apVar = ((pl1.a) n1Var).f328119g.f398357e;
            int i18 = apVar.f394968d;
            this.f337992d.w(apVar.f394970f, i16, i17, str, n1Var);
        }
    }

    @Override // ql1.g, ql1.l
    public n1 q(t1 t1Var) {
        n1 n1Var = new n1();
        if (t1Var instanceof n2) {
            n2 n2Var = (n2) t1Var;
            int i16 = n2Var.f216438i;
            if (i16 != 1 && i16 == 4) {
                a aVar = this.f337992d;
                if (!aVar.r(t1Var)) {
                    return super.q(t1Var);
                }
                String field_toUser = n2Var.f67000q.field_toUser;
                kotlin.jvm.internal.o.f(field_toUser, "field_toUser");
                n2Var.f216431b = aVar.v(field_toUser);
                n2Var.f216432c = aVar.u(field_toUser);
                l0 l0Var = (l0) n0.c(l0.class);
                String str = n2Var.f66998o;
                int i17 = n2Var.f66999p;
                dm.g gVar = n2Var.f67000q;
                d0 d0Var = n2Var.f67001r;
                ((x0) l0Var).getClass();
                n1Var.f216387a = new pl1.e(aVar.t(), field_toUser, n2Var.f216432c, n2Var.f216431b, new o1(str, i17, gVar, d0Var));
            }
            return super.q(t1Var);
        }
        return n1Var;
    }
}
