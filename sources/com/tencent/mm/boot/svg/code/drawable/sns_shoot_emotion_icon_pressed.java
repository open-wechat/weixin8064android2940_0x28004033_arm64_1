package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_shoot_emotion_icon_pressed extends c {
    private final int width = 80;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 80;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-7960954);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(37.78f, 0.0f);
                pathInstancePath.lineTo(41.06f, 0.0f);
                pathInstancePath.cubicTo(50.72f, 0.32f, 60.25f, 4.09f, 67.28f, 10.76f);
                pathInstancePath.cubicTo(74.82f, 17.7f, 79.36f, 27.62f, 80.0f, 37.82f);
                pathInstancePath.lineTo(80.0f, 41.96f);
                pathInstancePath.cubicTo(79.4f, 53.2f, 73.96f, 64.11f, 65.11f, 71.1f);
                pathInstancePath.cubicTo(58.68f, 76.45f, 50.49f, 79.36f, 42.2f, 80.0f);
                pathInstancePath.lineTo(38.02f, 80.0f);
                pathInstancePath.cubicTo(29.65f, 79.43f, 21.38f, 76.49f, 14.9f, 71.1f);
                pathInstancePath.cubicTo(5.88f, 63.97f, 0.36f, 52.77f, 0.0f, 41.29f);
                pathInstancePath.lineTo(0.0f, 38.03f);
                pathInstancePath.cubicTo(0.57f, 27.75f, 5.14f, 17.73f, 12.73f, 10.75f);
                pathInstancePath.cubicTo(19.48f, 4.33f, 28.54f, 0.68f, 37.78f, 0.0f);
                pathInstancePath.lineTo(37.78f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.35f, 21.53f);
                pathInstancePath.cubicTo(17.6f, 23.92f, 17.99f, 32.16f, 23.16f, 33.8f);
                pathInstancePath.cubicTo(27.59f, 35.1f, 30.99f, 29.79f, 29.81f, 25.87f);
                pathInstancePath.cubicTo(29.31f, 22.58f, 25.55f, 19.78f, 22.35f, 21.53f);
                pathInstancePath.lineTo(22.35f, 21.53f);
                pathInstancePath.close();
                pathInstancePath.moveTo(53.4f, 21.51f);
                pathInstancePath.cubicTo(48.31f, 23.96f, 49.12f, 33.05f, 54.92f, 33.96f);
                pathInstancePath.cubicTo(59.09f, 34.44f, 61.82f, 29.6f, 60.82f, 25.93f);
                pathInstancePath.cubicTo(60.35f, 22.64f, 56.62f, 19.79f, 53.4f, 21.51f);
                pathInstancePath.lineTo(53.4f, 21.51f);
                pathInstancePath.close();
                pathInstancePath.moveTo(11.94f, 43.0f);
                pathInstancePath.cubicTo(12.98f, 52.49f, 18.9f, 61.77f, 28.15f, 65.02f);
                pathInstancePath.cubicTo(36.8f, 68.0f, 46.7f, 67.7f, 55.11f, 64.05f);
                pathInstancePath.cubicTo(63.24f, 60.48f, 68.0f, 51.67f, 68.07f, 43.0f);
                pathInstancePath.cubicTo(49.59f, 39.13f, 30.42f, 39.11f, 11.94f, 43.0f);
                pathInstancePath.lineTo(11.94f, 43.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
