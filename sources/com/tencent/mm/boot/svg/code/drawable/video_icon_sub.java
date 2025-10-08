package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class video_icon_sub extends c {
    private final int width = 42;
    private final int height = 27;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 42;
        }
        if (i16 == 1) {
            return 27;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.5f);
        pathInstancePath.lineTo(26.0f, 0.5f);
        pathInstancePath.lineTo(26.0f, 24.5f);
        pathInstancePath.lineTo(0.0f, 24.5f);
        pathInstancePath.lineTo(0.0f, 0.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(2.0f, 2.5f);
        pathInstancePath.lineTo(2.0f, 22.5f);
        pathInstancePath.lineTo(24.0f, 22.5f);
        pathInstancePath.lineTo(24.0f, 2.5f);
        pathInstancePath.lineTo(2.0f, 2.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 27.363636f, 0.0f, 1.0f, 1.090909f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(31.008236f, 11.565939f);
        pathInstancePath2.lineTo(31.002834f, 13.579968f);
        pathInstancePath2.lineTo(39.986187f, 19.714403f);
        pathInstancePath2.lineTo(39.997097f, 5.3252935f);
        pathInstancePath2.lineTo(31.008236f, 11.565939f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(29.011042f, 10.51777f);
        pathInstancePath2.lineTo(42.0f, 1.5f);
        pathInstancePath2.lineTo(41.983315f, 23.5f);
        pathInstancePath2.lineTo(29.0f, 14.634123f);
        pathInstancePath2.lineTo(29.011042f, 10.51777f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
