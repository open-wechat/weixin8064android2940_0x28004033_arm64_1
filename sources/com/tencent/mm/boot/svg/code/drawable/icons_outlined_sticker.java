package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_sticker extends c {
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
            pathInstancePath.moveTo(18.0f, 37.5f);
            pathInstancePath.lineTo(54.0f, 37.5f);
            pathInstancePath.cubicTo(54.0f, 47.441124f, 45.941124f, 55.5f, 36.0f, 55.5f);
            pathInstancePath.cubicTo(26.058874f, 55.5f, 18.0f, 47.441124f, 18.0f, 37.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(36.0f, 51.9f);
            pathInstancePath.cubicTo(42.709824f, 51.9f, 48.347782f, 47.310818f, 49.94634f, 41.1f);
            pathInstancePath.lineTo(22.053663f, 41.1f);
            pathInstancePath.cubicTo(23.652218f, 47.310818f, 29.290178f, 51.9f, 36.0f, 51.9f);
            pathInstancePath.close();
            pathInstancePath.moveTo(25.5f, 31.5f);
            pathInstancePath.cubicTo(23.014719f, 31.5f, 21.0f, 29.485281f, 21.0f, 27.0f);
            pathInstancePath.cubicTo(21.0f, 24.514719f, 23.014719f, 22.5f, 25.5f, 22.5f);
            pathInstancePath.cubicTo(27.985281f, 22.5f, 30.0f, 24.514719f, 30.0f, 27.0f);
            pathInstancePath.cubicTo(30.0f, 29.485281f, 27.985281f, 31.5f, 25.5f, 31.5f);
            pathInstancePath.close();
            pathInstancePath.moveTo(46.5f, 31.5f);
            pathInstancePath.cubicTo(44.014717f, 31.5f, 42.0f, 29.485281f, 42.0f, 27.0f);
            pathInstancePath.cubicTo(42.0f, 24.514719f, 44.014717f, 22.5f, 46.5f, 22.5f);
            pathInstancePath.cubicTo(48.985283f, 22.5f, 51.0f, 24.514719f, 51.0f, 27.0f);
            pathInstancePath.cubicTo(51.0f, 29.485281f, 48.985283f, 31.5f, 46.5f, 31.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
