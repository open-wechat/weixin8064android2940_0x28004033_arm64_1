package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class scan_detail_movie_icon extends c {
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
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(57.74f, 0.0f);
        pathInstancePath.lineTo(61.88f, 0.0f);
        pathInstancePath.cubicTo(76.5f, 0.47f, 90.87f, 6.44f, 101.42f, 16.6f);
        pathInstancePath.cubicTo(112.63f, 27.2f, 119.36f, 42.25f, 120.0f, 57.65f);
        pathInstancePath.lineTo(120.0f, 62.03f);
        pathInstancePath.cubicTo(119.47f, 77.56f, 112.7f, 92.75f, 101.39f, 103.42f);
        pathInstancePath.cubicTo(90.95f, 113.49f, 76.75f, 119.41f, 62.28f, 120.0f);
        pathInstancePath.lineTo(58.1f, 120.0f);
        pathInstancePath.cubicTo(42.07f, 119.5f, 26.38f, 112.32f, 15.65f, 100.39f);
        pathInstancePath.cubicTo(6.15f, 90.08f, 0.61f, 76.34f, 0.0f, 62.36f);
        pathInstancePath.lineTo(0.0f, 57.99f);
        pathInstancePath.cubicTo(0.53f, 42.26f, 7.48f, 26.86f, 19.05f, 16.16f);
        pathInstancePath.cubicTo(29.45f, 6.34f, 43.46f, 0.59f, 57.74f, 0.0f);
        pathInstancePath.lineTo(57.74f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(50.53f, 4.81f);
        pathInstancePath.cubicTo(34.94f, 7.39f, 20.71f, 17.0f, 12.43f, 30.46f);
        pathInstancePath.cubicTo(4.17f, 43.58f, 1.85f, 60.21f, 6.07f, 75.11f);
        pathInstancePath.cubicTo(9.83f, 88.74f, 19.02f, 100.74f, 31.15f, 108.0f);
        pathInstancePath.cubicTo(44.42f, 116.08f, 61.13f, 118.16f, 76.0f, 113.67f);
        pathInstancePath.cubicTo(89.73f, 109.64f, 101.71f, 100.06f, 108.73f, 87.6f);
        pathInstancePath.cubicTo(115.52f, 75.74f, 117.64f, 61.35f, 114.7f, 48.02f);
        pathInstancePath.cubicTo(111.63f, 33.64f, 102.57f, 20.7f, 90.16f, 12.83f);
        pathInstancePath.cubicTo(78.57f, 5.32f, 64.13f, 2.44f, 50.53f, 4.81f);
        pathInstancePath.lineTo(50.53f, 4.81f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(42.0f, 32.01f);
        pathInstancePath2.cubicTo(57.32f, 41.34f, 72.66f, 50.64f, 87.97f, 60.0f);
        pathInstancePath2.cubicTo(72.67f, 69.37f, 57.32f, 78.66f, 42.01f, 88.0f);
        pathInstancePath2.cubicTo(42.0f, 69.33f, 42.0f, 50.67f, 42.0f, 32.01f);
        pathInstancePath2.lineTo(42.0f, 32.01f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
