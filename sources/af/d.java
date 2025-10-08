package af;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes8.dex */
public abstract class d {
    public static p5 f(ze.f fVar) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar.l();
        if (lVarL instanceof p5) {
            return (p5) lVarL;
        }
        m2.s("MicroMsg.AppBrand.PipPluginHandlerCommons", "getPageView, component(%s) is not AppBrandPageView", lVarL);
        if (lVarL instanceof t8) {
            return ((t8) lVarL).l0();
        }
        m2.s("MicroMsg.AppBrand.PipPluginHandlerCommons", "getPageView, component(%s) is not AppBrandService", lVarL);
        return null;
    }

    public boolean a(ze.f fVar) {
        p5 p5VarF;
        com.tencent.mm.plugin.appbrand.pip.o0 o0VarH;
        m2.j(e(), "amIPipPlayer", null);
        if (fVar == null || (p5VarF = f(fVar)) == null || (o0VarH = h(p5VarF)) == null) {
            return false;
        }
        return Objects.equals(o0VarH.f82434m, d());
    }

    public void b(ze.f fVar) {
        m2.j(e(), "exitPip", null);
        p5 p5VarF = f(fVar);
        f51.d dVar = f51.f.f225949d;
        if (p5VarF == null) {
            fVar.h(dVar);
            return;
        }
        com.tencent.mm.plugin.appbrand.pip.o0 o0VarH = h(p5VarF);
        if (o0VarH == null) {
            fVar.h(dVar);
            return;
        }
        int iOrdinal = o0VarH.g(c()).ordinal();
        if (iOrdinal == 1) {
            fVar.h(f51.g.f225970i);
        } else if (iOrdinal != 2) {
            fVar.h(f51.f.f225946a);
        } else {
            fVar.h(f51.g.f225969h);
        }
    }

    public abstract int c();

    public abstract String d();

    public abstract String e();

    public abstract f g();

    public final com.tencent.mm.plugin.appbrand.pip.o0 h(p5 p5Var) {
        AppBrandRuntime runtime = p5Var.getRuntime();
        if (runtime == null) {
            m2.s(e(), "handlePipInfo, null == runtime", null);
            return null;
        }
        com.tencent.mm.plugin.appbrand.pip.o0 o0VarE0 = runtime.e0();
        if (o0VarE0 != null) {
            return o0VarE0;
        }
        m2.s(e(), "handlePipInfo, null == pipManager", null);
        return null;
    }

    public abstract l61.n i();

    /* JADX WARN: Removed duplicated region for block: B:171:0x0106 A[Catch: Exception -> 0x0153, TryCatch #0 {Exception -> 0x0153, blocks: (B:140:0x00a6, B:169:0x00fe, B:171:0x0106, B:173:0x0110, B:176:0x011c, B:143:0x00b4, B:165:0x00f4, B:166:0x00f7, B:167:0x00fa), top: B:221:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x011c A[Catch: Exception -> 0x0153, TRY_LEAVE, TryCatch #0 {Exception -> 0x0153, blocks: (B:140:0x00a6, B:169:0x00fe, B:171:0x0106, B:173:0x0110, B:176:0x011c, B:143:0x00b4, B:165:0x00f4, B:166:0x00f7, B:167:0x00fa), top: B:221:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(ze.f r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: af.d.j(ze.f, java.lang.String):void");
    }

    public void k(ze.f fVar) {
        com.tencent.mm.plugin.appbrand.pip.o0 o0VarH;
        m2.j(e(), "removePipId", null);
        p5 p5VarF = f(fVar);
        if (p5VarF == null || (o0VarH = h(p5VarF)) == null) {
            return;
        }
        l61.n nVarI = i();
        String strD = d();
        o0VarH.getClass();
        com.tencent.mm.plugin.appbrand.pip.d dVarH = o0VarH.h(p5VarF.hashCode());
        if (dVarH == null) {
            return;
        }
        dVarH.c(nVarI, strD);
    }
}
