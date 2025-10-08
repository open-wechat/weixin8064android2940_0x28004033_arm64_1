package v0;

import j1.d5;
import j1.r4;
import java.util.Map;

/* loaded from: classes12.dex */
public abstract class i {

    /* renamed from: a */
    public static final o1 f377474a;

    static {
        Map map = e4.f377435a;
        f377474a = p.c(0.0f, 0.0f, new i3.h(0.1f), 3, null);
        int i16 = z1.k.f441027d;
        z1.l.a(0.5f, 0.5f);
        int i17 = z1.e.f441010e;
        z1.f.a(0.5f, 0.5f);
        int i18 = i3.m.f266506c;
        i3.n.a(1, 1);
    }

    public static final d5 a(float f16, o oVar, di5.l lVar, j1.o oVar2, int i16, int i17) {
        j1.y0 y0Var = (j1.y0) oVar2;
        y0Var.U(704104481);
        if ((i17 & 2) != 0) {
            oVar = f377474a;
        }
        o oVar3 = oVar;
        if ((i17 & 4) != 0) {
            lVar = null;
        }
        i3.h hVar = new i3.h(f16);
        v2 v2Var = p3.f377572a;
        d5 d5VarB = b(hVar, p3.f377574c, oVar3, null, lVar, y0Var, (i16 & 14) | ((i16 << 3) & y61.h.CTRL_INDEX) | ((i16 << 6) & 57344), 8);
        y0Var.o(false);
        return d5VarB;
    }

    public static final d5 b(Object obj, v2 typeConverter, o oVar, Object obj2, di5.l lVar, j1.o oVar2, int i16, int i17) {
        o oVar3;
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        j1.y0 y0Var = (j1.y0) oVar2;
        y0Var.U(-846382129);
        int i18 = i17 & 4;
        Object obj3 = j1.n.f275719a;
        if (i18 != 0) {
            y0Var.U(-492369756);
            Object objY = y0Var.y();
            int i19 = j1.o.f275753a;
            if (objY == obj3) {
                objY = p.c(0.0f, 0.0f, obj2, 3, null);
                y0Var.g0(objY);
            }
            y0Var.o(false);
            oVar3 = (o) objY;
        } else {
            oVar3 = oVar;
        }
        di5.l lVar2 = (i17 & 16) != 0 ? null : lVar;
        y0Var.U(-492369756);
        Object objY2 = y0Var.y();
        int i26 = j1.o.f275753a;
        if (objY2 == obj3) {
            objY2 = new d(obj, typeConverter, null);
            y0Var.g0(objY2);
        }
        y0Var.o(false);
        d dVar = (d) objY2;
        d5 d5VarE = r4.e(lVar2, y0Var, (i16 >> 12) & 14);
        d5 d5VarE2 = r4.e(oVar3, y0Var, (i16 >> 6) & 14);
        y0Var.U(-492369756);
        Object objY3 = y0Var.y();
        if (objY3 == obj3) {
            objY3 = zk5.z.a(-1, null, null, 6, null);
            y0Var.g0(objY3);
        }
        y0Var.o(false);
        zk5.w wVar = (zk5.w) objY3;
        j1.c2.g(new f(wVar, obj), y0Var, 0);
        j1.c2.c(wVar, new h(wVar, dVar, d5VarE2, d5VarE, null), y0Var, 8);
        q qVar = dVar.f377403c;
        y0Var.o(false);
        return qVar;
    }
}
