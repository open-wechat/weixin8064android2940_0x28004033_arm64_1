package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_awesome extends c {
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
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.757333f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(16.213623f, 7.6450953f);
                pathInstancePath.cubicTo(17.65774f, 6.1567516f, 17.640882f, 3.7815373f, 16.17234f, 2.3129942f);
                pathInstancePath.cubicTo(14.688348f, 0.8290019f, 12.282321f, 0.8290019f, 10.798328f, 2.3129942f);
                pathInstancePath.cubicTo(10.606064f, 2.505259f, 10.362191f, 2.7404997f, 10.0655985f, 3.0199451f);
                pathInstancePath.lineTo(9.242693f, 3.7952752f);
                pathInstancePath.lineTo(8.419788f, 3.0199451f);
                pathInstancePath.cubicTo(8.123196f, 2.7404997f, 7.8793235f, 2.505259f, 7.6870584f, 2.3129942f);
                pathInstancePath.cubicTo(6.2030663f, 0.8290019f, 3.7970393f, 0.8290019f, 2.313047f, 2.3129942f);
                pathInstancePath.cubicTo(0.844522f, 3.7815192f, 0.82756805f, 6.1568704f, 2.2586584f, 7.6326175f);
                pathInstancePath.lineTo(9.242651f, 14.616682f);
                pathInstancePath.lineTo(16.213623f, 7.6450953f);
                pathInstancePath.close();
                pathInstancePath.moveTo(1.4645188f, 1.4644661f);
                pathInstancePath.cubicTo(3.4171402f, -0.48815536f, 6.5829654f, -0.48815536f, 8.535586f, 1.4644661f);
                pathInstancePath.cubicTo(8.718393f, 1.6472728f, 8.954096f, 1.8746326f, 9.242693f, 2.1465456f);
                pathInstancePath.cubicTo(9.531291f, 1.8746326f, 9.7669935f, 1.6472728f, 9.9498005f, 1.4644661f);
                pathInstancePath.cubicTo(11.902422f, -0.48815536f, 15.068247f, -0.48815536f, 17.020868f, 1.4644661f);
                pathInstancePath.cubicTo(18.955326f, 3.3989244f, 18.97332f, 6.5241203f, 17.07485f, 8.480731f);
                pathInstancePath.lineTo(9.9498005f, 15.606602f);
                pathInstancePath.cubicTo(9.559297f, 15.997147f, 8.926131f, 15.99718f, 8.535586f, 15.606676f);
                pathInstancePath.lineTo(1.410126f, 8.481141f);
                pathInstancePath.cubicTo(-0.4879337f, 6.5241203f, -0.4699394f, 3.3989244f, 1.4645188f, 1.4644661f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
