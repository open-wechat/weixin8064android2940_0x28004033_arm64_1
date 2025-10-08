package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class product_music_play_icon_pressed extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        paintInstancePaint3.setColor(-9276814);
        canvas.saveLayerAlpha(null, 128, 31);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(33.9f, 0.0f);
        pathInstancePath.lineTo(38.04f, 0.0f);
        pathInstancePath.cubicTo(46.52f, 0.64f, 54.84f, 4.06f, 60.93f, 10.05f);
        pathInstancePath.cubicTo(67.46f, 16.26f, 71.4f, 24.96f, 72.0f, 33.92f);
        pathInstancePath.lineTo(72.0f, 38.04f);
        pathInstancePath.cubicTo(71.41f, 47.03f, 67.47f, 55.74f, 60.93f, 61.95f);
        pathInstancePath.cubicTo(54.9f, 67.87f, 46.7f, 71.29f, 38.32f, 72.0f);
        pathInstancePath.lineTo(33.95f, 72.0f);
        pathInstancePath.cubicTo(25.01f, 71.39f, 16.3f, 67.52f, 10.12f, 61.0f);
        pathInstancePath.cubicTo(4.16f, 54.92f, 0.64f, 46.69f, 0.0f, 38.23f);
        pathInstancePath.lineTo(0.0f, 33.93f);
        pathInstancePath.cubicTo(0.66f, 23.3f, 6.2f, 13.1f, 14.85f, 6.87f);
        pathInstancePath.cubicTo(20.36f, 2.78f, 27.09f, 0.58f, 33.9f, 0.0f);
        pathInstancePath.lineTo(33.9f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.45f, 3.65f);
        pathInstancePath.cubicTo(21.99f, 5.18f, 15.07f, 9.34f, 10.31f, 15.3f);
        pathInstancePath.cubicTo(1.3f, 26.14f, 0.57f, 42.84f, 8.63f, 54.42f);
        pathInstancePath.cubicTo(17.32f, 67.89f, 36.42f, 73.03f, 50.65f, 65.55f);
        pathInstancePath.cubicTo(65.31f, 58.67f, 72.85f, 40.15f, 67.11f, 24.99f);
        pathInstancePath.cubicTo(62.07f, 9.86f, 45.05f, 0.15f, 29.45f, 3.65f);
        pathInstancePath.lineTo(29.45f, 3.65f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(26.01f, 19.02f);
        pathInstancePath2.cubicTo(35.34f, 24.67f, 44.66f, 30.33f, 53.98f, 36.0f);
        pathInstancePath2.cubicTo(44.68f, 41.69f, 35.33f, 47.31f, 26.03f, 53.0f);
        pathInstancePath2.cubicTo(25.97f, 41.67f, 26.01f, 30.34f, 26.01f, 19.02f);
        pathInstancePath2.lineTo(26.01f, 19.02f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
