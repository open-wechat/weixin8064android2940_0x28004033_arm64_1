package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_min_window extends c {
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 0.0f);
        pathInstancePath.lineTo(72.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 72.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.70710677f, -0.70710677f, 35.5717f, 0.70710677f, 0.70710677f, -16.49164f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(38.400127f, 39.172203f);
        pathInstancePath2.lineTo(50.42094f, 51.19302f);
        pathInstancePath2.lineTo(47.23896f, 54.375f);
        pathInstancePath2.lineTo(39.942097f, 47.079018f);
        pathInstancePath2.lineTo(39.94302f, 67.693016f);
        pathInstancePath2.lineTo(35.44302f, 67.693016f);
        pathInstancePath2.lineTo(35.442097f, 47.07702f);
        pathInstancePath2.lineTo(28.147078f, 54.375f);
        pathInstancePath2.lineTo(24.965097f, 51.19302f);
        pathInstancePath2.lineTo(36.985912f, 39.172203f);
        pathInstancePath2.cubicTo(37.37644f, 38.78168f, 38.0096f, 38.78168f, 38.400127f, 39.172203f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(39.94302f, 1.6930195f);
        pathInstancePath2.lineTo(39.942097f, 22.30502f);
        pathInstancePath2.lineTo(47.23896f, 15.011039f);
        pathInstancePath2.lineTo(50.42094f, 18.19302f);
        pathInstancePath2.lineTo(38.400127f, 30.213835f);
        pathInstancePath2.cubicTo(38.0096f, 30.604359f, 37.37644f, 30.604359f, 36.985912f, 30.213835f);
        pathInstancePath2.lineTo(36.985912f, 30.213835f);
        pathInstancePath2.lineTo(24.965097f, 18.19302f);
        pathInstancePath2.lineTo(28.147078f, 15.011039f);
        pathInstancePath2.lineTo(35.442097f, 22.30902f);
        pathInstancePath2.lineTo(35.44302f, 1.6930195f);
        pathInstancePath2.lineTo(39.94302f, 1.6930195f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
