package ob;

import android.graphics.Paint;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f317624a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f317625b;

    /* renamed from: c, reason: collision with root package name */
    public float f317626c;

    /* renamed from: d, reason: collision with root package name */
    public float f317627d;

    /* renamed from: e, reason: collision with root package name */
    public i f317628e;

    public f(Paint paint) {
        HashMap map = new HashMap(256);
        this.f317625b = map;
        this.f317628e = i.ANY;
        this.f317624a = paint;
        map.clear();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f16 = fontMetrics.bottom;
        float f17 = fontMetrics.top;
        this.f317626c = f16 - f17;
        this.f317627d = -f17;
    }

    public float a(char c16) {
        if (c16 == 0) {
            return 0.0f;
        }
        Map map = this.f317625b;
        Float f16 = (Float) ((HashMap) map).get(Character.valueOf(c16));
        if (f16 != null) {
            return f16.floatValue();
        }
        float fMeasureText = this.f317624a.measureText(Character.toString(c16));
        ((HashMap) map).put(Character.valueOf(c16), Float.valueOf(fMeasureText));
        return fMeasureText;
    }
}
