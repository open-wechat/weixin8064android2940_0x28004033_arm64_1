package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_envelopes extends c {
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
        Matrix matrixInstanceMatrix = c.instanceMatrix(looper);
        float[] fArrInstanceMatrixArray = c.instanceMatrixArray(looper);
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.5f, 0.0f, 1.0f, 5.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(25.5f, 30.5f);
        pathInstancePath.cubicTo(28.606602f, 30.5f, 31.125f, 27.981602f, 31.125f, 24.875f);
        pathInstancePath.cubicTo(31.125f, 21.768398f, 28.606602f, 19.25f, 25.5f, 19.25f);
        pathInstancePath.cubicTo(22.393398f, 19.25f, 19.875f, 21.768398f, 19.875f, 24.875f);
        pathInstancePath.cubicTo(19.875f, 27.981602f, 22.393398f, 30.5f, 25.5f, 30.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(4.95f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(46.65f, 3.0943847f);
        pathInstancePath2.cubicTo(46.96066f, 3.0943847f, 47.24191f, 3.2203047f, 47.445496f, 3.4238896f);
        pathInstancePath2.cubicTo(47.64908f, 3.6274745f, 47.775f, 3.9087245f, 47.775f, 4.2193847f);
        pathInstancePath2.lineTo(47.775f, 4.2193847f);
        pathInstancePath2.lineTo(47.775f, 56.848732f);
        pathInstancePath2.cubicTo(47.775f, 57.15939f, 47.64908f, 57.44064f, 47.445496f, 57.644226f);
        pathInstancePath2.cubicTo(47.24191f, 57.84781f, 46.96066f, 57.973732f, 46.65f, 57.973732f);
        pathInstancePath2.lineTo(46.65f, 57.973732f);
        pathInstancePath2.lineTo(4.35f, 57.973732f);
        pathInstancePath2.cubicTo(4.03934f, 57.973732f, 3.7580898f, 57.84781f, 3.5545049f, 57.644226f);
        pathInstancePath2.cubicTo(3.35092f, 57.44064f, 3.225f, 57.15939f, 3.225f, 56.848732f);
        pathInstancePath2.lineTo(3.225f, 56.848732f);
        pathInstancePath2.lineTo(3.225f, 4.2193847f);
        pathInstancePath2.cubicTo(3.225f, 3.9087245f, 3.35092f, 3.6274745f, 3.5545049f, 3.4238896f);
        pathInstancePath2.cubicTo(3.7580898f, 3.2203047f, 4.03934f, 3.0943847f, 4.35f, 3.0943847f);
        pathInstancePath2.lineTo(4.35f, 3.0943847f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setStrokeWidth(2.25f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(3.0280151f, 7.681593f);
        pathInstancePath3.cubicTo(3.0280151f, 15.295336f, 10.917f, 21.71345f, 19.6848f, 23.7188f);
        pathInstancePath3.cubicTo(19.5684f, 24.20165f, 19.5f, 24.703764f, 19.5f, 25.2239f);
        pathInstancePath3.cubicTo(19.5f, 25.430214f, 19.5108f, 25.634043f, 19.53f, 25.835386f);
        pathInstancePath3.cubicTo(13.7418f, 24.903242f, 7.0864153f, 22.641865f, 3.0280151f, 19.46885f);
        pathInstancePath3.lineTo(3.0280151f, 7.681593f);
        pathInstancePath3.cubicTo(3.0280151f, 7.681593f, 2.6176949f, 4.320863f, 3.0280151f, 3.3357544f);
        pathInstancePath3.cubicTo(3.4383354f, 2.3506463f, 5.257324f, 2.3294067f, 5.257324f, 2.3294067f);
        pathInstancePath3.lineTo(44.426514f, 2.3294067f);
        pathInstancePath3.lineTo(47.220886f, 3.3357544f);
        pathInstancePath3.lineTo(48.046143f, 7.681593f);
        pathInstancePath3.lineTo(48.046143f, 19.46885f);
        pathInstancePath3.cubicTo(43.987743f, 22.641865f, 37.2582f, 24.903242f, 31.47f, 25.835386f);
        pathInstancePath3.cubicTo(31.4892f, 25.634043f, 31.5f, 25.430214f, 31.5f, 25.2239f);
        pathInstancePath3.cubicTo(31.5f, 24.703764f, 31.4316f, 24.20165f, 31.3152f, 23.7188f);
        pathInstancePath3.cubicTo(40.083f, 21.71345f, 48.046143f, 15.295336f, 48.046143f, 7.681593f);
        pathInstancePath3.cubicTo(48.046143f, 7.681593f, 47.672394f, 2.9179604f, 44.426514f, 2.3294067f);
        pathInstancePath3.cubicTo(35.889668f, 0.78147715f, 14.429889f, 2.3294067f, 5.257324f, 2.3294067f);
        pathInstancePath3.cubicTo(3.9174805f, 2.3294067f, 3.0280151f, 7.681593f, 3.0280151f, 7.681593f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
