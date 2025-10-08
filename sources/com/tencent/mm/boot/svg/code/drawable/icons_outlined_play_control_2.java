package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_play_control_2 extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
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
        paintInstancePaint3.setColor(-436207616);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 0.0f, 22.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.0f, 2.0f);
        pathInstancePath.cubicTo(15.522847f, 2.0f, 20.0f, 6.4771523f, 20.0f, 12.0f);
        pathInstancePath.cubicTo(20.0f, 17.522848f, 15.522847f, 22.0f, 10.0f, 22.0f);
        pathInstancePath.cubicTo(4.4771523f, 22.0f, 0.0f, 17.522848f, 0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 6.4771523f, 4.4771523f, 2.0f, 10.0f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 3.2f);
        pathInstancePath.cubicTo(5.139894f, 3.2f, 1.2f, 7.139894f, 1.2f, 12.0f);
        pathInstancePath.cubicTo(1.2f, 16.860106f, 5.139894f, 20.8f, 10.0f, 20.8f);
        pathInstancePath.cubicTo(14.8601055f, 20.8f, 18.8f, 16.860106f, 18.8f, 12.0f);
        pathInstancePath.cubicTo(18.8f, 7.139894f, 14.8601055f, 3.2f, 10.0f, 3.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 7.5f, 0.0f, 1.0f, 7.805963f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.133743f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.24101035f, 0.41291845f);
        pathInstancePath2.cubicTo(0.08499616f, 0.60795593f, 0.0f, 0.8502805f, 0.0f, 1.1000406f);
        pathInstancePath2.lineTo(0.0f, 7.019416f);
        pathInstancePath2.cubicTo(0.0f, 7.626929f, 0.49248677f, 8.119415f, 1.1f, 8.119415f);
        pathInstancePath2.cubicTo(1.3497972f, 8.119415f, 1.5921558f, 8.034394f, 1.787207f, 7.8783374f);
        pathInstancePath2.lineTo(5.194002f, 5.152625f);
        pathInstancePath2.cubicTo(5.797745f, 4.669582f, 5.8955913f, 3.7885678f, 5.412548f, 3.184825f);
        pathInstancePath2.cubicTo(5.34796f, 3.1040976f, 5.274628f, 3.030773f, 5.1938944f, 2.9661925f);
        pathInstancePath2.lineTo(1.7871221f, 0.24105088f);
        pathInstancePath2.cubicTo(1.3466014f, -0.11132995f, 0.7182744f, -0.07015223f, 0.32692236f, 0.31736487f);
        pathInstancePath2.lineTo(0.24101035f, 0.41291845f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(1.2f, 6.810794f);
        pathInstancePath2.lineTo(1.2f, 1.307794f);
        pathInstancePath2.lineTo(4.4443064f, 3.9032722f);
        pathInstancePath2.lineTo(4.4755425f, 3.9345052f);
        pathInstancePath2.lineTo(4.507074f, 3.9902363f);
        pathInstancePath2.cubicTo(4.536067f, 4.068824f, 4.513321f, 4.1604147f, 4.444322f, 4.2156196f);
        pathInstancePath2.lineTo(1.2f, 6.810794f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(4.6289945f, 0.9370796f);
        pathInstancePath3.lineTo(5.3785825f, 0.0f);
        pathInstancePath3.lineTo(9.253894f, 3.0999355f);
        pathInstancePath3.cubicTo(9.334628f, 3.164516f, 9.40796f, 3.2378404f, 9.4725485f, 3.318568f);
        pathInstancePath3.cubicTo(9.925402f, 3.8845768f, 9.867707f, 4.694281f, 9.361258f, 5.1912985f);
        pathInstancePath3.lineTo(9.254003f, 5.286368f);
        pathInstancePath3.lineTo(5.378704f, 8.386921f);
        pathInstancePath3.lineTo(4.6289945f, 7.449915f);
        pathInstancePath3.lineTo(8.504322f, 4.3493624f);
        pathInstancePath3.cubicTo(8.59057f, 4.2803564f, 8.604548f, 4.154497f, 8.5355425f, 4.0682483f);
        pathInstancePath3.lineTo(8.504307f, 4.037015f);
        pathInstancePath3.lineTo(4.6289945f, 0.9370796f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
