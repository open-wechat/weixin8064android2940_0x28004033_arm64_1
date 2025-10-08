package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class spinner_16_outer_holo extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -287.0f, 0.0f, 1.0f, -642.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 287.0f, 0.0f, 1.0f, 642.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(24.0f, 0.0f);
        pathInstancePath.cubicTo(37.254833f, 0.0f, 48.0f, 10.745166f, 48.0f, 24.0f);
        pathInstancePath.cubicTo(48.0f, 37.254833f, 37.254833f, 48.0f, 24.0f, 48.0f);
        pathInstancePath.lineTo(24.0f, 43.8f);
        pathInstancePath.cubicTo(34.935238f, 43.8f, 43.8f, 34.935238f, 43.8f, 24.0f);
        pathInstancePath.cubicTo(43.8f, 13.064762f, 34.935238f, 4.2f, 24.0f, 4.2f);
        pathInstancePath.lineTo(24.0f, 0.0f);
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
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 48.0f, 0.0f, 24.0f, 0.0f, 48.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 0.94086915f, 0.0f, 0.94086915f, 0.90559083f, new int[]{6316128, 1281384544}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 4.2f);
        pathInstancePath2.cubicTo(13.064762f, 4.2f, 4.2f, 13.064762f, 4.2f, 24.0f);
        pathInstancePath2.cubicTo(4.2f, 34.935238f, 13.064762f, 43.8f, 24.0f, 43.8f);
        pathInstancePath2.lineTo(24.0f, 48.0f);
        pathInstancePath2.cubicTo(10.745166f, 48.0f, 0.0f, 37.254833f, 0.0f, 24.0f);
        pathInstancePath2.cubicTo(0.0f, 10.745166f, 10.745166f, 0.0f, 24.0f, 0.0f);
        pathInstancePath2.close();
        Paint paintInstancePaint7 = c.instancePaint(looper);
        paintInstancePaint7.setFlags(385);
        paintInstancePaint7.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint8 = c.instancePaint(looper);
        paintInstancePaint8.setFlags(385);
        paintInstancePaint8.setStyle(Paint.Style.STROKE);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint8.setStrokeWidth(1.0f);
        paintInstancePaint8.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint8.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint8.setStrokeMiter(4.0f);
        paintInstancePaint8.setPathEffect(null);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 24.0f, 0.0f, 0.0f, 0.0f, 48.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint6, 1.0f, 0.08673706f, 1.0f, 0.9062866f, new int[]{-10461088, 1281384544}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint9.setColor(-10461088);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(24.3f, 0.0f);
        pathInstancePath3.cubicTo(25.459797f, 0.0f, 26.4f, 0.9402019f, 26.4f, 2.1f);
        pathInstancePath3.cubicTo(26.4f, 3.259798f, 25.459797f, 4.2f, 24.3f, 4.2f);
        pathInstancePath3.cubicTo(23.140202f, 4.2f, 22.199999f, 3.259798f, 22.199999f, 2.1f);
        pathInstancePath3.cubicTo(22.199999f, 0.9402019f, 23.140202f, 0.0f, 24.3f, 0.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint9);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
