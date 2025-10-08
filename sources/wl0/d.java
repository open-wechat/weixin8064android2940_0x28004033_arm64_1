package wl0;

import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d extends vl0.g {

    /* renamed from: e */
    public vn.h f393327e;

    /* renamed from: f */
    public String f393328f;

    /* renamed from: g */
    public a f393329g;

    /* renamed from: h */
    public am0.b f393330h;

    /* renamed from: i */
    public final Camera.AutoFocusCallback f393331i;

    public d() {
        int i16 = jn0.d.I0;
        this.f393328f = "auto";
        this.f393331i = new c(this);
    }

    @Override // vl0.g
    public void a(boolean z16, int i16, int i17, int i18, int i19, int i26) {
        if (i26 > 0 && i19 > 0) {
            super.a(z16, i16, i17, i18, i19, i26);
            this.f393329g = new a(z16, i16, this.f384206d);
            return;
        }
        m2.e("MicroMsg.Camera.Camera1FocusHelper", "updateTransformer fail viewWidth:" + i19 + " viewHeight:" + i26, null);
    }

    public final Rect b(float f16, float f17, float f18, int i16, int i17) {
        RectF rectF;
        float f19 = 80 * f18;
        RectF rectF2 = new RectF();
        rectF2.set(Math.max(f16 - f19, 0.0f), Math.max(f17 - f19, 0.0f), Math.min(f16 + f19, i16), Math.min(f17 + f19, i17));
        a aVar = this.f393329g;
        if (aVar != null) {
            rectF = new RectF();
            aVar.f393317a.mapRect(rectF, rectF2);
        } else {
            rectF = null;
        }
        Rect rect = new Rect();
        if (rectF != null) {
            rectF.round(rect);
        }
        return rect;
    }
}
