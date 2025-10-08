package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_openmsg_regular extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint5.setColor(-1);
        paintInstancePaint5.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(0.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 24.0f);
        pathInstancePath2.lineTo(0.0f, 0.0f);
        pathInstancePath2.close();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        WeChatSVGRenderC2Java.addPath(pathInstancePath, matrixInstanceMatrix, pathInstancePath2, true);
        canvas.clipPath(pathInstancePath);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(14.6378f, 8.41938f);
        pathInstancePath3.cubicTo(14.6042f, 8.41596f, 14.5701f, 8.41421f, 14.5355f, 8.41421f);
        pathInstancePath3.lineTo(9.53553f, 8.41421f);
        pathInstancePath3.lineTo(9.53553f, 9.61421f);
        pathInstancePath3.lineTo(13.5373f, 9.61421f);
        pathInstancePath3.lineTo(8.04021f, 15.1113f);
        pathInstancePath3.lineTo(8.88873f, 15.9598f);
        pathInstancePath3.lineTo(14.3355f, 10.513f);
        pathInstancePath3.lineTo(14.3355f, 14.4142f);
        pathInstancePath3.lineTo(15.5355f, 14.4142f);
        pathInstancePath3.lineTo(15.5355f, 9.41421f);
        pathInstancePath3.cubicTo(15.5355f, 8.89645f, 15.142f, 8.47059f, 14.6378f, 8.41938f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(19.0711f, 4.92892f);
        pathInstancePath4.cubicTo(15.1658f, 1.02367f, 8.83418f, 1.02367f, 4.92893f, 4.92892f);
        pathInstancePath4.cubicTo(1.02369f, 8.83416f, 1.02369f, 15.1658f, 4.92893f, 19.0711f);
        pathInstancePath4.cubicTo(8.83418f, 22.9763f, 15.1658f, 22.9763f, 19.0711f, 19.0711f);
        pathInstancePath4.cubicTo(22.9763f, 15.1658f, 22.9763f, 8.83416f, 19.0711f, 4.92892f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(5.77746f, 18.2225f);
        pathInstancePath4.cubicTo(2.34085f, 14.7859f, 2.34085f, 9.21406f, 5.77746f, 5.77744f);
        pathInstancePath4.cubicTo(9.21407f, 2.34083f, 14.7859f, 2.34083f, 18.2225f, 5.77744f);
        pathInstancePath4.cubicTo(21.6592f, 9.21406f, 21.6592f, 14.7859f, 18.2225f, 18.2225f);
        pathInstancePath4.cubicTo(14.7859f, 21.6591f, 9.21407f, 21.6591f, 5.77746f, 18.2225f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
