package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_half_screen_mode extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 0.5f, 0.0f, 1.0f, 0.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(15.0f, 10.0f);
        pathInstancePath.lineTo(15.0f, 14.166667f);
        pathInstancePath.cubicTo(15.0f, 14.626904f, 14.626904f, 15.0f, 14.166667f, 15.0f);
        pathInstancePath.lineTo(10.0f, 15.0f);
        pathInstancePath.lineTo(10.0f, 13.333333f);
        pathInstancePath.lineTo(13.333333f, 13.333333f);
        pathInstancePath.lineTo(13.333333f, 10.0f);
        pathInstancePath.lineTo(15.0f, 10.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(1.6666666f, 9.998479f);
        pathInstancePath.lineTo(1.6666666f, 13.331813f);
        pathInstancePath.lineTo(5.0f, 13.331813f);
        pathInstancePath.lineTo(5.0f, 14.998479f);
        pathInstancePath.lineTo(0.8333333f, 14.998479f);
        pathInstancePath.cubicTo(0.37309605f, 14.998479f, 0.0f, 14.625383f, 0.0f, 14.165146f);
        pathInstancePath.lineTo(0.0f, 9.998479f);
        pathInstancePath.lineTo(1.6666666f, 9.998479f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.0f, 0.0f);
        pathInstancePath.lineTo(5.0f, 1.6666666f);
        pathInstancePath.lineTo(1.6666666f, 1.6666666f);
        pathInstancePath.lineTo(1.6666666f, 5.0f);
        pathInstancePath.lineTo(0.0f, 5.0f);
        pathInstancePath.lineTo(0.0f, 0.8333333f);
        pathInstancePath.cubicTo(0.0f, 0.37309605f, 0.37309605f, 0.0f, 0.8333333f, 0.0f);
        pathInstancePath.lineTo(5.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.166667f, 0.0f);
        pathInstancePath.cubicTo(14.626904f, 0.0f, 15.0f, 0.37309605f, 15.0f, 0.8333333f);
        pathInstancePath.lineTo(15.0f, 5.0f);
        pathInstancePath.lineTo(13.333333f, 5.0f);
        pathInstancePath.lineTo(13.333333f, 1.6666666f);
        pathInstancePath.lineTo(10.0f, 1.6666666f);
        pathInstancePath.lineTo(10.0f, 0.0f);
        pathInstancePath.lineTo(14.166667f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 2.5f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.7480695f, 2.4274683f);
        pathInstancePath2.lineTo(9.240287f, 5.5658784f);
        pathInstancePath2.cubicTo(9.480046f, 5.7028832f, 9.563344f, 6.008311f, 9.426339f, 6.2480693f);
        pathInstancePath2.cubicTo(9.382045f, 6.325585f, 9.317802f, 6.389827f, 9.240287f, 6.4341216f);
        pathInstancePath2.lineTo(3.7480695f, 9.572532f);
        pathInstancePath2.cubicTo(3.5083108f, 9.709537f, 3.2028835f, 9.626239f, 3.0658784f, 9.386479f);
        pathInstancePath2.cubicTo(3.0227077f, 9.310931f, 3.0f, 9.225424f, 3.0f, 9.138411f);
        pathInstancePath2.lineTo(3.0f, 2.86159f);
        pathInstancePath2.cubicTo(3.0f, 2.5854475f, 3.2238576f, 2.36159f, 3.5f, 2.36159f);
        pathInstancePath2.cubicTo(3.5870135f, 2.36159f, 3.6725206f, 2.3842976f, 3.7480695f, 2.4274683f);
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
