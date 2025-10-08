package r41;

import com.tencent.magicbrush.MagicBrush;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class s implements com.tencent.mm.plugin.appbrand.jsapi.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f341941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f341942e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MagicBrush f341943f;

    public s(h7 h7Var, int i16, MagicBrush magicBrush) {
        this.f341941d = h7Var;
        this.f341942e = i16;
        this.f341943f = magicBrush;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public final void b() {
        m2.j("JsApiInsertHTMLCanvasElement", "foreground", null);
        b bVar = d.f341919c;
        String appId = this.f341941d.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        d dVarA = bVar.a(appId);
        dVarA.c(this.f341942e);
        if (dVarA.d() == 1) {
            this.f341943f.f();
        }
    }
}
