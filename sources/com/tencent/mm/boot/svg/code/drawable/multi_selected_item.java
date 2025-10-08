package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class multi_selected_item extends c {
    private final int width = 18;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 18;
        }
        if (i16 == 1) {
            return 14;
        }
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
            paintInstancePaint3.setColor(-1);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -363.0f, 0.0f, 1.0f, -511.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 356.0f, 0.0f, 1.0f, 502.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(5.0f, 5.4166665f);
            pathInstancePath.lineTo(5.0f, 4.1666665f);
            pathInstancePath.cubicTo(5.0f, 3.7064295f, 5.373096f, 3.3333333f, 5.8333335f, 3.3333333f);
            pathInstancePath.lineTo(17.5f, 3.3333333f);
            pathInstancePath.cubicTo(17.960238f, 3.3333333f, 18.333334f, 3.7064295f, 18.333334f, 4.1666665f);
            pathInstancePath.lineTo(18.333334f, 12.5f);
            pathInstancePath.cubicTo(18.333334f, 12.9602375f, 17.960238f, 13.333333f, 17.5f, 13.333333f);
            pathInstancePath.lineTo(16.25f, 13.333333f);
            pathInstancePath.lineTo(16.25f, 6.6666665f);
            pathInstancePath.cubicTo(16.25f, 5.9763107f, 15.690356f, 5.4166665f, 15.0f, 5.4166665f);
            pathInstancePath.lineTo(5.0f, 5.4166665f);
            pathInstancePath.close();
            pathInstancePath.moveTo(2.5f, 6.6666665f);
            pathInstancePath.lineTo(14.166667f, 6.6666665f);
            pathInstancePath.cubicTo(14.626904f, 6.6666665f, 15.0f, 7.0397625f, 15.0f, 7.5f);
            pathInstancePath.lineTo(15.0f, 15.833333f);
            pathInstancePath.cubicTo(15.0f, 16.293571f, 14.626904f, 16.666666f, 14.166667f, 16.666666f);
            pathInstancePath.lineTo(2.5f, 16.666666f);
            pathInstancePath.cubicTo(2.0397627f, 16.666666f, 1.6666666f, 16.293571f, 1.6666666f, 15.833333f);
            pathInstancePath.lineTo(1.6666666f, 7.5f);
            pathInstancePath.cubicTo(1.6666666f, 7.0397625f, 2.0397627f, 6.6666665f, 2.5f, 6.6666665f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
