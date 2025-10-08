package o31;

import android.content.Context;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.magicbrush.ui.MagicBrushView;
import fg.b0;
import kotlin.jvm.internal.o;
import ng.y;

/* loaded from: classes8.dex */
public abstract class a implements b0 {

    /* renamed from: d */
    public final hd.a f316274d;

    public a(hd.a logicImpl) {
        o.g(logicImpl, "logicImpl");
        this.f316274d = logicImpl;
    }

    @Override // fg.b0
    public void m(MagicBrushView view, float[] left, float[] top, float[] width, float[] height) {
        o.g(view, "view");
        o.g(left, "left");
        o.g(top, "top");
        o.g(width, "width");
        o.g(height, "height");
    }

    @Override // fg.b0
    public MagicBrushView q() {
        hd.a aVar = this.f316274d;
        x xVar = (x) aVar.F();
        Context f139119d = xVar != null ? xVar.getF139119d() : null;
        o.d(f139119d);
        MagicBrushView magicBrushView = new MagicBrushView(f139119d, y.TextureView);
        magicBrushView.setContentDescription("ScreenCanvasMagicBrushView");
        magicBrushView.setMagicBrush(aVar.y());
        magicBrushView.setUseRawAxisTouchEvent(true);
        return magicBrushView;
    }
}
