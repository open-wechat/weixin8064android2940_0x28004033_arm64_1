package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pause_circle extends c {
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
        pathInstancePath.moveTo(65.9999f, 36.001f);
        pathInstancePath.cubicTo(65.9999f, 52.5695f, 52.5684f, 66.001f, 35.9999f, 66.001f);
        pathInstancePath.cubicTo(19.4313f, 66.001f, 5.99988f, 52.5695f, 5.99988f, 36.001f);
        pathInstancePath.cubicTo(5.99988f, 19.4324f, 19.4313f, 6.00098f, 35.9999f, 6.00098f);
        pathInstancePath.cubicTo(52.5684f, 6.00098f, 65.9999f, 19.4324f, 65.9999f, 36.001f);
        pathInstancePath.close();
        pathInstancePath.moveTo(27.3f, 23.4004f);
        pathInstancePath.lineTo(29.7f, 23.4004f);
        pathInstancePath.cubicTo(30.8597f, 23.4004f, 31.8f, 24.3406f, 31.8f, 25.5004f);
        pathInstancePath.lineTo(31.8f, 46.5004f);
        pathInstancePath.cubicTo(31.8f, 47.6602f, 30.8598f, 48.6004f, 29.7f, 48.6004f);
        pathInstancePath.lineTo(27.3f, 48.6004f);
        pathInstancePath.cubicTo(26.1402f, 48.6004f, 25.2f, 47.6602f, 25.2f, 46.5004f);
        pathInstancePath.lineTo(25.2f, 25.5004f);
        pathInstancePath.cubicTo(25.2f, 24.3406f, 26.1402f, 23.4004f, 27.3f, 23.4004f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.7f, 23.4004f);
        pathInstancePath.lineTo(42.3f, 23.4004f);
        pathInstancePath.cubicTo(41.1402f, 23.4004f, 40.2f, 24.3406f, 40.2f, 25.5004f);
        pathInstancePath.lineTo(40.2f, 46.5004f);
        pathInstancePath.cubicTo(40.2f, 47.6602f, 41.1402f, 48.6004f, 42.3f, 48.6004f);
        pathInstancePath.lineTo(44.7f, 48.6004f);
        pathInstancePath.cubicTo(45.8598f, 48.6004f, 46.8f, 47.6602f, 46.8f, 46.5004f);
        pathInstancePath.lineTo(46.8f, 25.5004f);
        pathInstancePath.cubicTo(46.8f, 24.3406f, 45.8598f, 23.4004f, 44.7f, 23.4004f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
