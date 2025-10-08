package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_delete extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                paintInstancePaint3.setColor(-16777216);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(46.235294f, 13.500007f);
                pathInstancePath.lineTo(43.832214f, 54.352333f);
                pathInstancePath.cubicTo(43.645664f, 57.52371f, 41.01943f, 60.0f, 37.84257f, 60.0f);
                pathInstancePath.lineTo(16.15743f, 60.0f);
                pathInstancePath.cubicTo(12.980573f, 60.0f, 10.354336f, 57.52371f, 10.167784f, 54.352333f);
                pathInstancePath.lineTo(7.764706f, 13.500007f);
                pathInstancePath.lineTo(1.5f, 13.500007f);
                pathInstancePath.lineTo(1.5f, 10.5f);
                pathInstancePath.cubicTo(1.5f, 9.671573f, 2.171573f, 9.0f, 3.0f, 9.0f);
                pathInstancePath.lineTo(51.0f, 9.0f);
                pathInstancePath.cubicTo(51.828426f, 9.0f, 52.5f, 9.671573f, 52.5f, 10.5f);
                pathInstancePath.lineTo(52.5f, 13.500007f);
                pathInstancePath.lineTo(46.235294f, 13.500007f);
                pathInstancePath.close();
                pathInstancePath.moveTo(21.0f, 1.5001023f);
                pathInstancePath.lineTo(33.0f, 1.5001023f);
                pathInstancePath.cubicTo(33.828426f, 1.5001023f, 34.5f, 2.1716752f, 34.5f, 3.0001023f);
                pathInstancePath.lineTo(34.5f, 6.0f);
                pathInstancePath.lineTo(19.5f, 6.0f);
                pathInstancePath.lineTo(19.5f, 3.0001023f);
                pathInstancePath.cubicTo(19.5f, 2.1716752f, 20.171574f, 1.5001023f, 21.0f, 1.5001023f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.0f, 20.999945f);
                pathInstancePath.lineTo(19.5f, 47.99998f);
                pathInstancePath.lineTo(24.0f, 47.99998f);
                pathInstancePath.lineTo(22.800001f, 20.999945f);
                pathInstancePath.lineTo(18.0f, 20.999945f);
                pathInstancePath.close();
                pathInstancePath.moveTo(31.5f, 20.999945f);
                pathInstancePath.lineTo(30.0f, 47.99998f);
                pathInstancePath.lineTo(34.5f, 47.99998f);
                pathInstancePath.lineTo(36.0f, 20.999945f);
                pathInstancePath.lineTo(31.5f, 20.999945f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
