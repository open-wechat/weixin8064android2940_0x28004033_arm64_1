package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_call_good extends c {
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(46.996094f, 20.203125f);
            pathInstancePath.lineTo(46.429688f, 28.664062f);
            pathInstancePath.lineTo(58.664062f, 28.664062f);
            pathInstancePath.cubicTo(62.027344f, 28.664062f, 65.47266f, 32.296875f, 64.9375f, 36.777344f);
            pathInstancePath.lineTo(64.859375f, 37.21875f);
            pathInstancePath.lineTo(60.660156f, 57.234375f);
            pathInstancePath.cubicTo(59.945312f, 60.621094f, 57.539062f, 62.76953f, 54.628906f, 62.976562f);
            pathInstancePath.lineTo(54.164062f, 62.992188f);
            pathInstancePath.lineTo(26.621094f, 62.976562f);
            pathInstancePath.cubicTo(25.203125f, 62.972656f, 24.050781f, 61.820312f, 24.050781f, 60.402344f);
            pathInstancePath.lineTo(24.050781f, 33.527344f);
            pathInstancePath.cubicTo(24.050781f, 32.304688f, 24.910156f, 31.253906f, 26.105469f, 31.007812f);
            pathInstancePath.cubicTo(26.136719f, 31.0f, 26.167969f, 30.996094f, 26.195312f, 30.988281f);
            pathInstancePath.cubicTo(30.003906f, 30.054688f, 33.160156f, 23.785156f, 33.73828f, 18.203125f);
            pathInstancePath.lineTo(33.76953f, 17.726562f);
            pathInstancePath.lineTo(33.835938f, 16.019531f);
            pathInstancePath.lineTo(33.90625f, 15.195312f);
            pathInstancePath.cubicTo(34.128906f, 13.082031f, 34.757812f, 10.429688f, 37.13672f, 9.402344f);
            pathInstancePath.cubicTo(43.38672f, 6.714844f, 47.339844f, 14.878906f, 46.996094f, 20.203125f);
            pathInstancePath.close();
            pathInstancePath.moveTo(16.972656f, 62.98047f);
            pathInstancePath.lineTo(12.625f, 62.98828f);
            pathInstancePath.cubicTo(11.207031f, 62.992188f, 10.054688f, 61.839844f, 10.050781f, 60.421875f);
            pathInstancePath.cubicTo(10.050781f, 60.41797f, 10.050781f, 60.41797f, 10.050781f, 60.41797f);
            pathInstancePath.lineTo(10.050781f, 33.820312f);
            pathInstancePath.cubicTo(10.050781f, 32.40625f, 11.195312f, 31.253906f, 12.613281f, 31.25f);
            pathInstancePath.lineTo(16.957031f, 31.234375f);
            pathInstancePath.cubicTo(18.378906f, 31.230469f, 19.53125f, 32.378906f, 19.539062f, 33.796875f);
            pathInstancePath.cubicTo(19.539062f, 33.80078f, 19.539062f, 33.804688f, 19.539062f, 33.804688f);
            pathInstancePath.lineTo(19.539062f, 60.40625f);
            pathInstancePath.cubicTo(19.539062f, 61.82422f, 18.390625f, 62.976562f, 16.972656f, 62.98047f);
            pathInstancePath.close();
            pathInstancePath.moveTo(16.972656f, 62.98047f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
