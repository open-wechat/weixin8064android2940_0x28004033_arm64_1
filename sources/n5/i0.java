package n5;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* loaded from: classes3.dex */
public class i0 implements TypeEvaluator {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f308793a;

    public i0(Rect rect) {
        this.f308793a = rect;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f16, Object obj, Object obj2) {
        Rect rect = (Rect) obj;
        Rect rect2 = (Rect) obj2;
        int i16 = rect.left + ((int) ((rect2.left - r0) * f16));
        int i17 = rect.top + ((int) ((rect2.top - r1) * f16));
        int i18 = rect.right + ((int) ((rect2.right - r2) * f16));
        int i19 = rect.bottom + ((int) ((rect2.bottom - r6) * f16));
        Rect rect3 = this.f308793a;
        if (rect3 == null) {
            return new Rect(i16, i17, i18, i19);
        }
        rect3.set(i16, i17, i18, i19);
        return rect3;
    }
}
