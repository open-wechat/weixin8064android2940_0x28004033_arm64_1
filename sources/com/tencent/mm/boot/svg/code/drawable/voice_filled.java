package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(11.1398f, 18.6398f);
        pathInstancePath.cubicTo(12.7594f, 16.8991f, 13.75f, 14.5652f, 13.75f, 12.0f);
        pathInstancePath.cubicTo(13.75f, 9.43482f, 12.7594f, 7.10099f, 11.1398f, 5.36023f);
        pathInstancePath.lineTo(9.72441f, 6.77561f);
        pathInstancePath.cubicTo(10.9826f, 8.15344f, 11.75f, 9.98711f, 11.75f, 12.0f);
        pathInstancePath.cubicTo(11.75f, 14.0129f, 10.9826f, 15.8466f, 9.72441f, 17.2244f);
        pathInstancePath.lineTo(11.1398f, 18.6398f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(13.0853f, 20.5853f);
        pathInstancePath2.cubicTo(15.2021f, 18.3461f, 16.5f, 15.3246f, 16.5f, 12.0f);
        pathInstancePath2.cubicTo(16.5f, 8.67542f, 15.2021f, 5.65396f, 13.0853f, 3.4147f);
        pathInstancePath2.lineTo(14.5f, 2.0f);
        pathInstancePath2.cubicTo(16.9785f, 4.6016f, 18.5f, 8.12313f, 18.5f, 12.0f);
        pathInstancePath2.cubicTo(18.5f, 15.8769f, 16.9785f, 19.3984f, 14.5f, 22.0f);
        pathInstancePath2.lineTo(13.0853f, 20.5853f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(7.77674f, 15.2768f);
        pathInstancePath3.cubicTo(8.53876f, 14.3992f, 9.0f, 13.2535f, 9.0f, 12.0f);
        pathInstancePath3.cubicTo(9.0f, 10.7466f, 8.53876f, 9.60082f, 7.77674f, 8.72328f);
        pathInstancePath3.lineTo(4.5f, 12.0f);
        pathInstancePath3.lineTo(7.77674f, 15.2768f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
