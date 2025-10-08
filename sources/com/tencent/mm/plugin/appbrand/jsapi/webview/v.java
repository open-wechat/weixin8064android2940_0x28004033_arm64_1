package com.tencent.mm.plugin.appbrand.jsapi.webview;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.v5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;

/* loaded from: classes6.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h7 f78965d;

    /* renamed from: e */
    public final /* synthetic */ boolean f78966e;

    public v(t tVar, h7 h7Var, boolean z16) {
        this.f78965d = h7Var;
        this.f78966e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        h7 h7Var = this.f78965d;
        if (h7Var instanceof l31.o) {
            return;
        }
        if (this.f78966e) {
            h21.f fVarW0 = h7Var.W0();
            Objects.requireNonNull(fVarW0);
            nb1.m[] mVarArr = nb1.m.f309628n;
            String str = fVarW0.f258328m;
            if (ym5.a.b(mVarArr, nb1.m.c(str))) {
                m2.j("MicroMsg.AppBrand.JsApiInsertHTMLWebView", "inflateView enableCustomNavigationForLandscape works for appId:%s, url%s, config:%s", h7Var.getAppId(), h7Var.e1(), str);
                return;
            }
        }
        db1.h hVar = (db1.h) h7Var.P0(db1.h.class);
        if (hVar != null) {
            hVar.f(true);
            hVar.c(false);
        } else if (h7Var.f76753q) {
            nh5.a.h("AppBrandPageViewPullDownExtension is null");
            throw null;
        }
        h7Var.p(new v5(h7Var));
        rd1.b bVar = h7Var.H;
        bVar.E.add(new u(this));
        bVar.h(com.tencent.mm.plugin.appbrand.utils.d.f85163e.isEnable(), bVar.getMainTitle());
    }
}
