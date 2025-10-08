package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_lock extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.5f, 27.0f);
                pathInstancePath.lineTo(22.5f, 19.5f);
                pathInstancePath.cubicTo(22.5f, 12.044156f, 28.544155f, 6.0f, 36.0f, 6.0f);
                pathInstancePath.cubicTo(43.455845f, 6.0f, 49.5f, 12.044156f, 49.5f, 19.5f);
                pathInstancePath.lineTo(49.5f, 27.0f);
                pathInstancePath.lineTo(56.997383f, 27.0f);
                pathInstancePath.cubicTo(58.65568f, 27.0f, 60.0f, 28.342468f, 60.0f, 29.995506f);
                pathInstancePath.lineTo(60.0f, 63.004494f);
                pathInstancePath.cubicTo(60.0f, 64.65887f, 58.666107f, 66.0f, 56.997383f, 66.0f);
                pathInstancePath.lineTo(15.002615f, 66.0f);
                pathInstancePath.cubicTo(13.3443165f, 66.0f, 12.0f, 64.65753f, 12.0f, 63.004494f);
                pathInstancePath.lineTo(12.0f, 29.995506f);
                pathInstancePath.cubicTo(12.0f, 28.341135f, 13.333893f, 27.0f, 15.002615f, 27.0f);
                pathInstancePath.lineTo(22.5f, 27.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(27.0f, 27.0f);
                pathInstancePath.lineTo(45.0f, 27.0f);
                pathInstancePath.lineTo(45.0f, 19.5f);
                pathInstancePath.cubicTo(45.0f, 14.529437f, 40.970562f, 10.5f, 36.0f, 10.5f);
                pathInstancePath.cubicTo(31.029438f, 10.5f, 27.0f, 14.529437f, 27.0f, 19.5f);
                pathInstancePath.lineTo(27.0f, 27.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(34.2f, 47.62556f);
                pathInstancePath.lineTo(34.2f, 54.0f);
                pathInstancePath.lineTo(37.8f, 54.0f);
                pathInstancePath.lineTo(37.8f, 47.62556f);
                pathInstancePath.cubicTo(39.389313f, 46.93116f, 40.5f, 45.345287f, 40.5f, 43.5f);
                pathInstancePath.cubicTo(40.5f, 41.014717f, 38.485283f, 39.0f, 36.0f, 39.0f);
                pathInstancePath.cubicTo(33.514717f, 39.0f, 31.5f, 41.014717f, 31.5f, 43.5f);
                pathInstancePath.cubicTo(31.5f, 45.345287f, 32.610683f, 46.93116f, 34.2f, 47.62556f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
