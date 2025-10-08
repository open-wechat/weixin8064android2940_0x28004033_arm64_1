package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class download_wait_wifi extends c {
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -300.0f, 0.0f, 1.0f, -360.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 80.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 256.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, -1.0f, -1.2246469E-16f, 336.0f, 1.2246469E-16f, -1.0f, 61.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray4);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(Integer.MIN_VALUE);
            float[] matrixFloatArray5 = c.setMatrixFloatArray(matrixFloatArray4, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 49.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray5);
            canvas.concat(matrixInstanceMatrix);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(24.0f, 26.631578f);
            pathInstancePath2.cubicTo(24.616123f, 26.631578f, 25.173965f, 26.896248f, 25.577976f, 27.324244f);
            pathInstancePath2.lineTo(23.996475f, 29.0f);
            pathInstancePath2.lineTo(22.420134f, 27.326248f);
            pathInstancePath2.lineTo(22.420134f, 27.326248f);
            pathInstancePath2.lineTo(22.52523f, 27.221588f);
            pathInstancePath2.cubicTo(22.918587f, 26.854332f, 23.434767f, 26.631578f, 24.0f, 26.631578f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(24.0f, 23.31579f);
            pathInstancePath2.cubicTo(25.479393f, 23.31579f, 26.818777f, 23.951595f, 27.788511f, 24.979635f);
            pathInstancePath2.lineTo(26.524904f, 26.318941f);
            pathInstancePath2.cubicTo(25.878475f, 25.63406f, 24.98587f, 25.210526f, 24.0f, 25.210526f);
            pathInstancePath2.cubicTo(23.012695f, 25.210526f, 22.118925f, 25.635296f, 21.472273f, 26.321936f);
            pathInstancePath2.lineTo(20.209602f, 24.981636f);
            pathInstancePath2.cubicTo(21.179487f, 23.952421f, 22.51965f, 23.31579f, 24.0f, 23.31579f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(24.0f, 20.0f);
            pathInstancePath2.cubicTo(26.343145f, 20.0f, 28.464466f, 21.007359f, 30.0f, 22.63604f);
            pathInstancePath2.lineTo(28.736841f, 23.97582f);
            pathInstancePath2.cubicTo(27.524578f, 22.69002f, 25.849852f, 21.894737f, 24.0f, 21.894737f);
            pathInstancePath2.cubicTo(22.149677f, 21.894737f, 20.474571f, 22.690424f, 19.262234f, 23.9768f);
            pathInstancePath2.lineTo(18.0f, 22.63604f);
            pathInstancePath2.cubicTo(19.535534f, 21.007359f, 21.656855f, 20.0f, 24.0f, 20.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
            canvas.drawPath(pathInstancePath2, paintInstancePaint3);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
