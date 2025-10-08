package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class ic_filled_bell extends c {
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
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -16.0f, 0.0f, 1.0f, -172.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 88.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 72.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 16.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray5);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-526345);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(44.0f, 0.0f);
        pathInstancePath.cubicTo(46.20914f, 0.0f, 48.0f, 1.7908609f, 48.0f, 4.0f);
        pathInstancePath.lineTo(48.0f, 44.0f);
        pathInstancePath.cubicTo(48.0f, 46.20914f, 46.20914f, 48.0f, 44.0f, 48.0f);
        pathInstancePath.lineTo(4.0f, 48.0f);
        pathInstancePath.cubicTo(1.7908609f, 48.0f, 0.0f, 46.20914f, 0.0f, 44.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-15683841);
        float[] matrixFloatArray6 = c.setMatrixFloatArray(matrixFloatArray5, 1.0f, 0.0f, 8.0f, 0.0f, 1.0f, 8.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray6);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.75f, 26.5f);
        pathInstancePath2.lineTo(7.483383f, 26.5f);
        pathInstancePath2.cubicTo(7.217157f, 26.5f, 6.957885f, 26.414997f, 6.7433343f, 26.257376f);
        pathInstancePath2.cubicTo(6.1870003f, 25.848658f, 6.0673337f, 25.06633f, 6.476052f, 24.509995f);
        pathInstancePath2.lineTo(6.476016f, 24.50997f);
        pathInstancePath2.cubicTo(7.825339f, 22.673313f, 8.5f, 20.836657f, 8.5f, 19.0f);
        pathInstancePath2.lineTo(8.5f, 14.0f);
        pathInstancePath2.cubicTo(8.5f, 10.72167f, 10.60339f, 7.934613f, 13.5342455f, 6.914754f);
        pathInstancePath2.cubicTo(13.511722f, 6.7798533f, 13.5f, 6.6412954f, 13.5f, 6.5f);
        pathInstancePath2.cubicTo(13.5f, 5.119288f, 14.619288f, 4.0f, 16.0f, 4.0f);
        pathInstancePath2.cubicTo(17.380713f, 4.0f, 18.5f, 5.119288f, 18.5f, 6.5f);
        pathInstancePath2.cubicTo(18.5f, 6.6412954f, 18.488277f, 6.7798533f, 18.465754f, 6.914754f);
        pathInstancePath2.cubicTo(21.39661f, 7.934613f, 23.5f, 10.72167f, 23.5f, 14.0f);
        pathInstancePath2.lineTo(23.5f, 19.0f);
        pathInstancePath2.cubicTo(23.5f, 20.836636f, 24.174646f, 22.673273f, 25.52394f, 24.509909f);
        pathInstancePath2.cubicTo(25.68157f, 24.724472f, 25.766575f, 24.983759f, 25.766575f, 25.25f);
        pathInstancePath2.cubicTo(25.766575f, 25.940376f, 25.206917f, 26.500036f, 24.51654f, 26.500036f);
        pathInstancePath2.lineTo(17.25f, 26.5f);
        pathInstancePath2.lineTo(17.25f, 26.75f);
        pathInstancePath2.cubicTo(17.25f, 27.440355f, 16.690355f, 28.0f, 16.0f, 28.0f);
        pathInstancePath2.cubicTo(15.309644f, 28.0f, 14.75f, 27.440355f, 14.75f, 26.75f);
        pathInstancePath2.lineTo(14.75f, 26.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
