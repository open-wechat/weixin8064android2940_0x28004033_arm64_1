package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_tag extends c {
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
            pathInstancePath.moveTo(9.621321f, 42.62132f);
            pathInstancePath.cubicTo(8.449747f, 41.44975f, 8.449747f, 39.55025f, 9.621321f, 38.37868f);
            pathInstancePath.lineTo(38.12132f, 9.878679f);
            pathInstancePath.cubicTo(38.68393f, 9.316071f, 39.44699f, 9.0f, 40.24264f, 9.0f);
            pathInstancePath.lineTo(60.0f, 9.0f);
            pathInstancePath.cubicTo(61.656853f, 9.0f, 63.0f, 10.343145f, 63.0f, 12.0f);
            pathInstancePath.lineTo(63.0f, 31.757359f);
            pathInstancePath.cubicTo(63.0f, 32.55301f, 62.68393f, 33.31607f, 62.12132f, 33.87868f);
            pathInstancePath.lineTo(33.62132f, 62.37868f);
            pathInstancePath.cubicTo(32.44975f, 63.55025f, 30.550253f, 63.55025f, 29.37868f, 62.37868f);
            pathInstancePath.lineTo(9.621321f, 42.62132f);
            pathInstancePath.close();
            pathInstancePath.moveTo(59.4f, 31.508831f);
            pathInstancePath.lineTo(59.4f, 12.6f);
            pathInstancePath.lineTo(40.49117f, 12.6f);
            pathInstancePath.lineTo(12.591168f, 40.5f);
            pathInstancePath.lineTo(31.5f, 59.408833f);
            pathInstancePath.lineTo(59.4f, 31.508831f);
            pathInstancePath.close();
            pathInstancePath.moveTo(48.0f, 28.5f);
            pathInstancePath.cubicTo(45.514717f, 28.5f, 43.5f, 26.485281f, 43.5f, 24.0f);
            pathInstancePath.cubicTo(43.5f, 21.514719f, 45.514717f, 19.5f, 48.0f, 19.5f);
            pathInstancePath.cubicTo(50.485283f, 19.5f, 52.5f, 21.514719f, 52.5f, 24.0f);
            pathInstancePath.cubicTo(52.5f, 26.485281f, 50.485283f, 28.5f, 48.0f, 28.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
