package sr0;

import android.graphics.Paint;
import android.text.TextPaint;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z f358279d = new z();

    public z() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(-1);
        textPaint.setAlpha(127);
        textPaint.setTextSize((int) (js4.m.a(com.tencent.mm.sdk.platformtools.a3.f181960a).getDisplayMetrics().density * 11));
        textPaint.setTextAlign(Paint.Align.LEFT);
        return textPaint;
    }
}
