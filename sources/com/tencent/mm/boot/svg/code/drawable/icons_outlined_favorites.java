package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_favorites extends c {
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
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(57.7577f, 21.974848f);
        pathInstancePath.lineTo(36.774937f, 9.734903f);
        pathInstancePath.cubicTo(36.466652f, 9.555071f, 35.53348f, 9.554993f, 35.225063f, 9.734903f);
        pathInstancePath.lineTo(14.2423f, 21.974848f);
        pathInstancePath.lineTo(36.0f, 34.536663f);
        pathInstancePath.lineTo(57.7577f, 21.974848f);
        pathInstancePath.close();
        pathInstancePath.moveTo(59.4f, 25.183588f);
        pathInstancePath.lineTo(37.8f, 37.654354f);
        pathInstancePath.lineTo(37.8f, 62.89739f);
        pathInstancePath.lineTo(58.59719f, 50.765697f);
        pathInstancePath.cubicTo(58.920998f, 50.57681f, 59.4f, 49.743988f, 59.4f, 49.37328f);
        pathInstancePath.lineTo(59.4f, 25.183588f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.6f, 25.183588f);
        pathInstancePath.lineTo(12.6f, 49.37328f);
        pathInstancePath.cubicTo(12.6f, 49.73662f, 13.083672f, 50.579533f, 13.402809f, 50.765697f);
        pathInstancePath.lineTo(34.2f, 62.89739f);
        pathInstancePath.lineTo(34.2f, 37.654354f);
        pathInstancePath.lineTo(12.6f, 25.183588f);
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
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
