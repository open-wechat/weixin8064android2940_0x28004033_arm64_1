package b31;

import com.github.henryye.nativeiv.BaseImageDecodeService;
import com.tencent.luggage.sdk.jsapi.component.service.d0;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.debugger.DebuggerShell;
import com.tencent.mm.plugin.appbrand.game.util.WAGameSampleUtil;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import wq4.n17;
import wq4.p17;
import wq4.q17;
import zc1.k0;

/* loaded from: classes8.dex */
public class f implements com.tencent.mm.plugin.appbrand.report.h {

    /* renamed from: a */
    public final /* synthetic */ a f11509a;

    public f(a aVar) {
        this.f11509a = aVar;
    }

    public void a(boolean z16, com.tencent.mm.plugin.appbrand.networking.p pVar) {
        ge.n nVarQ = this.f11509a.Q();
        if (nVarQ == null) {
            m2.s("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: can not get runtime!", null);
            return;
        }
        if (nVarQ.q0() || nVarQ.R) {
            m2.s("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: runtime finished. abort", null);
            return;
        }
        if (this.f11509a.f260566v.f14190c == null) {
            m2.e("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: magic brush not created or destroyed!", null);
            return;
        }
        if (!z16) {
            m2.s("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: get sampling failed!", null);
            return;
        }
        String str = nVarQ.f70470m;
        com.tencent.mm.plugin.appbrand.report.i iVar = this.f11509a.f11501J;
        com.tencent.mm.plugin.appbrand.report.quality.h hVar = com.tencent.mm.plugin.appbrand.report.quality.c.f83077a;
        k0.b(new com.tencent.mm.plugin.appbrand.report.quality.e(str, iVar));
        a aVar = this.f11509a;
        if (aVar.f11501J.f82788e != null) {
            dd.c cVar = new dd.c();
            aVar.K = cVar;
            MagicBrush magicBrushY = aVar.y();
            ge.n nVarQ2 = this.f11509a.Q();
            String str2 = nVarQ2.f70470m;
            cVar.f210121d = str2;
            m2.j("MicroMsg.MBImageDecodeRegistry", "MBImageDecodeRegistry register appid:%s,game:%b", str2, Boolean.TRUE);
            cVar.f210122e = new ArrayList();
            cVar.f210126i = 1004;
            cVar.f210118a = true;
            cVar.f210119b = new WeakReference(nVarQ2.g0() instanceof x ? (hd.p) ((x) nVarQ2.g0()).H0(hd.p.class) : null);
            BaseImageDecodeService baseImageDecodeService = magicBrushY.f30020d;
            cVar.f210120c = baseImageDecodeService;
            baseImageDecodeService.addDecodeEventListener(cVar);
            a aVar2 = this.f11509a;
            dd.c cVar2 = aVar2.K;
            n17 n17Var = aVar2.f11501J.f82788e;
            boolean z17 = n17Var.f405317d;
            int i16 = n17Var.f405318e;
            double d16 = n17Var.f405319f;
            cVar2.getClass();
            try {
                m2.j("MicroMsg.MBImageDecodeRegistry", "setConfig shouldDoSample:%b,maxSampleNum:%d,sampleRate:%f", Boolean.valueOf(z17), Integer.valueOf(i16), Double.valueOf(d16));
            } catch (Exception e16) {
                m2.n("MicroMsg.MBImageDecodeRegistry", e16, "setConfig Exception", new Object[0]);
            }
            cVar2.f210123f = z17;
            cVar2.f210124g = i16;
            cVar2.f210125h = d16;
        }
        h7 h7VarL0 = ((c0) this.f11509a.F()).l0();
        if (h7VarL0 == null) {
            m2.s("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: no game renderer!", null);
            return;
        }
        l31.a aVar3 = (l31.a) h7VarL0.P0(l31.a.class);
        if (aVar3 != null) {
            l31.t tVar = (l31.t) aVar3;
            q17 q17Var = this.f11509a.f11501J.f82787d;
            tVar.f295526x = new l31.e(q17Var, tVar.J());
            if (q17Var == null || !q17Var.f407927d) {
                m2.s("MicroMsg.WAGamePageViewRendererWC", "hy: no server config or do not need sample. do not do anything", null);
            } else {
                m2.j("MicroMsg.WAGamePageViewRendererWC", "hy: should do server sample", null);
                l31.e eVar = tVar.f295526x;
                q17 q17Var2 = eVar.f295515a;
                if (q17Var2 == null || eVar.c() == null || x8.K0(q17Var2.f407928e) || !q17Var2.f407927d || eVar.f295518d == null) {
                    m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: should not do server config!", null);
                } else if (eVar.d()) {
                    x3.i(new l31.b(eVar), 1000L);
                } else {
                    m2.s("MicroMsg.WAGameCanvasSecurityGuard", "hy: not running!", null);
                }
            }
        } else {
            m2.s("MicroMsg.AppBrandGameServiceLogicImpWC", "hy: not game renderer!", null);
        }
        q17 q17Var3 = this.f11509a.f11501J.f82787d;
        if (q17Var3 != null) {
            m2.j("MicroMsg.AppBrandGameServiceLogicImpWC", "config %b %d", Boolean.valueOf(q17Var3.f407933m), Integer.valueOf(this.f11509a.f11501J.f82787d.f407934n));
            a aVar4 = this.f11509a;
            aVar4.q0(new d0(aVar4, aVar4.f11501J.f82787d.f407933m ? r14.f407934n : -1L, WAGameSampleUtil.class));
        }
        a aVar5 = this.f11509a;
        p17 p17Var = aVar5.f11501J.f82786c;
        if (p17Var == null || p17Var.f406980d == 0 || p17Var.f406982f == 0 || p17Var.f406983g == 0 || p17Var.f406984h == 0 || p17Var.f406981e == 0) {
            if (DebuggerShell.f73159d) {
                fg.h hVar2 = aVar5.y().f30024h;
                synchronized (hVar2.f228814a) {
                    hVar2.f228819f = 5;
                    hVar2.f228821h = 10.0f;
                    hVar2.f228820g = 50;
                    hVar2.f228826m = 60;
                    hVar2.f228827n = true;
                    hVar2.f228824k = true;
                }
                return;
            }
            return;
        }
        fg.h hVar3 = aVar5.y().f30024h;
        int i17 = p17Var.f406982f;
        int i18 = p17Var.f406983g;
        float f16 = p17Var.f406984h;
        int i19 = p17Var.f406981e;
        synchronized (hVar3.f228814a) {
            hVar3.f228819f = i17;
            hVar3.f228821h = f16;
            hVar3.f228820g = i17 * i18;
            hVar3.f228826m = i19;
            hVar3.f228827n = false;
            hVar3.f228824k = true;
        }
    }
}
