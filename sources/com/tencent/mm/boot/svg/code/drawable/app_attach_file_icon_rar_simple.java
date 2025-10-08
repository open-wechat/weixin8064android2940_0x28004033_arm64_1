package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_rar_simple extends c {
    private final int width = 40;
    private final int height = 40;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 40;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-7645398);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 8.0f);
        pathInstancePath.lineTo(23.999853f, 0.87259364f);
        pathInstancePath.cubicTo(23.99995f, 0.8780137f, 24.0f, 0.88344556f, 24.0f, 0.8888889f);
        pathInstancePath.lineTo(24.0f, 31.11111f);
        pathInstancePath.cubicTo(24.0f, 31.602032f, 23.602032f, 32.0f, 23.11111f, 32.0f);
        pathInstancePath.lineTo(0.8888889f, 32.0f);
        pathInstancePath.cubicTo(0.3979691f, 32.0f, 5.9309735E-14f, 31.602032f, 5.684342E-14f, 31.11111f);
        pathInstancePath.lineTo(5.684342E-14f, 0.8888889f);
        pathInstancePath.cubicTo(5.67833E-14f, 0.3979691f, 0.3979691f, 5.342697E-16f, 0.8888889f, 0.0f);
        pathInstancePath.lineTo(16.0f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(24.0f, 8.0f);
        pathInstancePath2.lineTo(16.88889f, 8.0f);
        pathInstancePath2.cubicTo(16.397968f, 8.0f, 16.0f, 7.6020308f, 16.0f, 7.111111f);
        pathInstancePath2.lineTo(16.0f, 0.0f);
        pathInstancePath2.lineTo(16.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 8.0f);
        pathInstancePath2.close();
        canvas.saveLayerAlpha(null, 51, 31);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
