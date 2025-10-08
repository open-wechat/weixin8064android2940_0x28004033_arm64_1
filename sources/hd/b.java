package hd;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.jsapi.se;
import com.tencent.mm.plugin.appbrand.step.KSProcessWeAppLaunch;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes8.dex */
public class b implements com.tencent.mm.plugin.appbrand.jsruntime.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f260574a;

    public b(a aVar) {
        this.f260574a = aVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public void a(String str, String str2) {
        a aVar = this.f260574a;
        x xVar = (x) aVar.F();
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = xVar == null ? null : xVar.getF139120e();
        if (f139120e == null) {
            return;
        }
        m2.e("Luggage.AppBrandGameServiceLogicImp", "[WAGameJsException] hy: wxa main context exception %s %s", str, str2);
        se.a(f139120e, "onError", String.format("{'message':'%s', 'stack': '%s'}", w2.a(str), w2.a(str2)), 0, 0);
        List list = (List) ((HashMap) fc1.b.f227708a.f227709a).get(KSProcessWeAppLaunch.NAME);
        if (list != null && list.size() > 0) {
            s.e.a(list.get(0));
            throw null;
        }
        aVar.H0(str, str2);
    }
}
