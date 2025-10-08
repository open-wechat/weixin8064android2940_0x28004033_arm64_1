package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_group_icon_new_outlined extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setColor(-1649222);
        paintInstancePaint3.setStrokeWidth(3.0f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.5f, 5.59106f);
        pathInstancePath.cubicTo(1.5f, 3.33163f, 3.33163f, 1.5f, 5.59106f, 1.5f);
        pathInstancePath.lineTo(42.40894f, 1.5f);
        pathInstancePath.cubicTo(44.66837f, 1.5f, 46.5f, 3.33163f, 46.5f, 5.59106f);
        pathInstancePath.lineTo(46.5f, 42.40894f);
        pathInstancePath.cubicTo(46.5f, 44.66837f, 44.66837f, 46.5f, 42.40894f, 46.5f);
        pathInstancePath.lineTo(5.59106f, 46.5f);
        pathInstancePath.cubicTo(3.33163f, 46.5f, 1.5f, 44.66837f, 1.5f, 42.40894f);
        pathInstancePath.lineTo(1.5f, 5.59106f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1649222);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.51f, 10.25f);
        pathInstancePath2.cubicTo(25.53f, 11.69f, 26.55f, 13.25f, 27.54f, 14.93f);
        pathInstancePath2.lineTo(25.65f, 15.86f);
        pathInstancePath2.lineTo(30.6f, 15.86f);
        pathInstancePath2.cubicTo(31.53f, 14.09f, 32.34f, 12.17f, 33.06f, 10.13f);
        pathInstancePath2.lineTo(35.73f, 11.09f);
        pathInstancePath2.cubicTo(35.07f, 12.86f, 34.35f, 14.45f, 33.57f, 15.86f);
        pathInstancePath2.lineTo(37.23f, 15.86f);
        pathInstancePath2.lineTo(37.23f, 18.53f);
        pathInstancePath2.lineTo(34.02f, 18.53f);
        pathInstancePath2.lineTo(34.02f, 24.98f);
        pathInstancePath2.lineTo(37.83f, 24.98f);
        pathInstancePath2.lineTo(37.83f, 27.65f);
        pathInstancePath2.lineTo(34.02f, 27.65f);
        pathInstancePath2.lineTo(34.02f, 37.94f);
        pathInstancePath2.lineTo(31.26f, 37.94f);
        pathInstancePath2.lineTo(31.26f, 27.65f);
        pathInstancePath2.lineTo(26.55f, 27.65f);
        pathInstancePath2.cubicTo(26.28f, 29.78f, 25.83f, 31.58f, 25.23f, 33.08f);
        pathInstancePath2.cubicTo(24.27f, 35.3f, 22.71f, 37.01f, 20.55f, 38.21f);
        pathInstancePath2.lineTo(18.99f, 35.75f);
        pathInstancePath2.cubicTo(20.94f, 34.55f, 22.26f, 33.02f, 22.98f, 31.19f);
        pathInstancePath2.cubicTo(23.34f, 30.14f, 23.61f, 28.97f, 23.79f, 27.65f);
        pathInstancePath2.lineTo(20.22f, 27.65f);
        pathInstancePath2.lineTo(20.22f, 24.98f);
        pathInstancePath2.lineTo(24.03f, 24.98f);
        pathInstancePath2.cubicTo(24.06f, 24.5f, 24.09f, 24.02f, 24.09f, 23.54f);
        pathInstancePath2.lineTo(24.09f, 18.53f);
        pathInstancePath2.lineTo(20.76f, 18.53f);
        pathInstancePath2.lineTo(20.76f, 15.86f);
        pathInstancePath2.lineTo(25.02f, 15.86f);
        pathInstancePath2.cubicTo(24.12f, 14.18f, 23.16f, 12.68f, 22.14f, 11.36f);
        pathInstancePath2.lineTo(24.51f, 10.25f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(26.79f, 24.98f);
        pathInstancePath2.lineTo(31.26f, 24.98f);
        pathInstancePath2.lineTo(31.26f, 18.53f);
        pathInstancePath2.lineTo(26.85f, 18.53f);
        pathInstancePath2.lineTo(26.85f, 23.54f);
        pathInstancePath2.lineTo(26.79f, 24.98f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.71f, 22.01f);
        pathInstancePath2.lineTo(19.71f, 24.92f);
        pathInstancePath2.cubicTo(18.81f, 25.43f, 17.88f, 25.91f, 16.95f, 26.36f);
        pathInstancePath2.lineTo(16.95f, 34.91f);
        pathInstancePath2.cubicTo(16.95f, 36.86f, 15.96f, 37.85f, 14.01f, 37.85f);
        pathInstancePath2.lineTo(11.52f, 37.85f);
        pathInstancePath2.lineTo(10.89f, 35.09f);
        pathInstancePath2.cubicTo(11.64f, 35.18f, 12.36f, 35.24f, 13.02f, 35.24f);
        pathInstancePath2.cubicTo(13.71f, 35.24f, 14.07f, 34.88f, 14.07f, 34.19f);
        pathInstancePath2.lineTo(14.07f, 27.65f);
        pathInstancePath2.cubicTo(12.99f, 28.07f, 11.88f, 28.49f, 10.8f, 28.88f);
        pathInstancePath2.lineTo(10.08f, 26.0f);
        pathInstancePath2.cubicTo(11.43f, 25.67f, 12.75f, 25.25f, 14.07f, 24.77f);
        pathInstancePath2.lineTo(14.07f, 18.41f);
        pathInstancePath2.lineTo(10.5f, 18.41f);
        pathInstancePath2.lineTo(10.5f, 15.68f);
        pathInstancePath2.lineTo(14.07f, 15.68f);
        pathInstancePath2.lineTo(14.07f, 10.49f);
        pathInstancePath2.lineTo(16.95f, 10.49f);
        pathInstancePath2.lineTo(16.95f, 15.68f);
        pathInstancePath2.lineTo(19.77f, 15.68f);
        pathInstancePath2.lineTo(19.77f, 18.41f);
        pathInstancePath2.lineTo(16.95f, 18.41f);
        pathInstancePath2.lineTo(16.95f, 23.51f);
        pathInstancePath2.cubicTo(17.88f, 23.03f, 18.81f, 22.55f, 19.71f, 22.01f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
