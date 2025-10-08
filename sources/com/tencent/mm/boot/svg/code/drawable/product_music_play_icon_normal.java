package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class product_music_play_icon_normal extends c {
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
        paintInstancePaint3.setColor(-6710887);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(33.88f, 0.0f);
        pathInstancePath.lineTo(37.99f, 0.0f);
        pathInstancePath.cubicTo(46.5f, 0.63f, 54.85f, 4.06f, 60.96f, 10.08f);
        pathInstancePath.cubicTo(67.43f, 16.24f, 71.33f, 24.85f, 72.0f, 33.73f);
        pathInstancePath.lineTo(72.0f, 37.97f);
        pathInstancePath.cubicTo(71.44f, 46.97f, 67.49f, 55.71f, 60.95f, 61.93f);
        pathInstancePath.cubicTo(54.91f, 67.87f, 46.69f, 71.3f, 38.29f, 72.0f);
        pathInstancePath.lineTo(34.16f, 72.0f);
        pathInstancePath.cubicTo(25.58f, 71.47f, 17.17f, 67.95f, 11.02f, 61.9f);
        pathInstancePath.cubicTo(4.53f, 55.72f, 0.62f, 47.06f, 0.0f, 38.14f);
        pathInstancePath.lineTo(0.0f, 34.2f);
        pathInstancePath.cubicTo(0.52f, 24.67f, 4.91f, 15.44f, 12.08f, 9.12f);
        pathInstancePath.cubicTo(18.04f, 3.69f, 25.89f, 0.64f, 33.88f, 0.0f);
        pathInstancePath.lineTo(33.88f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.41f, 3.66f);
        pathInstancePath.cubicTo(22.9f, 5.01f, 16.79f, 8.34f, 12.2f, 13.16f);
        pathInstancePath.cubicTo(1.73f, 23.69f, -0.01f, 41.47f, 8.24f, 53.82f);
        pathInstancePath.cubicTo(16.74f, 67.7f, 36.16f, 73.15f, 50.6f, 65.58f);
        pathInstancePath.cubicTo(65.28f, 58.72f, 72.84f, 40.21f, 67.13f, 25.04f);
        pathInstancePath.cubicTo(62.1f, 9.87f, 45.03f, 0.13f, 29.41f, 3.66f);
        pathInstancePath.lineTo(29.41f, 3.66f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(26.0f, 19.01f);
        pathInstancePath2.cubicTo(35.33f, 24.67f, 44.66f, 30.33f, 53.99f, 36.0f);
        pathInstancePath2.cubicTo(44.67f, 41.67f, 35.34f, 47.33f, 26.0f, 52.99f);
        pathInstancePath2.lineTo(26.0f, 19.01f);
        pathInstancePath2.lineTo(26.0f, 19.01f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
