package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ecs_gift_bubble_icon extends c {
    private final int width = 32;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 32;
        }
        if (i16 == 1) {
            return 80;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(17.5f, 0.0f);
        pathInstancePath.lineTo(14.5f, 0.0f);
        pathInstancePath.lineTo(14.5f, 28.841f);
        pathInstancePath.cubicTo(14.95f, 29.4282f, 15.625f, 30.5f, 16.0f, 31.25f);
        pathInstancePath.cubicTo(16.3779f, 30.5f, 17.05f, 29.4283f, 17.5f, 28.8411f);
        pathInstancePath.lineTo(17.5f, 0.0f);
        pathInstancePath.close();
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint5 = c.instancePaint(looper);
        paintInstancePaint5.setFlags(385);
        paintInstancePaint5.setStyle(Paint.Style.STROKE);
        paintInstancePaint4.setColor(-16777216);
        paintInstancePaint5.setStrokeWidth(1.0f);
        paintInstancePaint5.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint5.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint5.setStrokeMiter(4.0f);
        paintInstancePaint5.setPathEffect(null);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 16.0f, 77.0f, 16.0003f, 3.0f, new int[]{14664596, 1289733012, -2112620, -2112620, 1289733012, 14664596}, new float[]{0.0f, 0.10778f, 0.394648f, 0.651179f, 0.891444f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(17.5f, 46.541f);
        pathInstancePath2.cubicTo(17.05f, 45.8846f, 16.375f, 44.8512f, 15.9977f, 44.0f);
        pathInstancePath2.cubicTo(15.625f, 44.8535f, 14.95f, 45.8899f, 14.5f, 46.541f);
        pathInstancePath2.lineTo(14.5f, 80.0f);
        pathInstancePath2.lineTo(17.5f, 80.0f);
        pathInstancePath2.lineTo(17.5f, 46.541f);
        pathInstancePath2.close();
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint8 = c.instancePaint(looper);
        paintInstancePaint8.setFlags(385);
        paintInstancePaint8.setStyle(Paint.Style.STROKE);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(1.0f);
        paintInstancePaint8.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint8.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint8.setStrokeMiter(4.0f);
        paintInstancePaint8.setPathEffect(null);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint6, 16.0f, 77.0f, 16.0003f, 3.0f, new int[]{14664596, 1289733012, -2112620, -2112620, 1289733012, 14664596}, new float[]{0.0f, 0.10778f, 0.394648f, 0.651179f, 0.891444f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint9.setColor(-2112620);
        paintInstancePaint9.setStrokeWidth(3.0f);
        paintInstancePaint9.setStrokeMiter(10.0f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(25.5325f, 27.6193f);
        pathInstancePath3.cubicTo(27.9747f, 27.6193f, 30.2475f, 29.8687f, 30.2475f, 32.6498f);
        pathInstancePath3.cubicTo(30.2475f, 35.4309f, 27.9747f, 37.6803f, 25.5325f, 37.6803f);
        pathInstancePath3.lineTo(15.9973f, 37.6803f);
        pathInstancePath3.cubicTo(18.5739f, 33.1873f, 21.6763f, 27.6193f, 25.5325f, 27.6193f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint9);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint10 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint10.setColor(-2112620);
        paintInstancePaint10.setStrokeWidth(3.0f);
        paintInstancePaint10.setStrokeMiter(10.0f);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(6.46816f, 27.6193f);
        pathInstancePath4.cubicTo(4.02595f, 27.6193f, 1.75317f, 29.8687f, 1.75317f, 32.6498f);
        pathInstancePath4.cubicTo(1.75317f, 35.4309f, 4.02595f, 37.6803f, 6.46816f, 37.6803f);
        pathInstancePath4.lineTo(15.9975f, 37.6803f);
        pathInstancePath4.cubicTo(13.4267f, 33.1873f, 10.3243f, 27.6193f, 6.46816f, 27.6193f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint10);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint11 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint11.setColor(-2112620);
        paintInstancePaint11.setStrokeWidth(3.0f);
        paintInstancePaint11.setStrokeMiter(10.0f);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(15.9973f, 37.6744f);
        pathInstancePath5.cubicTo(19.2633f, 43.5872f, 23.9491f, 48.5651f, 29.5931f, 52.1057f);
        canvas.drawPath(pathInstancePath5, paintInstancePaint11);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint12 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint12.setColor(-2112620);
        paintInstancePaint12.setStrokeWidth(3.0f);
        paintInstancePaint12.setStrokeMiter(10.0f);
        Path pathInstancePath6 = c.instancePath(looper);
        pathInstancePath6.moveTo(16.0035f, 37.6744f);
        pathInstancePath6.cubicTo(12.7375f, 43.5872f, 8.05168f, 48.5651f, 2.40771f, 52.1057f);
        canvas.drawPath(pathInstancePath6, paintInstancePaint12);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
