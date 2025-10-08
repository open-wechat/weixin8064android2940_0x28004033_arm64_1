package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_join_singing_filled extends c {
    private final int width = 24;
    private final int height = 25;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 24;
        }
        if (i16 == 1) {
            return 25;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(5.15616f, 3.28618f);
        pathInstancePath.cubicTo(5.15616f, 2.41765f, 6.14832f, 2.0241f, 6.69177f, 2.614f);
        pathInstancePath.lineTo(6.77364f, 2.71539f);
        pathInstancePath.lineTo(7.72145f, 4.22446f);
        pathInstancePath.cubicTo(7.96894f, 4.5738f, 8.28645f, 4.918f, 8.94607f, 5.15467f);
        pathInstancePath.cubicTo(9.58255f, 5.32522f, 10.0491f, 5.3462f, 10.0491f, 5.3462f);
        pathInstancePath.cubicTo(10.0491f, 5.3462f, 9.60425f, 6.42877f, 8.92974f, 6.57819f);
        pathInstancePath.cubicTo(8.21703f, 6.73608f, 7.64315f, 6.52664f, 7.08066f, 6.08272f);
        pathInstancePath.lineTo(6.95336f, 5.97401f);
        pathInstancePath.lineTo(6.95337f, 9.87663f);
        pathInstancePath.lineTo(6.95194f, 9.8754f);
        pathInstancePath.cubicTo(6.88182f, 11.2623f, 5.73506f, 12.3653f, 4.3307f, 12.3653f);
        pathInstancePath.cubicTo(2.88115f, 12.3653f, 1.70605f, 11.1902f, 1.70605f, 9.74067f);
        pathInstancePath.cubicTo(1.70605f, 8.29112f, 2.88115f, 7.11603f, 4.3307f, 7.11603f);
        pathInstancePath.cubicTo(4.61908f, 7.11603f, 4.8966f, 7.16254f, 5.15616f, 7.24847f);
        pathInstancePath.lineTo(5.15616f, 3.28618f);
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint3, 1.70605f, 2.33301f, 25.9585f, 8.10076f, new int[]{-1245318, -7536826}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(19.8295f, 4.39141f);
        pathInstancePath2.cubicTo(17.4771f, 3.03328f, 14.4692f, 3.83925f, 13.1111f, 6.1916f);
        pathInstancePath2.cubicTo(12.3536f, 7.50357f, 12.2686f, 9.01895f, 12.7516f, 10.3411f);
        pathInstancePath2.cubicTo(14.6331f, 11.7938f, 16.1648f, 12.6775f, 18.2113f, 13.4967f);
        pathInstancePath2.cubicTo(19.5995f, 13.2549f, 20.8714f, 12.4232f, 21.6297f, 11.1098f);
        pathInstancePath2.cubicTo(22.9878f, 8.75747f, 22.1818f, 5.74954f, 19.8295f, 4.39141f);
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
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint6, 1.70605f, 2.33301f, 25.9585f, 8.10076f, new int[]{-1245318, -7536826}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(12.3115f, 11.9681f);
        pathInstancePath3.cubicTo(13.882f, 13.1323f, 15.2906f, 13.9521f, 16.9856f, 14.6834f);
        pathInstancePath3.lineTo(11.1163f, 22.765f);
        pathInstancePath3.cubicTo(10.5564f, 23.5328f, 9.50766f, 23.7547f, 8.68474f, 23.2796f);
        pathInstancePath3.cubicTo(7.83933f, 22.7915f, 7.51544f, 21.7327f, 7.94311f, 20.8551f);
        pathInstancePath3.lineTo(12.3115f, 11.9681f);
        pathInstancePath3.close();
        Paint paintInstancePaint10 = c.instancePaint(looper);
        paintInstancePaint10.setFlags(385);
        paintInstancePaint10.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint11 = c.instancePaint(looper);
        paintInstancePaint11.setFlags(385);
        paintInstancePaint11.setStyle(Paint.Style.STROKE);
        paintInstancePaint10.setColor(-16777216);
        paintInstancePaint11.setStrokeWidth(1.0f);
        paintInstancePaint11.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint11.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint11.setStrokeMiter(4.0f);
        paintInstancePaint11.setPathEffect(null);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        WeChatSVGRenderC2Java.setLinearGradient(paintInstancePaint9, 1.70605f, 2.33301f, 25.9585f, 8.10076f, new int[]{-1245318, -7536826}, new float[]{0.0f, 1.0f}, matrixInstanceMatrix, 0);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint9);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
