package nz4;

import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.pluginsdk.model.g3;

/* loaded from: classes6.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b2 f315790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(b2 b2Var) {
        super(1);
        this.f315790d = b2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ra1.v0 v0Var;
        String strG;
        g73.f fVar;
        jy4.e state = (jy4.e) obj;
        kotlin.jvm.internal.o.g(state, "state");
        jy4.r rVar = (jy4.r) state.a(jy4.r.class);
        b2 b2Var = this.f315790d;
        if (rVar != null) {
            jy4.e eVarI3 = b2Var.I3();
            String str = eVarI3 != null ? eVarI3.f284748w : null;
            jy4.e eVarI32 = b2Var.I3();
            String string = (eVarI32 == null || (fVar = eVarI32.f284737i) == null) ? null : fVar.getString(fVar.f236587d + 13);
            bs.a0 a0Var = (bs.a0) bv4.n0.c(bs.a0.class);
            rn0.q qVarU = rn0.q.u(string);
            if (qVarU == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppAttachDownLoadUtil", "parse content error?? content:%s", string);
                strG = "";
            } else {
                bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
                String str2 = qVarU.f347455n;
                ((as.a) vVar).getClass();
                strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str2);
                kotlin.jvm.internal.o.f(strG, "getMimeTypeByExt(...)");
            }
            ((as.s) a0Var).getClass();
            if (!g3.k(str, strG)) {
                jy4.e eVarI33 = b2Var.I3();
                String str3 = eVarI33 != null ? eVarI33.E : null;
                jy4.e eVarI34 = b2Var.I3();
                String str4 = eVarI34 != null ? eVarI34.f284748w : null;
                if (yy0.t1.b(str3)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.File.LoadOpenMaterialsUIC", "loadOpenMaterials, filePath is empty", null);
                } else if (!kotlin.jvm.internal.o.b(str3, b2Var.f315638d) || b2Var.f315639e == null) {
                    kotlin.jvm.internal.o.d(str3);
                    MaterialModel materialModelB = MaterialModel.b(str3, str4);
                    m4 m4Var = (m4) bv4.n0.c(m4.class);
                    if (m4Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.File.LoadOpenMaterialsUIC", "loadOpenMaterials, openMaterialService is null", null);
                    } else {
                        ra1.p pVar = (ra1.p) m4Var;
                        if (pVar.Ba(ta1.g.ATTACH)) {
                            pVar.ma(materialModelB, new y1(b2Var, materialModelB, m4Var));
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.LoadOpenMaterialsUIC", "loadOpenMaterials, openMaterialService is not enabled", null);
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.LoadOpenMaterialsUIC", "loadOpenMaterials, already load", null);
                }
            }
        }
        if (((jy4.t) state.a(jy4.t.class)) != null && (v0Var = b2Var.f315640f) != null) {
            v0Var.t();
        }
        return oh5.f0.f319900a;
    }
}
