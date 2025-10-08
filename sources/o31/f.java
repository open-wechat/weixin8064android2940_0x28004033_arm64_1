package o31;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.ui.MagicBrushView;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.plugin.appbrand.page.de;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f316291d;

    /* renamed from: e */
    public final /* synthetic */ MagicBrushView f316292e;

    /* renamed from: f */
    public final /* synthetic */ int f316293f;

    /* renamed from: g */
    public final /* synthetic */ int f316294g;

    /* renamed from: h */
    public final /* synthetic */ int f316295h;

    /* renamed from: i */
    public final /* synthetic */ int f316296i;

    /* renamed from: m */
    public final /* synthetic */ int f316297m;

    public f(i iVar, MagicBrushView magicBrushView, int i16, int i17, int i18, int i19, int i26) {
        this.f316291d = iVar;
        this.f316292e = magicBrushView;
        this.f316293f = i16;
        this.f316294g = i17;
        this.f316295h = i18;
        this.f316296i = i19;
        this.f316297m = i26;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context f139119d;
        Resources resources;
        DisplayMetrics displayMetrics;
        h7 h7VarL0;
        ba baVar;
        h7 h7VarL02;
        Context f139119d2;
        i iVar = this.f316291d;
        Float fValueOf = null;
        if (iVar.f316307e == null) {
            x xVar = (x) iVar.f316274d.F();
            iVar.f316307e = (xVar == null || (f139119d2 = xVar.getF139119d()) == null) ? null : new FrameLayout(f139119d2);
            if (iVar.f316307e != null) {
                x xVar2 = (x) iVar.f316274d.F();
                if (((xVar2 == null || (h7VarL02 = ((c0) xVar2).l0()) == null) ? null : h7VarL02.f81871J) != null) {
                    x xVar3 = (x) iVar.f316274d.F();
                    if (xVar3 != null && (h7VarL0 = ((c0) xVar3).l0()) != null && (baVar = h7VarL0.f81871J) != null) {
                        FrameLayout frameLayout = iVar.f316307e;
                        o.d(frameLayout);
                        de.a(baVar, frameLayout);
                    }
                }
            }
            m2.e("MicroMsg.LegacyScreenCanvasViewDelegate", "hy: component or context already released!", null);
            return;
        }
        og.g gVar = iVar.f316308f;
        FrameLayout frameLayout2 = iVar.f316307e;
        o.d(frameLayout2);
        int i16 = this.f316293f;
        MagicBrushView magicBrushView = this.f316292e;
        int iA = gVar.a(frameLayout2, magicBrushView, i16);
        magicBrushView.setOpaque(false);
        x xVar4 = (x) iVar.f316274d.F();
        if (xVar4 != null && (f139119d = xVar4.getF139119d()) != null && (resources = f139119d.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            fValueOf = Float.valueOf(displayMetrics.density);
        }
        int iFloatValue = this.f316294g;
        int iFloatValue2 = this.f316295h;
        if (fValueOf != null) {
            fValueOf.floatValue();
            if (iFloatValue <= 0) {
                iFloatValue = (int) (100 * fValueOf.floatValue());
            }
            if (iFloatValue2 <= 0) {
                iFloatValue2 = (int) (100 * fValueOf.floatValue());
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iFloatValue, iFloatValue2);
        layoutParams.setMargins(this.f316296i, this.f316297m, 0, 0);
        FrameLayout frameLayout3 = iVar.f316307e;
        o.d(frameLayout3);
        frameLayout3.addView(magicBrushView, iA, layoutParams);
        magicBrushView.setOpaque(false);
    }
}
