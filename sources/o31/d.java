package o31;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f316284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f316285e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f316286f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f316287g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f316288h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f316289i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MagicBrushView f316290m;

    public d(int i16, int i17, int i18, int i19, int i26, e eVar, MagicBrushView magicBrushView) {
        this.f316284d = i16;
        this.f316285e = i17;
        this.f316286f = i18;
        this.f316287g = i19;
        this.f316288h = i26;
        this.f316289i = eVar;
        this.f316290m = magicBrushView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h7 h7VarL0;
        ba baVar;
        float[] fArr = {this.f316284d, this.f316285e, this.f316286f, this.f316287g, this.f316288h};
        x xVar = (x) this.f316289i.f316274d.F();
        if (xVar == null || (h7VarL0 = ((c0) xVar).l0()) == null || (baVar = h7VarL0.f81871J) == null) {
            return;
        }
        int virtualElementId = this.f316290m.getVirtualElementId();
        Boolean bool = Boolean.FALSE;
        baVar.w(virtualElementId, fArr, 0, bool, bool);
    }
}
