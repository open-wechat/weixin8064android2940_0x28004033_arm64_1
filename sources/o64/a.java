package o64;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import y45.n;

/* loaded from: classes3.dex */
public final class a extends n {

    /* renamed from: e, reason: collision with root package name */
    public static final int f316889e = is4.a.b(a3.f181960a, 4);

    @Override // y45.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i16, int i17, float f16, int i18, int i19, int i26, Paint paint) {
        o.g(canvas, "canvas");
        o.g(paint, "paint");
        super.draw(canvas, charSequence, i16, i17, f16, i18, i19, i26, paint);
    }

    @Override // y45.n, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i16, int i17, Paint.FontMetricsInt fontMetricsInt) {
        o.g(paint, "paint");
        return super.getSize(paint, charSequence, i16, i17, fontMetricsInt) + f316889e;
    }
}
