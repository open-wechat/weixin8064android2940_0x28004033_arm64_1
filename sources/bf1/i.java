package bf1;

import android.os.Handler;
import bv4.w;
import c71.b2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dd1.b0;
import dd1.u;
import dd1.v;
import o71.i0;
import ph5.c0;
import t81.w0;

@cv4.b
/* loaded from: classes8.dex */
public class i extends w implements w0 {
    @Override // t81.w0
    public m71.e Sg(ze.f fVar, final Handler handler) {
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL;
        if ((fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) && (lVarL = fVar.l()) != null) {
            b2.a(lVarL.getAppId());
        }
        i$$a i__a = new i$$a();
        int iD = com.tencent.mm.plugin.appbrand.utils.p.d();
        if (-1 != iD) {
            if (iD == 3) {
                m2.j("MicroMsg.SameLayer.AppBrandXWebVideoStrategy", "createMediaPlayer, use SysMediaPlayer", null);
                kotlin.jvm.internal.o.g(handler, "handler");
                return new u(c0.i(new fd1.c(handler), fd1.a.f227862a));
            }
            if (iD == 4) {
                m2.j("MicroMsg.SameLayer.AppBrandXWebVideoStrategy", "createMediaPlayer, use ExoMediaPlayer", null);
                v vVar = new v() { // from class: bf1.i$$b
                    @Override // dd1.v
                    public final m71.r a(b0 b0Var) {
                        return gd1.q.N.a(a3.f181960a, handler.getLooper(), false, b0Var);
                    }
                };
                v vVar2 = new v() { // from class: bf1.i$$c
                    @Override // dd1.v
                    public final m71.r a(b0 b0Var) {
                        return new i0(handler, com.tencent.mm.plugin.appbrand.utils.p.c(), com.tencent.mm.plugin.appbrand.utils.p.b(), com.tencent.mm.plugin.appbrand.utils.p.a());
                    }
                };
                kotlin.jvm.internal.o.g(handler, "handler");
                return new u(c0.i(new dd1.b(vVar, handler), new dd1.a(vVar2, handler)));
            }
            if (iD == 5) {
                return i__a.Sg(fVar, handler);
            }
        }
        return i__a.Sg(fVar, handler);
    }
}
