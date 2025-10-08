package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class trashcan extends c {
    private final int width = 16;
    private final int height = 17;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 17;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -167.0f, 0.0f, 1.0f, -386.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 165.0f, 0.0f, 1.0f, 384.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 2.5f, 0.0f, 1.0f, 2.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(3.144627f, 2.8333309f);
        pathInstancePath.lineTo(3.8215883f, 14.206279f);
        pathInstancePath.cubicTo(3.8425515f, 14.55846f, 4.134272f, 14.833331f, 4.4870768f, 14.833331f);
        pathInstancePath.lineTo(10.512923f, 14.833331f);
        pathInstancePath.cubicTo(10.865727f, 14.833331f, 11.157449f, 14.55846f, 11.1784115f, 14.206279f);
        pathInstancePath.lineTo(11.855372f, 2.8333309f);
        pathInstancePath.lineTo(3.144627f, 2.8333309f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.857142f, 2.8333309f);
        pathInstancePath.lineTo(12.176645f, 14.2656975f);
        pathInstancePath.cubicTo(12.124237f, 15.146152f, 11.394935f, 15.833331f, 10.512923f, 15.833331f);
        pathInstancePath.lineTo(4.4870768f, 15.833331f);
        pathInstancePath.cubicTo(3.6050653f, 15.833331f, 2.875763f, 15.146152f, 2.823355f, 14.2656975f);
        pathInstancePath.lineTo(2.142857f, 2.8333309f);
        pathInstancePath.lineTo(0.41666666f, 2.8333309f);
        pathInstancePath.lineTo(0.41666666f, 2.2499974f);
        pathInstancePath.cubicTo(0.41666666f, 2.0198789f, 0.6032147f, 1.8333308f, 0.8333333f, 1.8333308f);
        pathInstancePath.lineTo(14.166667f, 1.8333308f);
        pathInstancePath.cubicTo(14.396786f, 1.8333308f, 14.583333f, 2.0198789f, 14.583333f, 2.2499974f);
        pathInstancePath.lineTo(14.583333f, 2.8333309f);
        pathInstancePath.lineTo(12.857142f, 2.8333309f);
        pathInstancePath.close();
        pathInstancePath.moveTo(6.416677f, 5.0f);
        pathInstancePath.lineTo(6.8333435f, 12.5f);
        pathInstancePath.lineTo(5.8333335f, 12.5f);
        pathInstancePath.lineTo(5.4166665f, 5.0f);
        pathInstancePath.lineTo(6.416677f, 5.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.583333f, 5.0f);
        pathInstancePath.lineTo(9.166667f, 12.5f);
        pathInstancePath.lineTo(8.1666565f, 12.5f);
        pathInstancePath.lineTo(8.5833235f, 5.0f);
        pathInstancePath.lineTo(9.583333f, 5.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.166667f, 2.2737975E-5f);
        pathInstancePath.cubicTo(9.396786f, 2.2737975E-5f, 9.583333f, 0.18657076f, 9.583333f, 0.4166894f);
        pathInstancePath.lineTo(9.583333f, 1.0000228f);
        pathInstancePath.lineTo(5.4166665f, 1.0000228f);
        pathInstancePath.lineTo(5.4166665f, 0.4166894f);
        pathInstancePath.cubicTo(5.4166665f, 0.18657076f, 5.6032147f, 2.2737975E-5f, 5.8333335f, 2.2737975E-5f);
        pathInstancePath.lineTo(9.166667f, 2.2737975E-5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
