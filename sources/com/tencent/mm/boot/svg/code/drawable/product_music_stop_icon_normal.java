package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class product_music_stop_icon_normal extends c {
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
        pathInstancePath.moveTo(34.0f, 0.0f);
        pathInstancePath.lineTo(37.77f, 0.0f);
        pathInstancePath.cubicTo(46.83f, 0.56f, 55.72f, 4.44f, 61.96f, 11.09f);
        pathInstancePath.cubicTo(67.89f, 17.18f, 71.41f, 25.42f, 72.0f, 33.88f);
        pathInstancePath.lineTo(72.0f, 37.76f);
        pathInstancePath.cubicTo(71.52f, 46.61f, 67.74f, 55.23f, 61.42f, 61.47f);
        pathInstancePath.cubicTo(55.3f, 67.71f, 46.82f, 71.34f, 38.15f, 72.0f);
        pathInstancePath.lineTo(34.35f, 72.0f);
        pathInstancePath.cubicTo(25.49f, 71.52f, 16.81f, 67.81f, 10.58f, 61.46f);
        pathInstancePath.cubicTo(4.3f, 55.27f, 0.55f, 46.73f, 0.0f, 37.95f);
        pathInstancePath.lineTo(0.0f, 34.45f);
        pathInstancePath.cubicTo(0.43f, 24.82f, 4.87f, 15.48f, 12.1f, 9.1f);
        pathInstancePath.cubicTo(18.08f, 3.66f, 25.97f, 0.6f, 34.0f, 0.0f);
        pathInstancePath.lineTo(34.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.41f, 3.66f);
        pathInstancePath.cubicTo(18.26f, 5.87f, 8.62f, 14.23f, 4.9f, 24.97f);
        pathInstancePath.cubicTo(0.62f, 36.67f, 3.76f, 50.63f, 12.68f, 59.33f);
        pathInstancePath.cubicTo(22.99f, 69.98f, 40.66f, 72.12f, 53.18f, 64.16f);
        pathInstancePath.cubicTo(66.79f, 56.23f, 72.81f, 37.9f, 66.52f, 23.45f);
        pathInstancePath.cubicTo(60.91f, 9.13f, 44.44f, 0.29f, 29.41f, 3.66f);
        pathInstancePath.lineTo(29.41f, 3.66f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(48.0f, 24.0f);
        pathInstancePath2.lineTo(48.0f, 48.0f);
        pathInstancePath2.lineTo(24.0f, 48.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
