package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_add_product_bottom extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        c.instancePaint(paintInstancePaint3, looper).setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-14671840);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.5f, 18.2542f);
        pathInstancePath3.cubicTo(4.5f, 18.5994f, 4.77982f, 18.8792f, 5.125f, 18.8792f);
        pathInstancePath3.lineTo(18.875f, 18.8792f);
        pathInstancePath3.cubicTo(19.2202f, 18.8792f, 19.5f, 18.5994f, 19.5f, 18.2542f);
        pathInstancePath3.cubicTo(19.5f, 17.909f, 19.2202f, 17.6292f, 18.875f, 17.6292f);
        pathInstancePath3.lineTo(5.125f, 17.6292f);
        pathInstancePath3.cubicTo(4.77982f, 17.6292f, 4.5f, 17.909f, 4.5f, 18.2542f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-14671840);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(6.52658f, 9.97603f);
        pathInstancePath4.cubicTo(6.2825f, 10.2201f, 6.2825f, 10.6158f, 6.52658f, 10.8599f);
        pathInstancePath4.lineTo(11.0533f, 15.3866f);
        pathInstancePath4.cubicTo(11.3207f, 15.6541f, 11.6793f, 15.775f, 12.0291f, 15.7493f);
        pathInstancePath4.cubicTo(12.0523f, 15.7483f, 12.0752f, 15.7459f, 12.0977f, 15.7424f);
        pathInstancePath4.cubicTo(12.3622f, 15.7083f, 12.6179f, 15.5897f, 12.821f, 15.3866f);
        pathInstancePath4.lineTo(17.3477f, 10.8599f);
        pathInstancePath4.cubicTo(17.5918f, 10.6158f, 17.5918f, 10.2201f, 17.3477f, 9.97603f);
        pathInstancePath4.cubicTo(17.1036f, 9.73195f, 16.7079f, 9.73195f, 16.4638f, 9.97603f);
        pathInstancePath4.lineTo(12.625f, 13.8148f);
        pathInstancePath4.lineTo(12.625f, 5.125f);
        pathInstancePath4.cubicTo(12.625f, 4.77982f, 12.3452f, 4.5f, 12.0f, 4.5f);
        pathInstancePath4.cubicTo(11.6548f, 4.5f, 11.375f, 4.77982f, 11.375f, 5.125f);
        pathInstancePath4.lineTo(11.375f, 13.9406f);
        pathInstancePath4.lineTo(7.41046f, 9.97603f);
        pathInstancePath4.cubicTo(7.16638f, 9.73195f, 6.77065f, 9.73195f, 6.52658f, 9.97603f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
