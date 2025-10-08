package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_add_product_top extends c {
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
        pathInstancePath3.moveTo(19.5f, 5.74581f);
        pathInstancePath3.cubicTo(19.5f, 5.40064f, 19.2202f, 5.12081f, 18.875f, 5.12081f);
        pathInstancePath3.lineTo(5.125f, 5.12081f);
        pathInstancePath3.cubicTo(4.77982f, 5.12081f, 4.5f, 5.40064f, 4.5f, 5.74581f);
        pathInstancePath3.cubicTo(4.5f, 6.09099f, 4.77982f, 6.37082f, 5.125f, 6.37082f);
        pathInstancePath3.lineTo(18.875f, 6.37081f);
        pathInstancePath3.cubicTo(19.2202f, 6.37081f, 19.5f, 6.09099f, 19.5f, 5.74581f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-14671840);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(17.4734f, 14.024f);
        pathInstancePath4.cubicTo(17.7175f, 13.7799f, 17.7175f, 13.3842f, 17.4734f, 13.1401f);
        pathInstancePath4.lineTo(12.9467f, 8.61341f);
        pathInstancePath4.cubicTo(12.6793f, 8.34592f, 12.3207f, 8.22501f, 11.9709f, 8.25067f);
        pathInstancePath4.cubicTo(11.9477f, 8.25173f, 11.9248f, 8.25406f, 11.9023f, 8.25759f);
        pathInstancePath4.cubicTo(11.6378f, 8.29166f, 11.3821f, 8.41027f, 11.179f, 8.61342f);
        pathInstancePath4.lineTo(6.65231f, 13.1401f);
        pathInstancePath4.cubicTo(6.40823f, 13.3842f, 6.40823f, 13.7799f, 6.65231f, 14.024f);
        pathInstancePath4.cubicTo(6.89638f, 14.2681f, 7.29211f, 14.2681f, 7.53619f, 14.024f);
        pathInstancePath4.lineTo(11.375f, 10.1852f);
        pathInstancePath4.lineTo(11.375f, 18.875f);
        pathInstancePath4.cubicTo(11.375f, 19.2202f, 11.6548f, 19.5f, 12.0f, 19.5f);
        pathInstancePath4.cubicTo(12.3452f, 19.5f, 12.625f, 19.2202f, 12.625f, 18.875f);
        pathInstancePath4.lineTo(12.625f, 10.0594f);
        pathInstancePath4.lineTo(16.5895f, 14.024f);
        pathInstancePath4.cubicTo(16.8336f, 14.2681f, 17.2293f, 14.2681f, 17.4734f, 14.024f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 1);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
