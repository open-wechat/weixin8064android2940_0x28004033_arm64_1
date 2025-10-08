package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_ofd extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 12.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-9132032);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(48.705883f, 0.0f);
        pathInstancePath.lineTo(72.0f, 23.466667f);
        pathInstancePath.lineTo(72.0f, 92.8f);
        pathInstancePath.cubicTo(72.0f, 94.567314f, 70.57784f, 96.0f, 68.82353f, 96.0f);
        pathInstancePath.lineTo(3.1764705f, 96.0f);
        pathInstancePath.cubicTo(1.4221543f, 96.0f, 0.0f, 94.567314f, 0.0f, 92.8f);
        pathInstancePath.lineTo(0.0f, 3.2f);
        pathInstancePath.cubicTo(0.0f, 1.4326888f, 1.4221543f, 0.0f, 3.1764705f, 0.0f);
        pathInstancePath.lineTo(48.705883f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(20.941406f, 67.48125f);
        pathInstancePath2.cubicTo(25.863281f, 67.48125f, 28.957031f, 64.129684f, 28.957031f, 58.750782f);
        pathInstancePath2.cubicTo(28.957031f, 53.371876f, 25.863281f, 50.008595f, 20.941406f, 50.008595f);
        pathInstancePath2.cubicTo(16.007812f, 50.008595f, 12.9140625f, 53.371876f, 12.9140625f, 58.750782f);
        pathInstancePath2.cubicTo(12.9140625f, 64.129684f, 16.007812f, 67.48125f, 20.941406f, 67.48125f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.941406f, 64.90312f);
        pathInstancePath2.cubicTo(17.917969f, 64.90312f, 16.007812f, 62.5125f, 16.007812f, 58.750782f);
        pathInstancePath2.cubicTo(16.007812f, 54.977345f, 17.917969f, 52.58672f, 20.941406f, 52.58672f);
        pathInstancePath2.cubicTo(23.953125f, 52.58672f, 25.875f, 54.977345f, 25.875f, 58.750782f);
        pathInstancePath2.cubicTo(25.875f, 62.5125f, 23.953125f, 64.90312f, 20.941406f, 64.90312f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(34.382812f, 67.2f);
        pathInstancePath2.lineTo(34.382812f, 60.297657f);
        pathInstancePath2.lineTo(41.472656f, 60.297657f);
        pathInstancePath2.lineTo(41.472656f, 57.83672f);
        pathInstancePath2.lineTo(34.382812f, 57.83672f);
        pathInstancePath2.lineTo(34.382812f, 52.844532f);
        pathInstancePath2.lineTo(42.140625f, 52.844532f);
        pathInstancePath2.lineTo(42.140625f, 50.289845f);
        pathInstancePath2.lineTo(31.359375f, 50.289845f);
        pathInstancePath2.lineTo(31.359375f, 67.2f);
        pathInstancePath2.lineTo(34.382812f, 67.2f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(50.507812f, 67.2f);
        pathInstancePath2.cubicTo(55.570312f, 67.2f, 58.546875f, 64.05937f, 58.546875f, 58.703907f);
        pathInstancePath2.cubicTo(58.546875f, 53.34844f, 55.558594f, 50.289845f, 50.507812f, 50.289845f);
        pathInstancePath2.lineTo(44.33203f, 50.289845f);
        pathInstancePath2.lineTo(44.33203f, 67.2f);
        pathInstancePath2.lineTo(50.507812f, 67.2f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(50.191406f, 64.64531f);
        pathInstancePath2.lineTo(47.35547f, 64.64531f);
        pathInstancePath2.lineTo(47.35547f, 52.844532f);
        pathInstancePath2.lineTo(50.191406f, 52.844532f);
        pathInstancePath2.cubicTo(53.566406f, 52.844532f, 55.464844f, 54.93047f, 55.464844f, 58.715626f);
        pathInstancePath2.cubicTo(55.464844f, 62.571095f, 53.589844f, 64.64531f, 50.191406f, 64.64531f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-10643968);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(72.0f, 23.466667f);
        pathInstancePath3.lineTo(51.88235f, 23.466667f);
        pathInstancePath3.cubicTo(50.128036f, 23.466667f, 48.705883f, 22.033978f, 48.705883f, 20.266666f);
        pathInstancePath3.lineTo(48.705883f, 0.0f);
        pathInstancePath3.lineTo(72.0f, 23.466667f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
