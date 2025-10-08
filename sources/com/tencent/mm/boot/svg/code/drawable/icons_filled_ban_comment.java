package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_ban_comment extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(4.131603f, 6.2535715f);
                pathInstancePath.lineTo(16.825377f, 18.946735f);
                pathInstancePath.cubicTo(15.394642f, 19.61799f, 13.7498045f, 20.0f, 12.0f, 20.0f);
                pathInstancePath.cubicTo(10.8710165f, 20.0f, 9.78573f, 19.840973f, 8.773454f, 19.547836f);
                pathInstancePath.lineTo(8.773454f, 19.547836f);
                pathInstancePath.lineTo(5.790501f, 20.978193f);
                pathInstancePath.cubicTo(5.705353f, 21.019022f, 5.6103826f, 21.034904f, 5.516583f, 21.024002f);
                pathInstancePath.cubicTo(5.2422876f, 20.992117f, 5.0457745f, 20.74391f, 5.077659f, 20.469614f);
                pathInstancePath.lineTo(5.077659f, 20.469614f);
                pathInstancePath.lineTo(5.3797565f, 17.870733f);
                pathInstancePath.cubicTo(3.306998f, 16.313334f, 2.0f, 14.036405f, 2.0f, 11.5f);
                pathInstancePath.cubicTo(2.0f, 9.520164f, 2.7963367f, 7.6984215f, 4.131603f, 6.2535715f);
                pathInstancePath.close();
                pathInstancePath.moveTo(3.0606601f, 3.0606601f);
                pathInstancePath.lineTo(4.1213202f, 2.0f);
                pathInstancePath.lineTo(6.513101f, 4.3926344f);
                pathInstancePath.cubicTo(8.088355f, 3.5122216f, 9.9738035f, 3.0f, 12.0f, 3.0f);
                pathInstancePath.cubicTo(17.522848f, 3.0f, 22.0f, 6.8055797f, 22.0f, 11.5f);
                pathInstancePath.cubicTo(22.0f, 13.716352f, 21.002035f, 15.73458f, 19.367222f, 17.247734f);
                pathInstancePath.lineTo(21.091883f, 18.970562f);
                pathInstancePath.lineTo(20.031223f, 20.031223f);
                pathInstancePath.lineTo(3.0606601f, 3.0606601f);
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
