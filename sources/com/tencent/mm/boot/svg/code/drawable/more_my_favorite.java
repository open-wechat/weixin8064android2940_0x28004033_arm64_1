package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class more_my_favorite extends c {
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
        paintInstancePaint3.setColor(-14513167);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(37.8f, 62.89739f);
        pathInstancePath.lineTo(58.59719f, 50.765697f);
        pathInstancePath.cubicTo(58.920998f, 50.57681f, 59.4f, 49.743988f, 59.4f, 49.37328f);
        pathInstancePath.lineTo(59.4f, 23.856966f);
        pathInstancePath.cubicTo(59.4f, 23.493624f, 58.91633f, 22.650715f, 58.59719f, 22.464552f);
        pathInstancePath.lineTo(36.774937f, 9.734903f);
        pathInstancePath.cubicTo(36.466652f, 9.555071f, 35.53348f, 9.554993f, 35.225063f, 9.734903f);
        pathInstancePath.lineTo(13.402809f, 22.464552f);
        pathInstancePath.cubicTo(13.079003f, 22.653439f, 12.6f, 23.48626f, 12.6f, 23.856966f);
        pathInstancePath.lineTo(12.6f, 49.37328f);
        pathInstancePath.cubicTo(12.6f, 49.73662f, 13.083672f, 50.579533f, 13.402809f, 50.765697f);
        pathInstancePath.lineTo(34.2f, 62.89739f);
        pathInstancePath.lineTo(34.2f, 36.615124f);
        pathInstancePath.lineTo(34.5f, 36.315125f);
        pathInstancePath.lineTo(37.5f, 36.315125f);
        pathInstancePath.lineTo(37.8f, 36.615124f);
        pathInstancePath.lineTo(37.8f, 62.89739f);
        pathInstancePath.close();
        pathInstancePath.moveTo(33.411125f, 6.6252995f);
        pathInstancePath.cubicTo(34.840923f, 5.791252f, 37.160156f, 5.791881f, 38.588875f, 6.6252995f);
        pathInstancePath.lineTo(60.411125f, 19.354948f);
        pathInstancePath.cubicTo(61.840923f, 20.188995f, 63.0f, 22.21864f, 63.0f, 23.856966f);
        pathInstancePath.lineTo(63.0f, 49.37328f);
        pathInstancePath.cubicTo(63.0f, 51.02563f, 61.839844f, 53.04188f, 60.411125f, 53.8753f);
        pathInstancePath.lineTo(38.588875f, 66.60495f);
        pathInstancePath.cubicTo(37.159077f, 67.438995f, 34.839844f, 67.43836f, 33.411125f, 66.60495f);
        pathInstancePath.lineTo(11.588874f, 53.8753f);
        pathInstancePath.cubicTo(10.159078f, 53.041252f, 9.0f, 51.01161f, 9.0f, 49.37328f);
        pathInstancePath.lineTo(9.0f, 23.856966f);
        pathInstancePath.cubicTo(9.0f, 22.204617f, 10.160156f, 20.188366f, 11.588874f, 19.354948f);
        pathInstancePath.lineTo(33.411125f, 6.6252995f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.009808f, 35.466084f);
        pathInstancePath.lineTo(35.509808f, 38.064163f);
        pathInstancePath.lineTo(35.1f, 38.17397f);
        pathInstancePath.lineTo(10.418276f, 23.92397f);
        pathInstancePath.lineTo(10.308469f, 23.514162f);
        pathInstancePath.lineTo(11.808469f, 20.916086f);
        pathInstancePath.lineTo(12.218276f, 20.806278f);
        pathInstancePath.lineTo(36.9f, 35.05628f);
        pathInstancePath.lineTo(37.009808f, 35.466084f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.490192f, 38.064163f);
        pathInstancePath.lineTo(34.990192f, 35.466084f);
        pathInstancePath.lineTo(35.1f, 35.05628f);
        pathInstancePath.lineTo(59.781723f, 20.806278f);
        pathInstancePath.lineTo(60.191532f, 20.916086f);
        pathInstancePath.lineTo(61.691532f, 23.514162f);
        pathInstancePath.lineTo(61.581722f, 23.92397f);
        pathInstancePath.lineTo(36.9f, 38.17397f);
        pathInstancePath.lineTo(36.490192f, 38.064163f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-568490);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(63.0f, 18.918291f);
        pathInstancePath2.lineTo(63.0f, 69.882225f);
        pathInstancePath2.lineTo(34.2f, 69.882225f);
        pathInstancePath2.lineTo(36.00463f, 36.316406f);
        pathInstancePath2.lineTo(36.00463f, 34.52065f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-81363);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(9.0f, 23.12807f);
        pathInstancePath3.lineTo(34.217228f, 37.674953f);
        pathInstancePath3.lineTo(36.008614f, 36.302216f);
        pathInstancePath3.lineTo(37.8f, 37.674953f);
        pathInstancePath3.lineTo(37.8f, 69.882225f);
        pathInstancePath3.lineTo(9.0f, 69.882225f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
