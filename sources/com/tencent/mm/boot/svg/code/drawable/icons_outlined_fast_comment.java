package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_fast_comment extends c {
    private final int width = 25;
    private final int height = 25;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 25;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.467348f, 0.0f, 1.0f, 0.595203f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.502944f, 17.8f);
        pathInstancePath.lineTo(20.5f, 17.8f);
        pathInstancePath.cubicTo(20.665686f, 17.8f, 20.8f, 17.665686f, 20.8f, 17.5f);
        pathInstancePath.lineTo(20.8f, 5.5f);
        pathInstancePath.cubicTo(20.8f, 5.3343143f, 20.665686f, 5.2f, 20.5f, 5.2f);
        pathInstancePath.lineTo(3.5f, 5.2f);
        pathInstancePath.cubicTo(3.3343146f, 5.2f, 3.2f, 5.3343143f, 3.2f, 5.5f);
        pathInstancePath.lineTo(3.2f, 17.5f);
        pathInstancePath.cubicTo(3.2f, 17.665686f, 3.3343146f, 17.8f, 3.5f, 17.8f);
        pathInstancePath.lineTo(8.2f, 17.8f);
        pathInstancePath.lineTo(8.2f, 20.102943f);
        pathInstancePath.lineTo(10.502944f, 17.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.0f, 19.0f);
        pathInstancePath.lineTo(8.707107f, 21.292892f);
        pathInstancePath.cubicTo(8.316583f, 21.683418f, 7.6834173f, 21.683418f, 7.2928934f, 21.292892f);
        pathInstancePath.cubicTo(7.1053567f, 21.105356f, 7.0f, 20.851004f, 7.0f, 20.585787f);
        pathInstancePath.lineTo(7.0f, 19.0f);
        pathInstancePath.lineTo(3.5f, 19.0f);
        pathInstancePath.cubicTo(2.671573f, 19.0f, 2.0f, 18.328426f, 2.0f, 17.5f);
        pathInstancePath.lineTo(2.0f, 5.5f);
        pathInstancePath.cubicTo(2.0f, 4.6715727f, 2.671573f, 4.0f, 3.5f, 4.0f);
        pathInstancePath.lineTo(20.5f, 4.0f);
        pathInstancePath.cubicTo(21.328426f, 4.0f, 22.0f, 4.6715727f, 22.0f, 5.5f);
        pathInstancePath.lineTo(22.0f, 17.5f);
        pathInstancePath.cubicTo(22.0f, 18.328426f, 21.328426f, 19.0f, 20.5f, 19.0f);
        pathInstancePath.lineTo(11.0f, 19.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-15198184);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.0f, 8.082094f);
        pathInstancePath2.lineTo(18.0f, 8.082094f);
        pathInstancePath2.lineTo(18.0f, 9.282094f);
        pathInstancePath2.lineTo(6.0f, 9.282094f);
        pathInstancePath2.lineTo(6.0f, 8.082094f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-15198184);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(6.0f, 11.038452f);
        pathInstancePath3.lineTo(14.007202f, 11.038452f);
        pathInstancePath3.lineTo(14.007202f, 12.238452f);
        pathInstancePath3.lineTo(6.0f, 12.238452f);
        pathInstancePath3.lineTo(6.0f, 11.038452f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
