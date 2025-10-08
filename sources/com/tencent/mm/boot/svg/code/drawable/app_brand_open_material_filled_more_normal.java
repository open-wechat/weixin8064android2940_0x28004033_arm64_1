package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_brand_open_material_filled_more_normal extends c {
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
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -343.0f, 0.0f, 1.0f, -36.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 331.0f, 0.0f, 1.0f, 24.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 12.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-526345);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 16.0f);
        pathInstancePath.cubicTo(0.0f, 7.1634436f, 7.1634436f, 0.0f, 16.0f, 0.0f);
        pathInstancePath.lineTo(16.0f, 0.0f);
        pathInstancePath.cubicTo(24.836555f, 0.0f, 32.0f, 7.1634436f, 32.0f, 16.0f);
        pathInstancePath.lineTo(32.0f, 16.0f);
        pathInstancePath.cubicTo(32.0f, 24.836555f, 24.836555f, 32.0f, 16.0f, 32.0f);
        pathInstancePath.lineTo(16.0f, 32.0f);
        pathInstancePath.cubicTo(7.1634436f, 32.0f, 0.0f, 24.836555f, 0.0f, 16.0f);
        pathInstancePath.lineTo(0.0f, 16.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(1275068416);
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 5.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.5833335f, 9.166667f);
        pathInstancePath2.cubicTo(5.5957f, 9.166667f, 6.4166665f, 9.987267f, 6.4166665f, 11.0f);
        pathInstancePath2.cubicTo(6.4166665f, 12.012366f, 5.5957f, 12.833333f, 4.5833335f, 12.833333f);
        pathInstancePath2.cubicTo(3.5709667f, 12.833333f, 2.75f, 12.012366f, 2.75f, 11.0f);
        pathInstancePath2.cubicTo(2.75f, 9.987267f, 3.5709667f, 9.166667f, 4.5833335f, 9.166667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(11.0f, 9.166667f);
        pathInstancePath2.cubicTo(12.012366f, 9.166667f, 12.833333f, 9.987267f, 12.833333f, 11.0f);
        pathInstancePath2.cubicTo(12.833333f, 12.012366f, 12.012366f, 12.833333f, 11.0f, 12.833333f);
        pathInstancePath2.cubicTo(9.987634f, 12.833333f, 9.166667f, 12.012366f, 9.166667f, 11.0f);
        pathInstancePath2.cubicTo(9.166667f, 9.987267f, 9.987634f, 9.166667f, 11.0f, 9.166667f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(17.416666f, 9.166667f);
        pathInstancePath2.cubicTo(18.429033f, 9.166667f, 19.25f, 9.987267f, 19.25f, 11.0f);
        pathInstancePath2.cubicTo(19.25f, 12.012366f, 18.429033f, 12.833333f, 17.416666f, 12.833333f);
        pathInstancePath2.cubicTo(16.4043f, 12.833333f, 15.583333f, 12.012366f, 15.583333f, 11.0f);
        pathInstancePath2.cubicTo(15.583333f, 9.987267f, 16.4043f, 9.166667f, 17.416666f, 9.166667f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
