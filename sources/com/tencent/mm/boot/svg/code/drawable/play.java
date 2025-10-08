package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class play extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(7.5f, 6.58473f);
                pathInstancePath.lineTo(7.5f, 17.4152f);
                pathInstancePath.lineTo(16.9767f, 12.0f);
                pathInstancePath.lineTo(7.5f, 6.58473f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.4806f, 11.1317f);
                pathInstancePath.lineTo(7.49614f, 4.8549f);
                pathInstancePath.cubicTo(7.34504f, 4.76856f, 7.17403f, 4.72314f, 7.0f, 4.72314f);
                pathInstancePath.cubicTo(6.44772f, 4.72314f, 6.0f, 5.17086f, 6.0f, 5.72314f);
                pathInstancePath.lineTo(6.0f, 18.2768f);
                pathInstancePath.cubicTo(6.0f, 18.4508f, 6.04542f, 18.6218f, 6.13176f, 18.7729f);
                pathInstancePath.cubicTo(6.40577f, 19.2524f, 7.01662f, 19.419f, 7.49614f, 19.145f);
                pathInstancePath.lineTo(18.4806f, 12.8682f);
                pathInstancePath.cubicTo(18.6356f, 12.7796f, 18.7641f, 12.6511f, 18.8527f, 12.4961f);
                pathInstancePath.cubicTo(19.1267f, 12.0166f, 18.9601f, 11.4057f, 18.4806f, 11.1317f);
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
