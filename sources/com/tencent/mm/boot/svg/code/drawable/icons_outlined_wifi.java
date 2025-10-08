package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_wifi extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(31.757359f, 49.75736f);
                pathInstancePath.cubicTo(32.843147f, 48.671574f, 34.343147f, 48.0f, 36.0f, 48.0f);
                pathInstancePath.cubicTo(37.656853f, 48.0f, 39.156853f, 48.671574f, 40.24264f, 49.75736f);
                pathInstancePath.lineTo(36.0f, 54.0f);
                pathInstancePath.lineTo(31.757359f, 49.75736f);
                pathInstancePath.close();
                pathInstancePath.moveTo(44.061016f, 45.938984f);
                pathInstancePath.cubicTo(41.998024f, 43.875988f, 39.14802f, 42.6f, 36.0f, 42.6f);
                pathInstancePath.cubicTo(32.85198f, 42.6f, 30.001976f, 43.875988f, 27.938982f, 45.938984f);
                pathInstancePath.lineTo(25.393398f, 43.3934f);
                pathInstancePath.cubicTo(28.107864f, 40.678932f, 31.857864f, 39.0f, 36.0f, 39.0f);
                pathInstancePath.cubicTo(40.142136f, 39.0f, 43.892136f, 40.678932f, 46.6066f, 43.3934f);
                pathInstancePath.lineTo(44.061016f, 45.938984f);
                pathInstancePath.close();
                pathInstancePath.moveTo(50.42498f, 39.57502f);
                pathInstancePath.cubicTo(46.733303f, 35.883347f, 41.633305f, 33.6f, 36.0f, 33.6f);
                pathInstancePath.cubicTo(30.366695f, 33.6f, 25.266695f, 35.883347f, 21.575022f, 39.57502f);
                pathInstancePath.lineTo(19.029438f, 37.029438f);
                pathInstancePath.cubicTo(23.372583f, 32.68629f, 29.372583f, 30.0f, 36.0f, 30.0f);
                pathInstancePath.cubicTo(42.62742f, 30.0f, 48.62742f, 32.68629f, 52.970562f, 37.029438f);
                pathInstancePath.lineTo(50.42498f, 39.57502f);
                pathInstancePath.close();
                pathInstancePath.moveTo(56.78894f, 33.21106f);
                pathInstancePath.cubicTo(51.468586f, 27.890707f, 44.118587f, 24.6f, 36.0f, 24.6f);
                pathInstancePath.cubicTo(27.881414f, 24.6f, 20.531414f, 27.890707f, 15.211061f, 33.21106f);
                pathInstancePath.lineTo(12.665476f, 30.665476f);
                pathInstancePath.cubicTo(18.637302f, 24.693651f, 26.887302f, 21.0f, 36.0f, 21.0f);
                pathInstancePath.cubicTo(45.112698f, 21.0f, 53.362698f, 24.693651f, 59.334522f, 30.665476f);
                pathInstancePath.lineTo(56.78894f, 33.21106f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
