package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_business_arrow extends c {
    private final int width = 49;
    private final int height = 49;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 49;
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
                paintInstancePaint3.setColor(-7503);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -187.0f, 0.0f, 1.0f, -58.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 146.0f, 0.0f, 1.0f, 56.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, -1.0f, 0.0f, 90.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray3);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 0.347368f, 0.0f, 1.0f, 0.347368f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray4);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(24.252632f, 4.042105f);
                pathInstancePath.cubicTo(35.414597f, 4.042105f, 44.463158f, 13.090666f, 44.463158f, 24.252632f);
                pathInstancePath.cubicTo(44.463158f, 35.414597f, 35.414597f, 44.463158f, 24.252632f, 44.463158f);
                pathInstancePath.cubicTo(13.090666f, 44.463158f, 4.042105f, 35.414597f, 4.042105f, 24.252632f);
                pathInstancePath.cubicTo(4.042105f, 13.090666f, 13.090666f, 4.042105f, 24.252632f, 4.042105f);
                pathInstancePath.close();
                pathInstancePath.moveTo(24.252632f, 6.4673686f);
                pathInstancePath.cubicTo(14.430102f, 6.4673686f, 6.4673686f, 14.430102f, 6.4673686f, 24.252632f);
                pathInstancePath.cubicTo(6.4673686f, 34.07516f, 14.430102f, 42.037895f, 24.252632f, 42.037895f);
                pathInstancePath.cubicTo(34.07516f, 42.037895f, 42.037895f, 34.07516f, 42.037895f, 24.252632f);
                pathInstancePath.cubicTo(42.037895f, 14.430102f, 34.07516f, 6.4673686f, 24.252632f, 6.4673686f);
                pathInstancePath.close();
                pathInstancePath.moveTo(26.17883f, 15.157895f);
                pathInstancePath.lineTo(28.291775f, 17.305264f);
                pathInstancePath.lineTo(21.585367f, 24.252632f);
                pathInstancePath.lineTo(28.291775f, 31.2f);
                pathInstancePath.lineTo(26.17883f, 33.34737f);
                pathInstancePath.lineTo(19.028698f, 25.973974f);
                pathInstancePath.cubicTo(18.106813f, 25.023302f, 18.11141f, 23.477219f, 19.028698f, 22.531288f);
                pathInstancePath.lineTo(26.17883f, 15.157895f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
