package o31;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;

/* loaded from: classes8.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MagicBrushView f316275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f316276e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f316277f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f316278g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f316279h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f316280i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f316281m;

    public b(MagicBrushView magicBrushView, int i16, int i17, e eVar, int i18, int i19, int i26) {
        this.f316275d = magicBrushView;
        this.f316276e = i16;
        this.f316277f = i17;
        this.f316278g = eVar;
        this.f316279h = i18;
        this.f316280i = i19;
        this.f316281m = i26;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h7 h7VarL0;
        ba baVar;
        Context f139119d;
        Resources resources;
        DisplayMetrics displayMetrics;
        this.f316275d.setOpaque(false);
        float fFloatValue = this.f316276e;
        float fFloatValue2 = this.f316277f;
        e eVar = this.f316278g;
        x xVar = (x) eVar.f316274d.F();
        Float fValueOf = (xVar == null || (f139119d = xVar.getF139119d()) == null || (resources = f139119d.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? null : Float.valueOf(displayMetrics.density);
        if (fValueOf != null) {
            fValueOf.floatValue();
            if (fFloatValue <= 0.0f) {
                fFloatValue = 100 * fValueOf.floatValue();
            }
            if (fFloatValue2 <= 0.0f) {
                fFloatValue2 = 100 * fValueOf.floatValue();
            }
        }
        float[] fArr = {this.f316279h, this.f316280i, fFloatValue, fFloatValue2, this.f316281m};
        x xVar2 = (x) eVar.f316274d.F();
        if (xVar2 == null || (h7VarL0 = ((c0) xVar2).l0()) == null || (baVar = h7VarL0.f81871J) == null) {
            return;
        }
        MagicBrushView magicBrushView = this.f316275d;
        baVar.e(magicBrushView, magicBrushView.getVirtualElementId(), 0, fArr, 0, false);
    }
}
