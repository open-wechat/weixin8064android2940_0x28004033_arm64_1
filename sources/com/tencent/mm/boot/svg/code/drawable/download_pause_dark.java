package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class download_pause_dark extends c {
    private final int width = 25;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 25;
        }
        if (i16 == 1) {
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
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -264.0f, 0.0f, 1.0f, -296.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 256.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 264.0f, 0.0f, 1.0f, 36.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray5);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-2130706433);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.0f, 0.0f);
        pathInstancePath.cubicTo(15.522847f, 0.0f, 20.0f, 4.4771523f, 20.0f, 10.0f);
        pathInstancePath.cubicTo(20.0f, 15.522847f, 15.522847f, 20.0f, 10.0f, 20.0f);
        pathInstancePath.cubicTo(4.4771523f, 20.0f, 0.0f, 15.522847f, 0.0f, 10.0f);
        pathInstancePath.cubicTo(0.0f, 4.4771523f, 4.4771523f, 0.0f, 10.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 1.6666666f);
        pathInstancePath.cubicTo(5.397627f, 1.6666666f, 1.6666666f, 5.397627f, 1.6666666f, 10.0f);
        pathInstancePath.cubicTo(1.6666666f, 14.602373f, 5.397627f, 18.333334f, 10.0f, 18.333334f);
        pathInstancePath.cubicTo(14.602373f, 18.333334f, 18.333334f, 14.602373f, 18.333334f, 10.0f);
        pathInstancePath.cubicTo(18.333334f, 5.397627f, 14.602373f, 1.6666666f, 10.0f, 1.6666666f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-855638017);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.000875f, 0.0f);
        pathInstancePath2.cubicTo(15.522847f, 0.0f, 20.0f, 4.4771523f, 20.0f, 10.0f);
        pathInstancePath2.cubicTo(20.0f, 15.522847f, 15.522847f, 20.0f, 10.0f, 20.0f);
        pathInstancePath2.cubicTo(4.528486f, 20.0f, 0.08331788f, 15.605688f, 0.0011576068f, 10.153726f);
        pathInstancePath2.lineTo(8.750172E-4f, 10.133333f);
        pathInstancePath2.cubicTo(8.750172E-4f, 9.673096f, 0.37397105f, 9.3f, 0.83420837f, 9.3f);
        pathInstancePath2.cubicTo(1.2944456f, 9.3f, 1.6675416f, 9.673096f, 1.6675416f, 10.133333f);
        pathInstancePath2.lineTo(1.6658751f, 10.111f);
        pathInstancePath2.lineTo(1.667875f, 10.111f);
        pathInstancePath2.lineTo(1.6704869f, 10.254773f);
        pathInstancePath2.cubicTo(1.8051492f, 14.739277f, 5.4828563f, 18.333334f, 10.0f, 18.333334f);
        pathInstancePath2.cubicTo(14.602373f, 18.333334f, 18.333334f, 14.602373f, 18.333334f, 10.0f);
        pathInstancePath2.cubicTo(18.333334f, 5.3979626f, 14.602917f, 1.6672107f, 10.001006f, 1.6666667f);
        pathInstancePath2.cubicTo(9.5397625f, 1.6666666f, 9.166667f, 1.2935706f, 9.166667f, 0.8333333f);
        pathInstancePath2.cubicTo(9.166667f, 0.37309605f, 9.5397625f, 0.0f, 10.0f, 0.0f);
        pathInstancePath2.lineTo(10.0f, 0.0f);
        pathInstancePath2.lineTo(10.000875f, 0.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-855638017);
        float[] matrixFloatArray6 = c.setMatrixFloatArray(matrixFloatArray5, 1.0f, 0.0f, 6.451329f, 0.0f, 1.0f, 6.496923f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray6);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint6, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(6.4001856f, -4.5474735E-13f);
        pathInstancePath3.lineTo(6.400015f, 8.271f);
        pathInstancePath3.lineTo(8.856973f, 5.815717f);
        pathInstancePath3.lineTo(10.104809f, 7.063553f);
        pathInstancePath3.lineTo(6.1533294f, 11.015032f);
        pathInstancePath3.cubicTo(5.8352556f, 11.333106f, 5.3347573f, 11.3575735f, 4.9886184f, 11.088433f);
        pathInstancePath3.lineTo(4.905494f, 11.015032f);
        pathInstancePath3.lineTo(0.95401496f, 7.063553f);
        pathInstancePath3.lineTo(2.2018504f, 5.815717f);
        pathInstancePath3.lineTo(4.635015f, 8.25f);
        pathInstancePath3.lineTo(4.63548f, -4.5474735E-13f);
        pathInstancePath3.lineTo(6.4001856f, -4.5474735E-13f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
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
