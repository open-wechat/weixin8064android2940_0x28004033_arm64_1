package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class product_media_play_btn_pressed extends c {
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
        canvas.saveLayerAlpha(null, 179, 31);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(87.28f, 0.0f);
        pathInstancePath.lineTo(92.51f, 0.0f);
        pathInstancePath.cubicTo(113.57f, 0.61f, 134.34f, 8.79f, 149.99f, 22.93f);
        pathInstancePath.cubicTo(168.12f, 38.95f, 179.11f, 62.56f, 180.0f, 86.72f);
        pathInstancePath.lineTo(180.0f, 92.68f);
        pathInstancePath.cubicTo(179.38f, 113.25f, 171.51f, 133.48f, 157.98f, 148.99f);
        pathInstancePath.cubicTo(141.79f, 167.8f, 117.59f, 179.28f, 92.78f, 180.0f);
        pathInstancePath.lineTo(87.53f, 180.0f);
        pathInstancePath.cubicTo(66.65f, 179.42f, 46.09f, 171.37f, 30.47f, 157.49f);
        pathInstancePath.cubicTo(12.08f, 141.44f, 0.89f, 117.65f, 0.0f, 93.27f);
        pathInstancePath.lineTo(0.0f, 87.28f);
        pathInstancePath.cubicTo(0.7f, 63.65f, 11.08f, 40.48f, 28.42f, 24.38f);
        pathInstancePath.cubicTo(44.21f, 9.43f, 65.56f, 0.68f, 87.28f, 0.0f);
        pathInstancePath.lineTo(87.28f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(78.54f, 6.79f);
        pathInstancePath.cubicTo(52.9f, 10.12f, 29.4f, 26.19f, 16.83f, 48.75f);
        pathInstancePath.cubicTo(5.72f, 68.22f, 3.03f, 92.22f, 9.41f, 113.7f);
        pathInstancePath.cubicTo(14.51f, 131.23f, 25.57f, 146.95f, 40.32f, 157.72f);
        pathInstancePath.cubicTo(54.3f, 168.06f, 71.59f, 173.82f, 88.98f, 173.98f);
        pathInstancePath.cubicTo(107.05f, 174.25f, 125.16f, 168.48f, 139.68f, 157.72f);
        pathInstancePath.cubicTo(153.56f, 147.57f, 164.19f, 133.06f, 169.63f, 116.75f);
        pathInstancePath.cubicTo(176.1f, 97.62f, 175.35f, 76.15f, 167.48f, 57.54f);
        pathInstancePath.cubicTo(160.07f, 39.76f, 146.32f, 24.72f, 129.28f, 15.75f);
        pathInstancePath.cubicTo(113.87f, 7.52f, 95.83f, 4.4f, 78.54f, 6.79f);
        pathInstancePath.lineTo(78.54f, 6.79f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(66.01f, 49.0f);
        pathInstancePath2.cubicTo(88.67f, 62.68f, 111.34f, 76.33f, 134.0f, 90.01f);
        pathInstancePath2.cubicTo(111.33f, 103.67f, 88.67f, 117.33f, 66.01f, 131.0f);
        pathInstancePath2.cubicTo(66.0f, 103.67f, 66.0f, 76.34f, 66.01f, 49.0f);
        pathInstancePath2.lineTo(66.01f, 49.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
