package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_previous extends c {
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
        pathInstancePath.moveTo(31.757359f, 27.0f);
        pathInstancePath.lineTo(37.24264f, 32.485283f);
        pathInstancePath.lineTo(33.0f, 36.72792f);
        pathInstancePath.lineTo(24.514719f, 28.242641f);
        pathInstancePath.lineTo(22.393398f, 26.12132f);
        pathInstancePath.cubicTo(21.221825f, 24.949747f, 21.221825f, 23.050253f, 22.393398f, 21.87868f);
        pathInstancePath.lineTo(33.0f, 11.272078f);
        pathInstancePath.lineTo(37.24264f, 15.514719f);
        pathInstancePath.lineTo(31.757359f, 21.0f);
        pathInstancePath.lineTo(45.0f, 21.0f);
        pathInstancePath.cubicTo(54.941124f, 21.0f, 63.0f, 29.058874f, 63.0f, 39.0f);
        pathInstancePath.cubicTo(63.0f, 48.941124f, 54.941124f, 57.0f, 45.0f, 57.0f);
        pathInstancePath.lineTo(12.0f, 57.0f);
        pathInstancePath.lineTo(12.0f, 51.0f);
        pathInstancePath.lineTo(45.0f, 51.0f);
        pathInstancePath.cubicTo(51.62742f, 51.0f, 57.0f, 45.62742f, 57.0f, 39.0f);
        pathInstancePath.cubicTo(57.0f, 32.37258f, 51.62742f, 27.0f, 45.0f, 27.0f);
        pathInstancePath.lineTo(31.757359f, 27.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
