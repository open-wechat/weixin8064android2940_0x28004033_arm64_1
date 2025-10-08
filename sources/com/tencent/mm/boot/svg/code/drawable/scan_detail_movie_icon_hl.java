package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scan_detail_movie_icon_hl extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
        }
        if (i16 != 2) {
            return 0;
        }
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        canvas.saveLayerAlpha(null, 192, 31);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(57.64f, 0.0f);
        pathInstancePath.lineTo(62.28f, 0.0f);
        pathInstancePath.cubicTo(76.76f, 0.59f, 90.96f, 6.52f, 101.4f, 16.59f);
        pathInstancePath.cubicTo(112.61f, 27.16f, 119.33f, 42.17f, 120.0f, 57.54f);
        pathInstancePath.lineTo(120.0f, 62.43f);
        pathInstancePath.cubicTo(119.34f, 77.55f, 112.85f, 92.35f, 101.95f, 102.89f);
        pathInstancePath.cubicTo(91.57f, 113.17f, 77.33f, 119.24f, 62.78f, 120.0f);
        pathInstancePath.lineTo(57.65f, 120.0f);
        pathInstancePath.cubicTo(42.48f, 119.36f, 27.64f, 112.85f, 17.09f, 101.92f);
        pathInstancePath.cubicTo(6.78f, 91.48f, 0.68f, 77.16f, 0.0f, 62.53f);
        pathInstancePath.lineTo(0.0f, 57.62f);
        pathInstancePath.cubicTo(0.63f, 42.94f, 6.74f, 28.56f, 17.08f, 18.09f);
        pathInstancePath.cubicTo(27.63f, 7.16f, 42.47f, 0.64f, 57.64f, 0.0f);
        pathInstancePath.lineTo(57.64f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.51f, 4.65f);
        pathInstancePath.cubicTo(36.05f, 6.93f, 21.8f, 16.1f, 13.25f, 29.18f);
        pathInstancePath.cubicTo(4.8f, 41.83f, 1.96f, 58.0f, 5.48f, 72.79f);
        pathInstancePath.cubicTo(8.55f, 86.14f, 16.78f, 98.19f, 28.04f, 105.97f);
        pathInstancePath.cubicTo(39.28f, 113.88f, 53.5f, 117.33f, 67.12f, 115.54f);
        pathInstancePath.cubicTo(82.63f, 113.66f, 97.09f, 104.84f, 105.96f, 91.99f);
        pathInstancePath.cubicTo(114.35f, 80.09f, 117.7f, 64.82f, 115.18f, 50.48f);
        pathInstancePath.cubicTo(112.74f, 35.87f, 104.15f, 22.44f, 91.97f, 14.03f);
        pathInstancePath.cubicTo(80.35f, 5.86f, 65.54f, 2.46f, 51.51f, 4.65f);
        pathInstancePath.lineTo(51.51f, 4.65f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(42.01f, 32.0f);
        pathInstancePath2.cubicTo(57.33f, 41.35f, 72.67f, 50.66f, 87.99f, 60.0f);
        pathInstancePath2.cubicTo(72.67f, 69.34f, 57.34f, 78.67f, 42.01f, 87.99f);
        pathInstancePath2.cubicTo(42.0f, 69.33f, 41.99f, 50.67f, 42.01f, 32.0f);
        pathInstancePath2.lineTo(42.01f, 32.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
