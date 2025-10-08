package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_video_mute_btn_off extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -168.0f, 0.0f, 1.0f, -60.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 168.0f, 0.0f, 1.0f, 60.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 24.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-1);
        paintInstancePaint4.setStrokeWidth(1.5f);
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 3.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.75f, 5.266332f);
        pathInstancePath2.lineTo(0.75f, 12.733709f);
        pathInstancePath2.lineTo(5.1924944f, 12.733709f);
        pathInstancePath2.lineTo(11.25f, 17.016748f);
        pathInstancePath2.lineTo(11.25f, 0.9832927f);
        pathInstancePath2.lineTo(5.1924944f, 5.266332f);
        pathInstancePath2.lineTo(0.75f, 5.266332f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(21.336575f, 12.275914f);
        pathInstancePath3.lineTo(23.49325f, 14.4325905f);
        pathInstancePath3.cubicTo(23.571356f, 14.510695f, 23.571356f, 14.637328f, 23.49325f, 14.715433f);
        pathInstancePath3.lineTo(22.715433f, 15.49325f);
        pathInstancePath3.cubicTo(22.637327f, 15.571355f, 22.510695f, 15.571355f, 22.43259f, 15.49325f);
        pathInstancePath3.lineTo(20.275915f, 13.336575f);
        pathInstancePath3.lineTo(18.119238f, 15.49325f);
        pathInstancePath3.cubicTo(18.041134f, 15.571355f, 17.914501f, 15.571355f, 17.836395f, 15.49325f);
        pathInstancePath3.lineTo(17.058578f, 14.715433f);
        pathInstancePath3.cubicTo(16.980474f, 14.637328f, 16.980474f, 14.510695f, 17.058578f, 14.4325905f);
        pathInstancePath3.lineTo(19.215254f, 12.275914f);
        pathInstancePath3.lineTo(17.058578f, 10.119239f);
        pathInstancePath3.cubicTo(16.980474f, 10.041134f, 16.980474f, 9.914501f, 17.058578f, 9.836396f);
        pathInstancePath3.lineTo(17.836395f, 9.0585785f);
        pathInstancePath3.cubicTo(17.914501f, 8.9804735f, 18.041134f, 8.9804735f, 18.119238f, 9.0585785f);
        pathInstancePath3.lineTo(20.275915f, 11.215254f);
        pathInstancePath3.lineTo(22.43259f, 9.0585785f);
        pathInstancePath3.cubicTo(22.510695f, 8.9804735f, 22.637327f, 8.9804735f, 22.715433f, 9.0585785f);
        pathInstancePath3.lineTo(23.49325f, 9.836396f);
        pathInstancePath3.cubicTo(23.571356f, 9.914501f, 23.571356f, 10.041134f, 23.49325f, 10.119239f);
        pathInstancePath3.lineTo(21.336575f, 12.275914f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
