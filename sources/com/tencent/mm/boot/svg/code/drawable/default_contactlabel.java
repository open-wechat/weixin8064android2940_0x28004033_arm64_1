package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_contactlabel extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-14187817);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 12.0f);
        pathInstancePath.cubicTo(0.0f, 5.3725824f, 5.3725824f, 0.0f, 12.0f, 0.0f);
        pathInstancePath.lineTo(108.0f, 0.0f);
        pathInstancePath.cubicTo(114.62742f, 0.0f, 120.0f, 5.3725824f, 120.0f, 12.0f);
        pathInstancePath.lineTo(120.0f, 108.0f);
        pathInstancePath.cubicTo(120.0f, 114.62742f, 114.62742f, 120.0f, 108.0f, 120.0f);
        pathInstancePath.lineTo(12.0f, 120.0f);
        pathInstancePath.cubicTo(5.3725824f, 120.0f, 0.0f, 114.62742f, 0.0f, 108.0f);
        pathInstancePath.lineTo(0.0f, 12.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 24.0f, 0.0f, 1.0f, 24.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 7.5f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(2.1213202f, 33.62132f);
        pathInstancePath2.cubicTo(0.94974744f, 32.44975f, 0.94974744f, 30.550253f, 2.1213202f, 29.37868f);
        pathInstancePath2.lineTo(30.62132f, 0.87867963f);
        pathInstancePath2.cubicTo(31.18393f, 0.31607053f, 31.946991f, 3.0425315E-14f, 32.74264f, 2.88658E-14f);
        pathInstancePath2.lineTo(52.5f, -1.7763568E-15f);
        pathInstancePath2.cubicTo(54.156853f, -2.0807161E-15f, 55.5f, 1.3431457f, 55.5f, 3.0f);
        pathInstancePath2.lineTo(55.5f, 22.757359f);
        pathInstancePath2.cubicTo(55.5f, 23.553009f, 55.18393f, 24.31607f, 54.62132f, 24.87868f);
        pathInstancePath2.lineTo(26.12132f, 53.37868f);
        pathInstancePath2.cubicTo(24.949747f, 54.55025f, 23.050253f, 54.55025f, 21.87868f, 53.37868f);
        pathInstancePath2.lineTo(2.1213202f, 33.62132f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(40.5f, 19.5f);
        pathInstancePath2.cubicTo(42.985283f, 19.5f, 45.0f, 17.485281f, 45.0f, 15.0f);
        pathInstancePath2.cubicTo(45.0f, 12.514719f, 42.985283f, 10.5f, 40.5f, 10.5f);
        pathInstancePath2.cubicTo(38.014717f, 10.5f, 36.0f, 12.514719f, 36.0f, 15.0f);
        pathInstancePath2.cubicTo(36.0f, 17.485281f, 38.014717f, 19.5f, 40.5f, 19.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
