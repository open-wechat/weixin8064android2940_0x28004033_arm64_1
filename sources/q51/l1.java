package q51;

import com.tencent.mm.sdk.platformtools.m2;
import r51.y2;

/* loaded from: classes11.dex */
public class l1 implements r51.h2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f333159a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f333160b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f333161c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f333162d;

    public l1(m1 m1Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, y2 y2Var) {
        this.f333162d = m1Var;
        this.f333159a = lVar;
        this.f333160b = i16;
        this.f333161c = y2Var;
    }

    @Override // r51.h2
    public void a(boolean z16) {
        m2.j("MicroMsg.JsApiMoveMapMarkerAlong", "moveMapMarkerAlong onMarkerTranslate result::%b", Boolean.valueOf(z16));
        y2 y2Var = this.f333161c;
        int i16 = this.f333160b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f333159a;
        m1 m1Var = this.f333162d;
        if (z16) {
            r51.n1 n1Var = (r51.n1) y2Var;
            n1Var.getClass();
            m1Var.F(lVar, i16, "ok", n1Var instanceof r81.h);
        } else {
            r51.n1 n1Var2 = (r51.n1) y2Var;
            n1Var2.getClass();
            m1Var.F(lVar, i16, "fail", n1Var2 instanceof r81.h);
        }
    }

    @Override // r51.h2
    public void b() {
        r51.n1 n1Var = (r51.n1) this.f333161c;
        n1Var.getClass();
        this.f333162d.F(this.f333159a, this.f333160b, "cancel", n1Var instanceof r81.h);
    }
}
