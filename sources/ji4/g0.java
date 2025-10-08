package ji4;

import android.graphics.Paint;
import android.graphics.Typeface;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final g0 f280270d = new g0();

    public g0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        Paint paint = new Paint();
        paint.setTextSize(ah0.v.R(15));
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        return Float.valueOf(paint.measureText("\u6d4b"));
    }
}
