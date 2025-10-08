package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_delete_on extends c {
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
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.5f, 15.0f);
        pathInstancePath.lineTo(46.5f, 15.0f);
        pathInstancePath.lineTo(7.5f, 15.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.235294f, 19.500006f);
        pathInstancePath.lineTo(43.832214f, 60.352333f);
        pathInstancePath.cubicTo(43.645664f, 63.52371f, 41.01943f, 66.0f, 37.84257f, 66.0f);
        pathInstancePath.lineTo(16.15743f, 66.0f);
        pathInstancePath.cubicTo(12.980573f, 66.0f, 10.354336f, 63.52371f, 10.167784f, 60.352333f);
        pathInstancePath.lineTo(7.764706f, 19.500006f);
        pathInstancePath.lineTo(46.235294f, 19.500006f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.0f, 26.999945f);
        pathInstancePath.lineTo(19.5f, 53.99998f);
        pathInstancePath.lineTo(24.0f, 53.99998f);
        pathInstancePath.lineTo(22.800001f, 26.999945f);
        pathInstancePath.lineTo(18.0f, 26.999945f);
        pathInstancePath.close();
        pathInstancePath.moveTo(31.5f, 26.999945f);
        pathInstancePath.lineTo(30.0f, 53.99998f);
        pathInstancePath.lineTo(34.5f, 53.99998f);
        pathInstancePath.lineTo(36.0f, 26.999945f);
        pathInstancePath.lineTo(31.5f, 26.999945f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.9848077f, -0.17364818f, 2.2268772f, 0.17364818f, 0.9848077f, -4.7796535f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(4.429283f, 11.836774f);
        pathInstancePath2.lineTo(52.429283f, 11.836774f);
        pathInstancePath2.cubicTo(53.25771f, 11.836774f, 53.929283f, 12.508347f, 53.929283f, 13.336774f);
        pathInstancePath2.lineTo(53.929283f, 16.33678f);
        pathInstancePath2.lineTo(2.9292831f, 16.33678f);
        pathInstancePath2.lineTo(2.9292831f, 13.336774f);
        pathInstancePath2.cubicTo(2.9292831f, 12.508347f, 3.6008558f, 11.836774f, 4.429283f, 11.836774f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(22.429283f, 4.336876f);
        pathInstancePath2.lineTo(34.429283f, 4.336876f);
        pathInstancePath2.cubicTo(35.25771f, 4.336876f, 35.929283f, 5.0084486f, 35.929283f, 5.836876f);
        pathInstancePath2.lineTo(35.929283f, 8.836774f);
        pathInstancePath2.lineTo(20.929283f, 8.836774f);
        pathInstancePath2.lineTo(20.929283f, 5.836876f);
        pathInstancePath2.cubicTo(20.929283f, 5.0084486f, 21.600857f, 4.336876f, 22.429283f, 4.336876f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
