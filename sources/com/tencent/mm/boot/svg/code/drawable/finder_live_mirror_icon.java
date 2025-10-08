package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;
import x61.a1;

/* loaded from: classes12.dex */
public class finder_live_mirror_icon extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        canvas.saveLayerAlpha(null, a1.CTRL_INDEX, 31);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 0.0f, 47.058353f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(29.991686f, 4.6666665f);
        pathInstancePath.lineTo(29.991686f, 27.333334f);
        pathInstancePath.lineTo(18.4f, 27.333334f);
        pathInstancePath.cubicTo(17.66362f, 27.333334f, 17.066668f, 26.73638f, 17.066668f, 26.0f);
        pathInstancePath.cubicTo(17.066668f, 25.882484f, 17.082203f, 25.765484f, 17.112871f, 25.652039f);
        pathInstancePath.lineTo(22.519642f, 5.6520395f);
        pathInstancePath.cubicTo(22.676844f, 5.0705433f, 23.204401f, 4.6666665f, 23.806772f, 4.6666665f);
        pathInstancePath.lineTo(29.991686f, 4.6666665f);
        pathInstancePath.close();
        pathInstancePath.moveTo(29.991064f, 6.8f);
        pathInstancePath.lineTo(24.418352f, 6.8f);
        pathInstancePath.lineTo(19.443686f, 25.2f);
        pathInstancePath.lineTo(29.991064f, 25.2f);
        pathInstancePath.lineTo(29.991064f, 6.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.666667f, 4.6666665f);
        pathInstancePath2.lineTo(14.666667f, 27.333334f);
        pathInstancePath2.lineTo(3.074981f, 27.333334f);
        pathInstancePath2.cubicTo(2.3386014f, 27.333334f, 1.7416477f, 26.73638f, 1.7416477f, 26.0f);
        pathInstancePath2.cubicTo(1.7416477f, 25.882484f, 1.7571837f, 25.765484f, 1.787852f, 25.652039f);
        pathInstancePath2.lineTo(7.194624f, 5.6520395f);
        pathInstancePath2.cubicTo(7.3518248f, 5.0705433f, 7.8793826f, 4.6666665f, 8.481753f, 4.6666665f);
        pathInstancePath2.lineTo(14.666667f, 4.6666665f);
        pathInstancePath2.lineTo(14.666667f, 4.6666665f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
