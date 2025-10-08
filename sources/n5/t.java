package n5;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final float f308850a;

    /* renamed from: b, reason: collision with root package name */
    public final float f308851b;

    /* renamed from: c, reason: collision with root package name */
    public final float f308852c;

    /* renamed from: d, reason: collision with root package name */
    public final float f308853d;

    /* renamed from: e, reason: collision with root package name */
    public final float f308854e;

    /* renamed from: f, reason: collision with root package name */
    public final float f308855f;

    /* renamed from: g, reason: collision with root package name */
    public final float f308856g;

    /* renamed from: h, reason: collision with root package name */
    public final float f308857h;

    public t(View view) {
        this.f308850a = view.getTranslationX();
        this.f308851b = view.getTranslationY();
        WeakHashMap weakHashMap = g4.o1.f235921a;
        this.f308852c = g4.d1.l(view);
        this.f308853d = view.getScaleX();
        this.f308854e = view.getScaleY();
        this.f308855f = view.getRotationX();
        this.f308856g = view.getRotationY();
        this.f308857h = view.getRotation();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.f308850a == this.f308850a && tVar.f308851b == this.f308851b && tVar.f308852c == this.f308852c && tVar.f308853d == this.f308853d && tVar.f308854e == this.f308854e && tVar.f308855f == this.f308855f && tVar.f308856g == this.f308856g && tVar.f308857h == this.f308857h;
    }

    public int hashCode() {
        float f16 = this.f308850a;
        int iFloatToIntBits = (f16 != 0.0f ? Float.floatToIntBits(f16) : 0) * 31;
        float f17 = this.f308851b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f17 != 0.0f ? Float.floatToIntBits(f17) : 0)) * 31;
        float f18 = this.f308852c;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f18 != 0.0f ? Float.floatToIntBits(f18) : 0)) * 31;
        float f19 = this.f308853d;
        int iFloatToIntBits4 = (iFloatToIntBits3 + (f19 != 0.0f ? Float.floatToIntBits(f19) : 0)) * 31;
        float f26 = this.f308854e;
        int iFloatToIntBits5 = (iFloatToIntBits4 + (f26 != 0.0f ? Float.floatToIntBits(f26) : 0)) * 31;
        float f27 = this.f308855f;
        int iFloatToIntBits6 = (iFloatToIntBits5 + (f27 != 0.0f ? Float.floatToIntBits(f27) : 0)) * 31;
        float f28 = this.f308856g;
        int iFloatToIntBits7 = (iFloatToIntBits6 + (f28 != 0.0f ? Float.floatToIntBits(f28) : 0)) * 31;
        float f29 = this.f308857h;
        return iFloatToIntBits7 + (f29 != 0.0f ? Float.floatToIntBits(f29) : 0);
    }
}
