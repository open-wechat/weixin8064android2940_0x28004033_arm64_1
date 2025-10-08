package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_ad_link_tag_weapp_dark extends c {
    private final int width = 13;
    private final int height = 13;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 13;
        }
        if (i16 == 2) {
            Canvas canvas = (Canvas) objArr[0];
            Looper looper = (Looper) objArr[1];
            c.instanceMatrix(looper);
            c.instanceMatrixArray(looper);
            Paint paintInstancePaint = c.instancePaint(looper);
            paintInstancePaint.setFlags(385);
            paintInstancePaint.setStyle(Paint.Style.FILL);
            Paint paintInstancePaint2 = c.instancePaint(looper);
            paintInstancePaint2.setFlags(385);
            paintInstancePaint2.setStyle(Paint.Style.STROKE);
            paintInstancePaint.setColor(-16777216);
            paintInstancePaint2.setStrokeWidth(1.0f);
            paintInstancePaint2.setStrokeCap(Paint.Cap.BUTT);
            paintInstancePaint2.setStrokeJoin(Paint.Join.MITER);
            paintInstancePaint2.setStrokeMiter(4.0f);
            paintInstancePaint2.setPathEffect(null);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(1291845631);
            paintInstancePaint3.setColor(1291845631);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(8.70469f, 3.08218f);
            pathInstancePath.cubicTo(7.70271f, 3.08218f, 6.98753f, 3.7955f, 6.98753f, 4.56227f);
            pathInstancePath.lineTo(6.98783f, 8.4338f);
            pathInstancePath.cubicTo(6.98783f, 9.84038f, 5.72888f, 10.8889f, 4.29567f, 10.8889f);
            pathInstancePath.cubicTo(2.86246f, 10.8889f, 1.60352f, 9.84038f, 1.60352f, 8.4338f);
            pathInstancePath.cubicTo(1.60352f, 7.19584f, 2.57871f, 6.23524f, 3.78962f, 6.02272f);
            pathInstancePath.cubicTo(4.2515f, 5.94165f, 4.49641f, 6.25905f, 4.34823f, 6.60476f);
            pathInstancePath.cubicTo(4.25225f, 6.82869f, 4.05378f, 6.96816f, 3.75534f, 7.05311f);
            pathInstancePath.cubicTo(3.05156f, 7.25343f, 2.57852f, 7.81917f, 2.57852f, 8.4338f);
            pathInstancePath.cubicTo(2.57852f, 9.20057f, 3.29369f, 9.9139f, 4.29567f, 9.9139f);
            pathInstancePath.cubicTo(5.29765f, 9.9139f, 6.01283f, 9.20057f, 6.01283f, 8.4338f);
            pathInstancePath.lineTo(6.01253f, 4.56227f);
            pathInstancePath.cubicTo(6.01253f, 3.1557f, 7.27148f, 2.10718f, 8.70469f, 2.10718f);
            pathInstancePath.cubicTo(10.1379f, 2.10718f, 11.3968f, 3.1557f, 11.3968f, 4.56227f);
            pathInstancePath.cubicTo(11.3968f, 5.80023f, 10.4216f, 6.76084f, 9.21074f, 6.97336f);
            pathInstancePath.cubicTo(8.74886f, 7.05442f, 8.50395f, 6.73702f, 8.65213f, 6.39132f);
            pathInstancePath.cubicTo(8.74811f, 6.16738f, 8.94658f, 6.02791f, 9.24502f, 5.94297f);
            pathInstancePath.cubicTo(9.9488f, 5.74265f, 10.4218f, 5.1769f, 10.4218f, 4.56227f);
            pathInstancePath.cubicTo(10.4218f, 3.7955f, 9.70667f, 3.08218f, 8.70469f, 3.08218f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
