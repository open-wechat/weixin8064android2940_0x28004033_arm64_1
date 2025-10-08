package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class backup_avatar_single_chat extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(looper);
        paintInstancePaint3.setFlags(385);
        paintInstancePaint3.setStyle(Paint.Style.FILL);
        Paint paintInstancePaint4 = c.instancePaint(looper);
        paintInstancePaint4.setFlags(385);
        paintInstancePaint4.setStyle(Paint.Style.STROKE);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint4.setStrokeWidth(1.0f);
        paintInstancePaint4.setStrokeCap(Paint.Cap.BUTT);
        paintInstancePaint4.setStrokeJoin(Paint.Join.MITER);
        paintInstancePaint4.setStrokeMiter(4.0f);
        paintInstancePaint4.setPathEffect(null);
        Path pathInstancePath = c.instancePath(looper);
        c.instancePaint(paintInstancePaint3, looper).setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(40.0f, 0.0f);
        pathInstancePath2.lineTo(40.0f, 40.0f);
        pathInstancePath2.lineTo(0.0f, 40.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16268960);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(0.0f, 4.0f);
        pathInstancePath3.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath3.lineTo(36.0f, 0.0f);
        pathInstancePath3.cubicTo(38.20914f, 0.0f, 40.0f, 1.7908609f, 40.0f, 4.0f);
        pathInstancePath3.lineTo(40.0f, 36.0f);
        pathInstancePath3.cubicTo(40.0f, 38.20914f, 38.20914f, 40.0f, 36.0f, 40.0f);
        pathInstancePath3.lineTo(4.0f, 40.0f);
        pathInstancePath3.cubicTo(1.7908609f, 40.0f, 0.0f, 38.20914f, 0.0f, 36.0f);
        pathInstancePath3.lineTo(0.0f, 4.0f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-1);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(8.33325f, 32.0f);
        pathInstancePath4.cubicTo(7.78097f, 32.0f, 7.33325f, 31.5523f, 7.33325f, 31.0f);
        pathInstancePath4.lineTo(7.33325f, 29.754f);
        pathInstancePath4.cubicTo(7.33325f, 28.8405f, 7.99745f, 27.7759f, 8.81872f, 27.3751f);
        pathInstancePath4.lineTo(16.3659f, 23.6922f);
        pathInstancePath4.cubicTo(17.4604f, 23.1581f, 17.7149f, 21.975f, 16.9245f, 21.0382f);
        pathInstancePath4.lineTo(16.4425f, 20.4669f);
        pathInstancePath4.cubicTo(15.4617f, 19.3044f, 14.6666f, 17.1327f, 14.6666f, 15.6124f);
        pathInstancePath4.lineTo(14.6666f, 13.3328f);
        pathInstancePath4.cubicTo(14.6666f, 10.3876f, 17.0604f, 8.0f, 19.9999f, 8.0f);
        pathInstancePath4.cubicTo(22.9454f, 8.0f, 25.3333f, 10.3906f, 25.3333f, 13.3336f);
        pathInstancePath4.lineTo(25.3333f, 15.6136f);
        pathInstancePath4.cubicTo(25.3333f, 17.1324f, 24.5345f, 19.3105f, 23.5574f, 20.4688f);
        pathInstancePath4.lineTo(23.0753f, 21.0402f);
        pathInstancePath4.cubicTo(22.2893f, 21.9719f, 22.5348f, 23.1579f, 23.634f, 23.694f);
        pathInstancePath4.lineTo(31.1811f, 27.3754f);
        pathInstancePath4.cubicTo(32.0015f, 27.7756f, 32.6666f, 28.8336f, 32.6666f, 29.754f);
        pathInstancePath4.lineTo(32.6666f, 31.0f);
        pathInstancePath4.cubicTo(32.6666f, 31.5523f, 32.2189f, 32.0f, 31.6666f, 32.0f);
        pathInstancePath4.lineTo(8.33325f, 32.0f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
