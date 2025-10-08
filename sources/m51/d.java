package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f302622d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f302623e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302624f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f302625g;

    public d(e eVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, Integer num, int i16) {
        this.f302625g = eVar;
        this.f302622d = lVar;
        this.f302623e = num;
        this.f302624f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 currentPageView;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f302622d;
        if (lVar.isRunning()) {
            e eVar = this.f302625g;
            eVar.getClass();
            if (lVar instanceof p5) {
                currentPageView = (p5) lVar;
            } else if (lVar instanceof t8) {
                currentPageView = ((t8) lVar).getRuntime().d0().getCurrentPage().getCurrentPageView();
            } else {
                m2.e("MicroMsg.JsApiHideKeyboard", "invalid component type while calling hide keyboard", null);
                currentPageView = null;
            }
            lVar.a(this.f302624f, eVar.o(q1.c(currentPageView, this.f302623e) ? "ok" : "fail:input not exists"));
        }
    }
}
