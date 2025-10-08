package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_original extends c {
    private final int width = 56;
    private final int height = 56;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 56;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(56.0f, 0.0f);
        pathInstancePath.lineTo(56.0f, 56.0f);
        pathInstancePath.lineTo(0.0f, 56.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(43.666668f, 34.333332f);
        pathInstancePath2.cubicTo(49.189514f, 34.333332f, 53.666668f, 38.810486f, 53.666668f, 44.333332f);
        pathInstancePath2.cubicTo(53.666668f, 49.856182f, 49.189514f, 54.333332f, 43.666668f, 54.333332f);
        pathInstancePath2.cubicTo(38.143818f, 54.333332f, 33.666668f, 49.856182f, 33.666668f, 44.333332f);
        pathInstancePath2.cubicTo(33.666668f, 38.810486f, 38.143818f, 34.333332f, 43.666668f, 34.333332f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(45.333332f, 5.0f);
        pathInstancePath2.cubicTo(45.84617f, 5.0f, 46.26884f, 5.38604f, 46.326607f, 5.883379f);
        pathInstancePath2.lineTo(46.333332f, 6.0f);
        pathInstancePath2.lineTo(46.3335f, 32.630726f);
        pathInstancePath2.cubicTo(45.47582f, 32.436096f, 44.583244f, 32.333332f, 43.666668f, 32.333332f);
        pathInstancePath2.cubicTo(37.03925f, 32.333332f, 31.666666f, 37.705917f, 31.666666f, 44.333332f);
        pathInstancePath2.cubicTo(31.666666f, 47.094948f, 32.599537f, 49.63868f, 34.167343f, 51.666595f);
        pathInstancePath2.lineTo(10.0f, 51.666668f);
        pathInstancePath2.cubicTo(9.4871645f, 51.666668f, 9.064493f, 51.28063f, 9.006728f, 50.783287f);
        pathInstancePath2.lineTo(9.0f, 50.666668f);
        pathInstancePath2.lineTo(9.0f, 6.0f);
        pathInstancePath2.cubicTo(9.0f, 5.487164f, 9.38604f, 5.0644927f, 9.883379f, 5.0067277f);
        pathInstancePath2.lineTo(10.0f, 5.0f);
        pathInstancePath2.lineTo(45.333332f, 5.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(48.08942f, 40.873333f);
        pathInstancePath2.lineTo(42.490105f, 46.47265f);
        pathInstancePath2.lineTo(39.724205f, 43.70675f);
        pathInstancePath2.lineTo(38.666668f, 44.764286f);
        pathInstancePath2.lineTo(41.785477f, 47.885353f);
        pathInstancePath2.lineTo(41.879665f, 47.968777f);
        pathInstancePath2.cubicTo(42.23921f, 48.24846f, 42.7458f, 48.248558f, 43.105377f, 47.96895f);
        pathInstancePath2.lineTo(43.19958f, 47.885754f);
        pathInstancePath2.lineTo(49.151947f, 41.93586f);
        pathInstancePath2.lineTo(48.08942f, 40.873333f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(25.333334f, 37.666668f);
        pathInstancePath2.lineTo(16.0f, 37.666668f);
        pathInstancePath2.lineTo(16.0f, 41.166668f);
        pathInstancePath2.lineTo(25.333334f, 41.166668f);
        pathInstancePath2.lineTo(25.333334f, 37.666668f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(25.333334f, 30.666666f);
        pathInstancePath2.lineTo(16.0f, 30.666666f);
        pathInstancePath2.lineTo(16.0f, 34.166668f);
        pathInstancePath2.lineTo(25.333334f, 34.166668f);
        pathInstancePath2.lineTo(25.333334f, 30.666666f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(33.5f, 23.666666f);
        pathInstancePath2.lineTo(16.0f, 23.666666f);
        pathInstancePath2.lineTo(16.0f, 27.166666f);
        pathInstancePath2.lineTo(33.5f, 27.166666f);
        pathInstancePath2.lineTo(33.5f, 23.666666f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.5f, 12.0f);
        pathInstancePath2.cubicTo(17.567003f, 12.0f, 16.0f, 13.567003f, 16.0f, 15.5f);
        pathInstancePath2.cubicTo(16.0f, 17.432997f, 17.567003f, 19.0f, 19.5f, 19.0f);
        pathInstancePath2.cubicTo(21.432997f, 19.0f, 23.0f, 17.432997f, 23.0f, 15.5f);
        pathInstancePath2.cubicTo(23.0f, 13.567003f, 21.432997f, 12.0f, 19.5f, 12.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
