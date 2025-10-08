package hd;

import android.webkit.JavascriptInterface;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.jsruntime.j0;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.sdk.platformtools.m2;
import fg.c0;
import fg.x$$a;

/* loaded from: classes8.dex */
public class u extends com.tencent.luggage.sdk.jsapi.component.service.f {

    /* renamed from: h, reason: collision with root package name */
    public boolean f260597h;

    public u(x xVar, j0 j0Var) {
        super(xVar, j0Var);
        this.f260597h = false;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public com.tencent.mm.plugin.appbrand.jsruntime.r a() {
        boolean z16;
        com.tencent.mm.plugin.appbrand.jsruntime.r rVarA = super.a();
        if (this.f260597h) {
            try {
                com.tencent.mm.plugin.appbrand.jsruntime.n nVar = (com.tencent.mm.plugin.appbrand.jsruntime.n) rVarA;
                if (!l0.class.isInstance(nVar)) {
                    nVar = null;
                }
                p pVar = (p) this.f28918d.H0(p.class);
                if (pVar != null) {
                    MagicBrush magicBrushY = ((a) pVar).y();
                    magicBrushY.n(new x$$a(new c0(nVar.Q(), nVar.L(), nVar.B()), magicBrushY));
                } else {
                    m2.s("MicroMsg.WAGameJsContextInterfaceLU", "No extension found!", null);
                }
                z16 = true;
            } catch (NullPointerException e16) {
                m2.e("MicroMsg.WAGameJsContextInterfaceLU", "injectNativeGlobal failed [%s]", e16);
                z16 = false;
            }
        } else {
            z16 = true;
        }
        m2.j("MicroMsg.WAGameJsContextInterfaceLU", "alloc injectNativeGlobal = [%b], ret = [%b]", Boolean.valueOf(this.f260597h), Boolean.valueOf(z16));
        return rVarA;
    }

    @JavascriptInterface
    public int allocNativeGlobal() {
        this.f260597h = true;
        int iAlloc = alloc();
        m2.j("MicroMsg.WAGameJsContextInterfaceLU", "alloc injectNativeGlobal = [%b], ret = [%d]", Boolean.valueOf(this.f260597h), Integer.valueOf(iAlloc));
        this.f260597h = false;
        return iAlloc;
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public String g() {
        return "WAGameSubContext.js";
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void u() {
        super.u();
        m2.j("MicroMsg.WAGameJsContextInterfaceLU", "hy: injected WAGameJSContextInterface", null);
    }

    @Override // com.tencent.luggage.sdk.jsapi.component.service.f
    public void x(int i16, String str) {
        if (this.f260597h) {
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) ((com.tencent.mm.plugin.appbrand.jsruntime.b) this.f28919e).J0(i16)).evaluateJavascript(zc1.h.e("wxa_library/NativeGlobal-WAGame.js"), null);
        }
    }
}
