package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_filled_endline_night extends c {
    private final int width = 69;
    private final int height = 4;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 69;
        }
        if (i16 == 1) {
            return 4;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.5f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(2.0816682E-15f, 1.5f);
        pathInstancePath.lineTo(24.0f, 1.5f);
        pathInstancePath.lineTo(24.0f, 2.5f);
        pathInstancePath.lineTo(2.0816682E-15f, 2.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(34.0f, 0.0f);
        pathInstancePath2.cubicTo(35.10457f, 0.0f, 36.0f, 0.8954305f, 36.0f, 2.0f);
        pathInstancePath2.cubicTo(36.0f, 3.1045694f, 35.10457f, 4.0f, 34.0f, 4.0f);
        pathInstancePath2.cubicTo(33.15145f, 4.0f, 32.426327f, 3.4715557f, 32.135773f, 2.72581f);
        pathInstancePath2.cubicTo(32.380066f, 2.8986654f, 32.6782f, 3.0f, 33.0f, 3.0f);
        pathInstancePath2.cubicTo(33.828426f, 3.0f, 34.5f, 2.328427f, 34.5f, 1.5f);
        pathInstancePath2.cubicTo(34.5f, 0.8333896f, 34.065163f, 0.2683413f, 33.46366f, 0.073033236f);
        pathInstancePath2.cubicTo(33.633682f, 0.025425246f, 33.813873f, 0.0f, 34.0f, 0.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(44.0f, 1.5f);
        pathInstancePath3.lineTo(68.0f, 1.5f);
        pathInstancePath3.lineTo(68.0f, 2.5f);
        pathInstancePath3.lineTo(44.0f, 2.5f);
        pathInstancePath3.lineTo(44.0f, 1.5f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
