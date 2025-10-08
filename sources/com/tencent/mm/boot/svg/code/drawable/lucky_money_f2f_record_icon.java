package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class lucky_money_f2f_record_icon extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -257.0f, 0.0f, 1.0f, -307.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 257.0f, 0.0f, 1.0f, 307.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-3232652);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 5.3333335f);
        pathInstancePath.cubicTo(0.0f, 2.3878145f, 2.3878145f, 0.0f, 5.3333335f, 0.0f);
        pathInstancePath.lineTo(42.666668f, 0.0f);
        pathInstancePath.cubicTo(45.612186f, 0.0f, 48.0f, 2.3878145f, 48.0f, 5.3333335f);
        pathInstancePath.lineTo(48.0f, 42.666668f);
        pathInstancePath.cubicTo(48.0f, 45.612186f, 45.612186f, 48.0f, 42.666668f, 48.0f);
        pathInstancePath.lineTo(5.3333335f, 48.0f);
        pathInstancePath.cubicTo(2.3878145f, 48.0f, 0.0f, 45.612186f, 0.0f, 42.666668f);
        pathInstancePath.lineTo(0.0f, 5.3333335f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.822541f, 37.75567f);
        pathInstancePath2.lineTo(14.822541f, 36.495667f);
        pathInstancePath2.lineTo(33.27254f, 36.495667f);
        pathInstancePath2.lineTo(33.27254f, 37.75567f);
        pathInstancePath2.lineTo(36.032543f, 37.75567f);
        pathInstancePath2.lineTo(36.032543f, 16.875668f);
        pathInstancePath2.lineTo(24.692541f, 16.875668f);
        pathInstancePath2.cubicTo(25.082542f, 15.855667f, 25.382542f, 14.805667f, 25.622541f, 13.725667f);
        pathInstancePath2.lineTo(37.442543f, 13.725667f);
        pathInstancePath2.lineTo(37.442543f, 10.995667f);
        pathInstancePath2.lineTo(10.562542f, 10.995667f);
        pathInstancePath2.lineTo(10.562542f, 13.725667f);
        pathInstancePath2.lineTo(22.712542f, 13.725667f);
        pathInstancePath2.cubicTo(22.502542f, 14.805667f, 22.202541f, 15.855667f, 21.812542f, 16.875668f);
        pathInstancePath2.lineTo(12.062542f, 16.875668f);
        pathInstancePath2.lineTo(12.062542f, 37.75567f);
        pathInstancePath2.lineTo(14.822541f, 37.75567f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(18.242542f, 33.855667f);
        pathInstancePath2.lineTo(14.822541f, 33.855667f);
        pathInstancePath2.lineTo(14.822541f, 19.485668f);
        pathInstancePath2.lineTo(18.242542f, 19.485668f);
        pathInstancePath2.lineTo(18.242542f, 33.855667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(33.27254f, 33.855667f);
        pathInstancePath2.lineTo(29.76254f, 33.855667f);
        pathInstancePath2.lineTo(29.76254f, 19.485668f);
        pathInstancePath2.lineTo(33.27254f, 19.485668f);
        pathInstancePath2.lineTo(33.27254f, 33.855667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(27.09254f, 22.605667f);
        pathInstancePath2.lineTo(20.912542f, 22.605667f);
        pathInstancePath2.lineTo(20.912542f, 19.485668f);
        pathInstancePath2.lineTo(27.09254f, 19.485668f);
        pathInstancePath2.lineTo(27.09254f, 22.605667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(27.09254f, 28.185667f);
        pathInstancePath2.lineTo(20.912542f, 28.185667f);
        pathInstancePath2.lineTo(20.912542f, 25.065668f);
        pathInstancePath2.lineTo(27.09254f, 25.065668f);
        pathInstancePath2.lineTo(27.09254f, 28.185667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(27.09254f, 33.855667f);
        pathInstancePath2.lineTo(20.912542f, 33.855667f);
        pathInstancePath2.lineTo(20.912542f, 30.615667f);
        pathInstancePath2.lineTo(27.09254f, 30.615667f);
        pathInstancePath2.lineTo(27.09254f, 33.855667f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
