package q51;

import com.tencent.mm.sdk.platformtools.m2;
import r51.y2;

/* loaded from: classes11.dex */
public class c2 implements r51.h2 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f333127a;

    /* renamed from: b */
    public final /* synthetic */ int f333128b;

    /* renamed from: c */
    public final /* synthetic */ y2 f333129c;

    /* renamed from: d */
    public final /* synthetic */ d2 f333130d;

    public c2(d2 d2Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, y2 y2Var) {
        this.f333130d = d2Var;
        this.f333127a = lVar;
        this.f333128b = i16;
        this.f333129c = y2Var;
    }

    @Override // r51.h2
    public void a(boolean z16) {
        m2.j("MicroMsg.JsApiTranslateMapMarker", "onMarkerTranslate result::%b", Boolean.valueOf(z16));
        y2 y2Var = this.f333129c;
        int i16 = this.f333128b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f333127a;
        d2 d2Var = this.f333130d;
        if (z16) {
            r51.n1 n1Var = (r51.n1) y2Var;
            n1Var.getClass();
            d2Var.G(lVar, i16, "ok", n1Var instanceof r81.h);
        } else {
            r51.n1 n1Var2 = (r51.n1) y2Var;
            n1Var2.getClass();
            d2Var.G(lVar, i16, "fail", n1Var2 instanceof r81.h);
        }
    }

    @Override // r51.h2
    public void b() {
    }
}
