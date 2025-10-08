package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pay_safe extends c {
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
        pathInstancePath.moveTo(36.0f, 7.5f);
        pathInstancePath.lineTo(60.0f, 16.5f);
        pathInstancePath.lineTo(60.00072f, 27.148378f);
        pathInstancePath.cubicTo(51.397877f, 30.727888f, 34.20503f, 37.89166f, 34.20503f, 37.89166f);
        pathInstancePath.cubicTo(33.90008f, 37.996475f, 33.571373f, 38.055946f, 33.228405f, 38.055946f);
        pathInstancePath.cubicTo(32.65178f, 38.055946f, 32.113964f, 37.89389f, 31.666443f, 37.61884f);
        pathInstancePath.lineTo(31.666443f, 37.61884f);
        pathInstancePath.lineTo(25.523943f, 33.514637f);
        pathInstancePath.cubicTo(25.363945f, 33.403133f, 25.168303f, 33.33697f, 24.95286f, 33.33697f);
        pathInstancePath.cubicTo(24.426926f, 33.33697f, 24.0f, 33.736908f, 24.0f, 34.230515f);
        pathInstancePath.cubicTo(24.0f, 34.35912f, 24.034851f, 34.49144f, 24.091087f, 34.60815f);
        pathInstancePath.lineTo(24.091087f, 34.60815f);
        pathInstancePath.lineTo(29.297363f, 45.329178f);
        pathInstancePath.lineTo(29.421717f, 45.5849f);
        pathInstancePath.cubicTo(29.74805f, 46.13054f, 30.369825f, 46.5f, 31.085064f, 46.5f);
        pathInstancePath.cubicTo(31.393179f, 46.5f, 31.683868f, 46.428635f, 31.942083f, 46.307465f);
        pathInstancePath.lineTo(31.942083f, 46.307465f);
        pathInstancePath.lineTo(32.15119f, 46.193726f);
        pathInstancePath.cubicTo(32.15119f, 46.193726f, 48.522564f, 37.33158f, 60.001244f, 31.117949f);
        pathInstancePath.lineTo(60.0f, 33.761368f);
        pathInstancePath.cubicTo(60.0f, 48.30043f, 50.104965f, 60.97376f, 36.0f, 64.5f);
        pathInstancePath.cubicTo(21.895035f, 60.97376f, 12.0f, 48.30043f, 12.0f, 33.761368f);
        pathInstancePath.lineTo(12.0f, 16.5f);
        pathInstancePath.lineTo(36.0f, 7.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
