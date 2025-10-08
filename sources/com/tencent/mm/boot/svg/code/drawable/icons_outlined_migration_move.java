package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_migration_move extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.625f, 0.0f, 1.0f, 3.350798f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(13.5f, 17.192951f);
        pathInstancePath.cubicTo(13.5f, 17.721073f, 12.996321f, 18.149202f, 12.375f, 18.149202f);
        pathInstancePath.lineTo(1.125f, 18.149202f);
        pathInstancePath.cubicTo(0.50367963f, 18.149202f, 0.0f, 17.721073f, 0.0f, 17.192951f);
        pathInstancePath.lineTo(0.0f, 3.8054516f);
        pathInstancePath.cubicTo(0.0f, 3.2773294f, 0.50367963f, 2.8492017f, 1.125f, 2.8492017f);
        pathInstancePath.lineTo(4.5f, 2.8492017f);
        pathInstancePath.lineTo(4.5f, 0.83734125f);
        pathInstancePath.cubicTo(4.5f, 0.30921894f, 5.0036798f, 0.0f, 5.625f, 0.0f);
        pathInstancePath.lineTo(15.422234f, 0.0f);
        pathInstancePath.lineTo(15.422234f, 0.0f);
        pathInstancePath.cubicTo(16.043554f, 0.0f, 16.34251f, 0.40172705f, 16.34251f, 0.9298493f);
        pathInstancePath.lineTo(16.34251f, 13.420775f);
        pathInstancePath.cubicTo(16.34251f, 13.948897f, 16.116629f, 14.324202f, 15.495309f, 14.324202f);
        pathInstancePath.lineTo(15.09f, 14.324f);
        pathInstancePath.lineTo(15.09f, 13.176f);
        pathInstancePath.lineTo(15.092502f, 13.176702f);
        pathInstancePath.lineTo(15.092502f, 1.2047698f);
        pathInstancePath.lineTo(4.50129f, 1.2047698f);
        pathInstancePath.lineTo(4.50129f, 2.8492017f);
        pathInstancePath.lineTo(12.375f, 2.8492017f);
        pathInstancePath.cubicTo(12.996321f, 2.8492017f, 13.5f, 3.2773294f, 13.5f, 3.8054516f);
        pathInstancePath.lineTo(13.5f, 13.176702f);
        pathInstancePath.lineTo(13.5f, 13.176f);
        pathInstancePath.lineTo(13.5f, 17.192951f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.225871f, 4.106015f);
        pathInstancePath.lineTo(1.125f, 4.106015f);
        pathInstancePath.lineTo(1.125f, 17.001701f);
        pathInstancePath.lineTo(12.225871f, 17.001701f);
        pathInstancePath.lineTo(12.225871f, 4.106015f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 6.123234E-17f, 1.0f, -3.3825908f, -1.0f, 6.123234E-17f, 17.176373f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(7.389151f, 11.473271f);
        pathInstancePath2.lineTo(7.389151f, 7.3247976f);
        pathInstancePath2.lineTo(6.4388f, 7.3247976f);
        pathInstancePath2.lineTo(6.4388f, 11.5130005f);
        pathInstancePath2.lineTo(5.328891f, 10.279482f);
        pathInstancePath2.lineTo(4.6568904f, 11.003845f);
        pathInstancePath2.lineTo(6.6212234f, 13.100226f);
        pathInstancePath2.cubicTo(6.774821f, 13.278813f, 7.0189605f, 13.278813f, 7.1725574f, 13.100226f);
        pathInstancePath2.lineTo(9.13689f, 11.003845f);
        pathInstancePath2.lineTo(8.4648905f, 10.279482f);
        pathInstancePath2.lineTo(7.389151f, 11.473271f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
