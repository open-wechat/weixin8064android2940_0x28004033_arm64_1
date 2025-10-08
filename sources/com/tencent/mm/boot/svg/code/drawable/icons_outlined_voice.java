package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_voice extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 == 2) {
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
            pathInstancePath.moveTo(36.0f, 66.0f);
            pathInstancePath.cubicTo(19.431458f, 66.0f, 6.0f, 52.568542f, 6.0f, 36.0f);
            pathInstancePath.cubicTo(6.0f, 19.431458f, 19.431458f, 6.0f, 36.0f, 6.0f);
            pathInstancePath.cubicTo(52.568542f, 6.0f, 66.0f, 19.431458f, 66.0f, 36.0f);
            pathInstancePath.cubicTo(66.0f, 52.568542f, 52.568542f, 66.0f, 36.0f, 66.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 62.4f);
            pathInstancePath.cubicTo(50.58032f, 62.4f, 62.4f, 50.58032f, 62.4f, 36.0f);
            pathInstancePath.cubicTo(62.4f, 21.419683f, 50.58032f, 9.6f, 36.0f, 9.6f);
            pathInstancePath.cubicTo(21.419683f, 9.6f, 9.6f, 21.419683f, 9.6f, 36.0f);
            pathInstancePath.cubicTo(9.6f, 50.58032f, 21.419683f, 62.4f, 36.0f, 62.4f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.92498f, 50.42498f);
            pathInstancePath.cubicTo(40.728367f, 46.62159f, 42.9f, 41.48727f, 42.9f, 36.0f);
            pathInstancePath.cubicTo(42.9f, 30.51273f, 40.728367f, 25.378408f, 36.92498f, 21.575022f);
            pathInstancePath.lineTo(39.470562f, 19.029438f);
            pathInstancePath.cubicTo(43.81371f, 23.372583f, 46.5f, 29.372583f, 46.5f, 36.0f);
            pathInstancePath.cubicTo(46.5f, 42.62742f, 43.81371f, 48.62742f, 39.470562f, 52.970562f);
            pathInstancePath.lineTo(36.92498f, 50.42498f);
            pathInstancePath.close();
            pathInstancePath.moveTo(30.985281f, 44.485283f);
            pathInstancePath.cubicTo(33.22353f, 42.247032f, 34.5f, 39.22912f, 34.5f, 36.0f);
            pathInstancePath.cubicTo(34.5f, 32.77088f, 33.22353f, 29.752968f, 30.985281f, 27.514719f);
            pathInstancePath.lineTo(33.530865f, 24.969133f);
            pathInstancePath.cubicTo(36.353912f, 27.79218f, 38.1f, 31.692179f, 38.1f, 36.0f);
            pathInstancePath.cubicTo(38.1f, 40.30782f, 36.353912f, 44.20782f, 33.530865f, 47.030865f);
            pathInstancePath.lineTo(30.985281f, 44.485283f);
            pathInstancePath.close();
            pathInstancePath.moveTo(27.59117f, 41.091167f);
            pathInstancePath.lineTo(22.5f, 36.0f);
            pathInstancePath.lineTo(27.59117f, 30.90883f);
            pathInstancePath.cubicTo(28.894112f, 32.211777f, 29.7f, 34.011776f, 29.7f, 36.0f);
            pathInstancePath.cubicTo(29.7f, 37.988224f, 28.894112f, 39.788223f, 27.59117f, 41.091167f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
