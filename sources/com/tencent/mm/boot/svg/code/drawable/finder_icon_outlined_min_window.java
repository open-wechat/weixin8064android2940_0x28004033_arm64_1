package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icon_outlined_min_window extends c {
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
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(28.59801f, 40.41f);
        pathInstancePath.cubicTo(30.254864f, 40.41f, 31.59801f, 41.753147f, 31.59801f, 43.41f);
        pathInstancePath.lineTo(31.59801f, 57.66f);
        pathInstancePath.lineTo(27.09801f, 57.66f);
        pathInstancePath.lineTo(27.09801f, 48.091515f);
        pathInstancePath.lineTo(12.72f, 62.464516f);
        pathInstancePath.lineTo(9.54f, 59.284515f);
        pathInstancePath.lineTo(23.912008f, 44.911514f);
        pathInstancePath.lineTo(14.348009f, 44.91f);
        pathInstancePath.lineTo(14.348009f, 40.41f);
        pathInstancePath.lineTo(28.59801f, 40.41f);
        pathInstancePath.close();
        pathInstancePath.moveTo(59.28801f, 9.530009f);
        pathInstancePath.lineTo(62.46801f, 12.71001f);
        pathInstancePath.lineTo(48.096f, 27.08301f);
        pathInstancePath.lineTo(57.66f, 27.084524f);
        pathInstancePath.lineTo(57.66f, 31.584524f);
        pathInstancePath.lineTo(43.41f, 31.584524f);
        pathInstancePath.cubicTo(41.753147f, 31.584524f, 40.41f, 30.241379f, 40.41f, 28.584524f);
        pathInstancePath.lineTo(40.41f, 14.334524f);
        pathInstancePath.lineTo(44.91f, 14.334524f);
        pathInstancePath.lineTo(44.91f, 23.90301f);
        pathInstancePath.lineTo(59.28801f, 9.530009f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
