package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_rotate extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 33.0f);
        pathInstancePath.lineTo(42.0f, 33.0f);
        pathInstancePath.cubicTo(43.656853f, 33.0f, 45.0f, 34.343147f, 45.0f, 36.0f);
        pathInstancePath.lineTo(45.0f, 60.0f);
        pathInstancePath.cubicTo(45.0f, 61.656853f, 43.656853f, 63.0f, 42.0f, 63.0f);
        pathInstancePath.lineTo(12.0f, 63.0f);
        pathInstancePath.cubicTo(10.343145f, 63.0f, 9.0f, 61.656853f, 9.0f, 60.0f);
        pathInstancePath.lineTo(9.0f, 36.0f);
        pathInstancePath.cubicTo(9.0f, 34.343147f, 10.343145f, 33.0f, 12.0f, 33.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(15.0f, 39.0f);
        pathInstancePath.lineTo(15.0f, 57.0f);
        pathInstancePath.lineTo(39.0f, 57.0f);
        pathInstancePath.lineTo(39.0f, 39.0f);
        pathInstancePath.lineTo(15.0f, 39.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -1.0f, 0.0f, 96.834526f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(33.0f, 36.0f);
        pathInstancePath2.cubicTo(33.0f, 24.234737f, 41.465797f, 14.446767f, 52.638058f, 12.395418f);
        pathInstancePath2.lineTo(52.638058f, 12.395418f);
        pathInstancePath2.lineTo(47.485283f, 7.2426405f);
        pathInstancePath2.lineTo(51.72792f, 3.0f);
        pathInstancePath2.lineTo(63.395184f, 14.667262f);
        pathInstancePath2.cubicTo(63.980972f, 15.253048f, 63.980972f, 16.202795f, 63.395184f, 16.788582f);
        pathInstancePath2.lineTo(51.72792f, 28.455845f);
        pathInstancePath2.lineTo(47.485283f, 24.213203f);
        pathInstancePath2.lineTo(53.322514f, 18.375973f);
        pathInstancePath2.cubicTo(45.145084f, 20.07356f, 39.0f, 27.319149f, 39.0f, 36.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
