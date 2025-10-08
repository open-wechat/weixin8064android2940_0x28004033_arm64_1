package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_camera extends c {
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
        pathInstancePath.moveTo(43.073338f, 15.6f);
        pathInstancePath.lineTo(28.926662f, 15.6f);
        pathInstancePath.lineTo(22.926662f, 24.6f);
        pathInstancePath.lineTo(9.6f, 24.6f);
        pathInstancePath.lineTo(9.6f, 56.4f);
        pathInstancePath.lineTo(62.4f, 56.4f);
        pathInstancePath.lineTo(62.4f, 24.6f);
        pathInstancePath.lineTo(49.073338f, 24.6f);
        pathInstancePath.lineTo(43.073338f, 15.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(44.197224f, 12.0f);
        pathInstancePath.cubicTo(44.698753f, 12.0f, 45.167103f, 12.250651f, 45.4453f, 12.66795f);
        pathInstancePath.lineTo(51.0f, 21.0f);
        pathInstancePath.lineTo(63.0f, 21.0f);
        pathInstancePath.cubicTo(64.65685f, 21.0f, 66.0f, 22.343145f, 66.0f, 24.0f);
        pathInstancePath.lineTo(66.0f, 57.0f);
        pathInstancePath.cubicTo(66.0f, 58.656853f, 64.65685f, 60.0f, 63.0f, 60.0f);
        pathInstancePath.lineTo(9.0f, 60.0f);
        pathInstancePath.cubicTo(7.343146f, 60.0f, 6.0f, 58.656853f, 6.0f, 57.0f);
        pathInstancePath.lineTo(6.0f, 24.0f);
        pathInstancePath.cubicTo(6.0f, 22.343145f, 7.343146f, 21.0f, 9.0f, 21.0f);
        pathInstancePath.lineTo(21.0f, 21.0f);
        pathInstancePath.lineTo(26.5547f, 12.66795f);
        pathInstancePath.cubicTo(26.8329f, 12.250651f, 27.301247f, 12.0f, 27.802776f, 12.0f);
        pathInstancePath.lineTo(44.197224f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 47.4f);
        pathInstancePath.cubicTo(40.63919f, 47.4f, 44.4f, 43.63919f, 44.4f, 39.0f);
        pathInstancePath.cubicTo(44.4f, 34.36081f, 40.63919f, 30.6f, 36.0f, 30.6f);
        pathInstancePath.cubicTo(31.360807f, 30.6f, 27.6f, 34.36081f, 27.6f, 39.0f);
        pathInstancePath.cubicTo(27.6f, 43.63919f, 31.360807f, 47.4f, 36.0f, 47.4f);
        pathInstancePath.close();
        pathInstancePath.moveTo(36.0f, 51.0f);
        pathInstancePath.cubicTo(29.372583f, 51.0f, 24.0f, 45.62742f, 24.0f, 39.0f);
        pathInstancePath.cubicTo(24.0f, 32.37258f, 29.372583f, 27.0f, 36.0f, 27.0f);
        pathInstancePath.cubicTo(42.62742f, 27.0f, 48.0f, 32.37258f, 48.0f, 39.0f);
        pathInstancePath.cubicTo(48.0f, 45.62742f, 42.62742f, 51.0f, 36.0f, 51.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
