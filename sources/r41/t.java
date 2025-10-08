package r41;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class t implements com.tencent.mm.plugin.appbrand.jsapi.v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f341944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f341945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MagicBrush f341946f;

    public t(h7 h7Var, int i16, MagicBrush magicBrush) {
        this.f341944d = h7Var;
        this.f341945e = i16;
        this.f341946f = magicBrush;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public final void c() {
        m2.j("JsApiInsertHTMLCanvasElement", "background", null);
        h7 h7Var = this.f341944d;
        if (h7Var.T1().q0()) {
            return;
        }
        b bVar = d.f341919c;
        String appId = h7Var.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        d dVarA = bVar.a(appId);
        dVarA.b(this.f341945e);
        if (dVarA.d() == 0) {
            this.f341946f.e();
        }
    }
}
