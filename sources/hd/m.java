package hd;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import com.tencent.mm.plugin.appbrand.jsapi.ue;
import com.tencent.mm.plugin.appbrand.jsruntime.j0;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fg.a0;
import fg.y;
import java.util.Locale;
import rd5.t0;

/* loaded from: classes8.dex */
public class m implements a0, y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f260593a;

    public m(a aVar, b bVar) {
        this.f260593a = aVar;
    }

    @Override // fg.a0
    public void a(String str, String str2, int i16) {
        m2.e("Luggage.AppBrandGameServiceLogicImp", "[WAGame][AppBrand] message = [%s] stackTrace = [%s]", str, str2);
        a aVar = this.f260593a;
        com.tencent.mm.plugin.appbrand.jsruntime.b bVar = (com.tencent.mm.plugin.appbrand.jsruntime.b) ((j0) ((x) aVar.F()).getF139120e().r0(j0.class));
        if (i16 == bVar.K0().o()) {
            se.a(((x) aVar.F()).getF139120e(), "onError", String.format(Locale.ENGLISH, "{'message':'%s', 'stack': '%s'}", w2.a(str), w2.a(str2)), 0, 0);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarJ0 = bVar.J0(i16);
        if (rVarJ0 == null) {
            throw new IllegalStateException("j2v8 not follow the pattern");
        }
        ue.a(rVarJ0, "onError", String.format(Locale.ENGLISH, "{'message':'%s', 'stack': '%s'}", w2.a(str), w2.a(str2)), 0);
    }

    @Override // fg.y
    public void b(int i16) {
        a aVar = this.f260593a;
        if (((x) aVar.F()).a0() || ((x) aVar.F()).isRunning()) {
            String strM = aVar.M();
            if (TextUtils.isEmpty(strM)) {
                return;
            }
            md.g gVarA = md.g.a(strM);
            MagicBrush magicBrushY = aVar.y();
            gVarA.getClass();
            boolean z16 = x8.f182599a;
            gVarA.f303885c = SystemClock.elapsedRealtime();
            try {
                gVarA.f303888f = magicBrushY.f30024h;
            } catch (NullPointerException e16) {
                m2.n("MicroMsg.MBNiReporter", e16, "inspector null pointer!", new Object[0]);
            }
            fg.h hVar = gVarA.f303888f;
            if (hVar != null) {
                int iC = hVar.c();
                hVar.f228815b.put(iC, SystemClock.elapsedRealtime());
                gVarA.f303889g = iC;
            }
            ((t0) t0.f344539d).g(new md.a(gVarA));
            ((t0) t0.f344539d).j(new md.b(gVarA), 10L);
        }
    }

    @Override // fg.a0
    public void c(String str) {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "[WAGame][CONSOLE] output = [%s]", str);
        a aVar = this.f260593a;
        ge.n nVarI0 = ((x) aVar.F()).I0();
        if (nVarI0 == null || nVarI0.i0() == null || nVarI0.i0().f28828w) {
            aVar.C0().b(str);
        }
    }
}
