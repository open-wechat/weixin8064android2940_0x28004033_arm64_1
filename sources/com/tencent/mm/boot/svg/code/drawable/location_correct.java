package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class location_correct extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -92.0f, 0.0f, 1.0f, -710.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 427.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, -103.0f, 0.0f, 1.0f, 147.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray3);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 82.4f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray4);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 195.0f, 0.0f, 1.0f, 53.6f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray5);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(16.0f, 2.6666667f);
                pathInstancePath.cubicTo(23.363796f, 2.6666667f, 29.333334f, 8.636204f, 29.333334f, 16.0f);
                pathInstancePath.cubicTo(29.333334f, 23.363796f, 23.363796f, 29.333334f, 16.0f, 29.333334f);
                pathInstancePath.cubicTo(8.636204f, 29.333334f, 2.6666667f, 23.363796f, 2.6666667f, 16.0f);
                pathInstancePath.cubicTo(2.6666667f, 8.636204f, 8.636204f, 2.6666667f, 16.0f, 2.6666667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 4.266667f);
                pathInstancePath.cubicTo(9.519859f, 4.266667f, 4.266667f, 9.519859f, 4.266667f, 16.0f);
                pathInstancePath.cubicTo(4.266667f, 22.48014f, 9.519859f, 27.733334f, 16.0f, 27.733334f);
                pathInstancePath.cubicTo(22.48014f, 27.733334f, 27.733334f, 22.48014f, 27.733334f, 16.0f);
                pathInstancePath.cubicTo(27.733334f, 9.519859f, 22.48014f, 4.266667f, 16.0f, 4.266667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.0f, 20.53776f);
                pathInstancePath.cubicTo(16.634766f, 20.53776f, 17.113281f, 21.016275f, 17.113281f, 21.651041f);
                pathInstancePath.cubicTo(17.113281f, 22.276041f, 16.634766f, 22.764322f, 16.0f, 22.764322f);
                pathInstancePath.cubicTo(15.375f, 22.764322f, 14.886719f, 22.276041f, 14.886719f, 21.651041f);
                pathInstancePath.cubicTo(14.886719f, 21.016275f, 15.375f, 20.53776f, 16.0f, 20.53776f);
                pathInstancePath.close();
                pathInstancePath.moveTo(16.878906f, 8.57487f);
                pathInstancePath.lineTo(16.761719f, 17.988932f);
                pathInstancePath.lineTo(15.238281f, 17.988932f);
                pathInstancePath.lineTo(15.121094f, 8.57487f);
                pathInstancePath.lineTo(16.878906f, 8.57487f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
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
