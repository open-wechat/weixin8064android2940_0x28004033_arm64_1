package o31;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f316282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MagicBrushView f316283e;

    public c(e eVar, MagicBrushView magicBrushView) {
        this.f316282d = eVar;
        this.f316283e = magicBrushView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h7 h7VarL0;
        ba baVar;
        x xVar = (x) this.f316282d.f316274d.F();
        if (xVar == null || (h7VarL0 = ((c0) xVar).l0()) == null || (baVar = h7VarL0.f81871J) == null) {
            return;
        }
        baVar.r(this.f316283e.getVirtualElementId());
    }
}
