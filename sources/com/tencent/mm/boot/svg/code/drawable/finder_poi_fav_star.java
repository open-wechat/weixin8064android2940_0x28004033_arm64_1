package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_poi_fav_star extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(35.9998f, 50.4159f);
        pathInstancePath.lineTo(49.4201f, 57.4713f);
        pathInstancePath.lineTo(46.857f, 42.5276f);
        pathInstancePath.lineTo(57.7143f, 31.9444f);
        pathInstancePath.lineTo(42.7099f, 29.7641f);
        pathInstancePath.lineTo(35.9998f, 16.1678f);
        pathInstancePath.lineTo(29.2896f, 29.7641f);
        pathInstancePath.lineTo(14.2852f, 31.9444f);
        pathInstancePath.lineTo(25.1425f, 42.5276f);
        pathInstancePath.lineTo(22.5794f, 57.4713f);
        pathInstancePath.lineTo(35.9998f, 50.4159f);
        pathInstancePath.close();
        pathInstancePath.moveTo(26.3013f, 25.6511f);
        pathInstancePath.lineTo(33.3095f, 11.4508f);
        pathInstancePath.cubicTo(34.0428f, 9.96504f, 35.8417f, 9.35503f, 37.3274f, 10.0883f);
        pathInstancePath.cubicTo(37.9191f, 10.3803f, 38.398f, 10.8592f, 38.69f, 11.4508f);
        pathInstancePath.lineTo(45.6982f, 25.6511f);
        pathInstancePath.lineTo(61.3691f, 27.9282f);
        pathInstancePath.cubicTo(63.0088f, 28.1664f, 64.1448f, 29.6888f, 63.9066f, 31.3284f);
        pathInstancePath.cubicTo(63.8117f, 31.9813f, 63.5042f, 32.5847f, 63.0318f, 33.0453f);
        pathInstancePath.lineTo(51.6922f, 44.0986f);
        pathInstancePath.lineTo(54.3691f, 59.7062f);
        pathInstancePath.cubicTo(54.6492f, 61.3392f, 53.5524f, 62.8901f, 51.9194f, 63.1702f);
        pathInstancePath.cubicTo(51.2691f, 63.2817f, 50.6002f, 63.1758f, 50.0162f, 62.8688f);
        pathInstancePath.lineTo(35.9998f, 55.4998f);
        pathInstancePath.lineTo(21.9833f, 62.8688f);
        pathInstancePath.cubicTo(20.5167f, 63.6398f, 18.7028f, 63.0759f, 17.9318f, 61.6094f);
        pathInstancePath.cubicTo(17.6248f, 61.0254f, 17.5189f, 60.3565f, 17.6304f, 59.7062f);
        pathInstancePath.lineTo(20.3073f, 44.0986f);
        pathInstancePath.lineTo(8.96773f, 33.0453f);
        pathInstancePath.cubicTo(7.78128f, 31.8888f, 7.75701f, 29.9894f, 8.91351f, 28.803f);
        pathInstancePath.cubicTo(9.37404f, 28.3305f, 9.97746f, 28.0231f, 10.6304f, 27.9282f);
        pathInstancePath.lineTo(26.3013f, 25.6511f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
