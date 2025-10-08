package com.tencent.mm.plugin.sns.model;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.SystemClock;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class p5 extends pn0.a {

    /* renamed from: f, reason: collision with root package name */
    public long f154815f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f154816g;

    /* renamed from: h, reason: collision with root package name */
    public final int f154817h;

    public p5(String str, com.tencent.mm.memory.r rVar, long j16) {
        super(str, rVar);
        this.f154816g = false;
        this.f154817h = 255;
        HashMap map = new HashMap();
        if (j16 != 0) {
            this.f154815f = j16;
            map.put(str, Boolean.TRUE);
            this.f154816g = true;
        } else {
            if (map.containsKey(str)) {
                return;
            }
            this.f154815f = SystemClock.uptimeMillis();
            map.put(str, Boolean.TRUE);
            this.f154816g = true;
        }
    }

    public long c() {
        SnsMethodCalculate.markStartTimeMs("getStartTime", "com.tencent.mm.plugin.sns.model.SnsFadeDrawable");
        long j16 = this.f154815f;
        SnsMethodCalculate.markEndTimeMs("getStartTime", "com.tencent.mm.plugin.sns.model.SnsFadeDrawable");
        return j16;
    }

    @Override // pn0.a, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        SnsMethodCalculate.markStartTimeMs("draw", "com.tencent.mm.plugin.sns.model.SnsFadeDrawable");
        Rect bounds = getBounds();
        Bitmap bitmap = this.f328980e.f64962d;
        if (pw3.x0.f(bitmap)) {
            boolean z16 = this.f154816g;
            int i16 = this.f154817h;
            Paint paint = this.f328979d;
            if (z16) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                float f16 = (jUptimeMillis - r12) / 150.0f;
                if (this.f154815f == 0) {
                    f16 = 0.0f;
                }
                if (f16 >= 1.0f) {
                    this.f154816g = false;
                    paint.setAlpha(i16);
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
                } else {
                    paint.setAlpha((int) (i16 * f16));
                    canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
                    invalidateSelf();
                }
            } else {
                paint.setAlpha(i16);
                canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
            }
        } else {
            canvas.drawColor(-1118482);
            this.f154815f = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("draw", "com.tencent.mm.plugin.sns.model.SnsFadeDrawable");
    }
}
