package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class pc_connect_succ extends c {
    private final int width = 26;
    private final int height = 26;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 26;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -204.0f, 0.0f, 1.0f, -261.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 205.0f, 0.0f, 1.0f, 262.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-16268960);
        paintInstancePaint4.setStrokeWidth(1.2857143f);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(24.0f, 12.148149f);
        pathInstancePath.cubicTo(24.0f, 5.3724446f, 18.627556f, 0.0f, 11.851851f, 0.0f);
        pathInstancePath.cubicTo(5.3724446f, 0.0f, 0.0f, 5.3724446f, 0.0f, 12.148149f);
        pathInstancePath.cubicTo(0.0f, 18.627556f, 5.3724446f, 24.0f, 11.851851f, 24.0f);
        pathInstancePath.cubicTo(18.627556f, 24.0f, 24.0f, 18.627556f, 24.0f, 12.148149f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16268960);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.252277f, 13.007762f);
        pathInstancePath2.cubicTo(6.088865f, 12.838639f, 6.064898f, 12.553898f, 6.207098f, 12.360409f);
        pathInstancePath2.lineTo(6.4001174f, 12.097771f);
        pathInstancePath2.cubicTo(6.5385776f, 11.90937f, 6.797776f, 11.869274f, 6.991251f, 12.017562f);
        pathInstancePath2.lineTo(9.395165f, 13.8600235f);
        pathInstancePath2.cubicTo(9.768337f, 14.146039f, 10.365941f, 14.132068f, 10.727476f, 13.83088f);
        pathInstancePath2.lineTo(17.770195f, 7.963725f);
        pathInstancePath2.cubicTo(17.949402f, 7.814432f, 18.228569f, 7.8256383f, 18.393208f, 7.9882336f);
        pathInstancePath2.lineTo(18.490576f, 8.0843935f);
        pathInstancePath2.cubicTo(18.655449f, 8.247223f, 18.652159f, 8.513998f, 18.47881f, 8.684599f);
        pathInstancePath2.lineTo(10.683666f, 16.356184f);
        pathInstancePath2.cubicTo(10.3450775f, 16.689405f, 9.800653f, 16.680157f, 9.4811325f, 16.349468f);
        pathInstancePath2.lineTo(6.252277f, 13.007762f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
