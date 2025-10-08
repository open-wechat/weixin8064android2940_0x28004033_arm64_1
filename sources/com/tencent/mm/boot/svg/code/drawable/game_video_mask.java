package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_video_mask extends c {
    private final int width = 179;
    private final int height = 134;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 179;
        }
        if (i16 == 1) {
            return 134;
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -248.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 80.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 168.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(179.0f, 0.0f);
            pathInstancePath.lineTo(179.0f, 134.0f);
            pathInstancePath.lineTo(0.0f, 134.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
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
            float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 179.0f, 0.0f, 0.0f, 0.0f, 134.0f, 0.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray4);
            WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 0.5f, 0.0f, 0.5f, 1.0f, new int[]{0, -1291845632}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
