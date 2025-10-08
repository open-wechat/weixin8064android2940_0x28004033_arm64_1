package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class product_media_play_btn_normal extends c {
    private final int width = 180;
    private final int height = 180;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 180;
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
        pathInstancePath.moveTo(87.2f, 0.0f);
        pathInstancePath.lineTo(92.22f, 0.0f);
        pathInstancePath.cubicTo(113.42f, 0.53f, 134.32f, 8.75f, 150.06f, 22.99f);
        pathInstancePath.cubicTo(168.44f, 39.28f, 179.52f, 63.39f, 180.0f, 87.94f);
        pathInstancePath.lineTo(180.0f, 92.07f);
        pathInstancePath.cubicTo(179.55f, 113.06f, 171.47f, 133.75f, 157.55f, 149.48f);
        pathInstancePath.cubicTo(141.39f, 167.99f, 117.4f, 179.26f, 92.84f, 180.0f);
        pathInstancePath.lineTo(87.55f, 180.0f);
        pathInstancePath.cubicTo(65.97f, 179.42f, 44.72f, 170.82f, 28.92f, 156.09f);
        pathInstancePath.cubicTo(11.34f, 140.02f, 0.77f, 116.72f, 0.0f, 92.92f);
        pathInstancePath.lineTo(0.0f, 87.36f);
        pathInstancePath.cubicTo(0.68f, 63.01f, 11.7f, 39.15f, 29.95f, 22.98f);
        pathInstancePath.cubicTo(45.54f, 8.88f, 66.21f, 0.69f, 87.2f, 0.0f);
        pathInstancePath.lineTo(87.2f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(78.51f, 6.8f);
        pathInstancePath.cubicTo(52.12f, 10.22f, 28.04f, 27.17f, 15.74f, 50.74f);
        pathInstancePath.cubicTo(5.37f, 70.12f, 3.19f, 93.65f, 9.69f, 114.64f);
        pathInstancePath.cubicTo(14.98f, 132.03f, 26.14f, 147.55f, 40.91f, 158.15f);
        pathInstancePath.cubicTo(55.33f, 168.63f, 73.18f, 174.25f, 91.01f, 173.98f);
        pathInstancePath.cubicTo(108.18f, 173.82f, 125.27f, 168.21f, 139.16f, 158.1f);
        pathInstancePath.cubicTo(153.28f, 147.95f, 164.1f, 133.29f, 169.62f, 116.8f);
        pathInstancePath.cubicTo(176.01f, 97.92f, 175.37f, 76.76f, 167.8f, 58.32f);
        pathInstancePath.cubicTo(160.56f, 40.44f, 146.93f, 25.24f, 129.94f, 16.11f);
        pathInstancePath.cubicTo(114.38f, 7.61f, 96.07f, 4.36f, 78.51f, 6.8f);
        pathInstancePath.lineTo(78.51f, 6.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(66.0f, 49.0f);
        pathInstancePath2.cubicTo(88.66f, 62.67f, 111.34f, 76.33f, 134.0f, 90.01f);
        pathInstancePath2.cubicTo(111.33f, 103.67f, 88.66f, 117.33f, 66.0f, 131.01f);
        pathInstancePath2.lineTo(66.0f, 49.0f);
        pathInstancePath2.lineTo(66.0f, 49.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
