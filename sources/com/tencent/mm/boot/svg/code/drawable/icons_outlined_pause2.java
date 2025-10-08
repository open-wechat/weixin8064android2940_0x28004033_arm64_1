package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pause2 extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(36.0f, 0.0f);
        pathInstancePath.cubicTo(55.882812f, 0.0f, 72.0f, 16.117188f, 72.0f, 36.0f);
        pathInstancePath.cubicTo(72.0f, 55.882812f, 55.882812f, 72.0f, 36.0f, 72.0f);
        pathInstancePath.cubicTo(16.117188f, 72.0f, 0.0f, 55.882812f, 0.0f, 36.0f);
        pathInstancePath.cubicTo(0.0f, 16.117188f, 16.117188f, 0.0f, 36.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 2.160156f);
        pathInstancePath.cubicTo(17.3125f, 2.160156f, 2.160156f, 17.3125f, 2.160156f, 36.0f);
        pathInstancePath.cubicTo(2.160156f, 54.6875f, 17.3125f, 69.83984f, 36.0f, 69.83984f);
        pathInstancePath.cubicTo(54.6875f, 69.83984f, 69.83984f, 54.6875f, 69.83984f, 36.0f);
        pathInstancePath.cubicTo(69.83984f, 17.3125f, 54.6875f, 2.160156f, 36.0f, 2.160156f);
        pathInstancePath.close();
        pathInstancePath.moveTo(30.601562f, 23.398438f);
        pathInstancePath.cubicTo(31.59375f, 23.398438f, 32.398438f, 24.152344f, 32.398438f, 25.078125f);
        pathInstancePath.lineTo(32.398438f, 46.921875f);
        pathInstancePath.cubicTo(32.398438f, 47.847656f, 31.59375f, 48.601562f, 30.601562f, 48.601562f);
        pathInstancePath.lineTo(27.0f, 48.601562f);
        pathInstancePath.cubicTo(26.007812f, 48.601562f, 25.199219f, 47.847656f, 25.199219f, 46.921875f);
        pathInstancePath.lineTo(25.199219f, 25.078125f);
        pathInstancePath.cubicTo(25.199219f, 24.152344f, 26.007812f, 23.398438f, 27.0f, 23.398438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.0f, 23.398438f);
        pathInstancePath.cubicTo(45.992188f, 23.398438f, 46.80078f, 24.152344f, 46.80078f, 25.078125f);
        pathInstancePath.lineTo(46.80078f, 46.921875f);
        pathInstancePath.cubicTo(46.80078f, 47.847656f, 45.992188f, 48.601562f, 45.0f, 48.601562f);
        pathInstancePath.lineTo(41.398438f, 48.601562f);
        pathInstancePath.cubicTo(40.40625f, 48.601562f, 39.601562f, 47.847656f, 39.601562f, 46.921875f);
        pathInstancePath.lineTo(39.601562f, 25.078125f);
        pathInstancePath.cubicTo(39.601562f, 24.152344f, 40.40625f, 23.398438f, 41.398438f, 23.398438f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.0f, 23.398438f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
