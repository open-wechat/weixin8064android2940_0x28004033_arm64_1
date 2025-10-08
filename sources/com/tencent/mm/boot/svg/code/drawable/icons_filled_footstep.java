package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_footstep extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 0.98162717f, 0.190809f, -1.8763187f, -0.190809f, 0.98162717f, 4.5136766f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(22.5f, 6.0f);
        pathInstancePath.cubicTo(24.985281f, 6.0f, 27.0f, 8.686291f, 27.0f, 12.0f);
        pathInstancePath.cubicTo(27.0f, 15.313709f, 24.985281f, 18.0f, 22.5f, 18.0f);
        pathInstancePath.cubicTo(20.014719f, 18.0f, 18.0f, 15.313709f, 18.0f, 12.0f);
        pathInstancePath.cubicTo(18.0f, 8.686291f, 20.014719f, 6.0f, 22.5f, 6.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.9986295f, 0.052335955f, -0.59747905f, -0.052335955f, 0.9986295f, 1.7831956f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(33.75f, 7.5f);
        pathInstancePath2.cubicTo(35.821068f, 7.5f, 37.5f, 9.649033f, 37.5f, 12.3f);
        pathInstancePath2.cubicTo(37.5f, 14.950968f, 35.821068f, 17.1f, 33.75f, 17.1f);
        pathInstancePath2.cubicTo(31.678932f, 17.1f, 30.0f, 14.950968f, 30.0f, 12.3f);
        pathInstancePath2.cubicTo(30.0f, 9.649033f, 31.678932f, 7.5f, 33.75f, 7.5f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(42.0f, 11.25f);
        pathInstancePath3.cubicTo(43.656853f, 11.25f, 45.0f, 12.928932f, 45.0f, 15.0f);
        pathInstancePath3.cubicTo(45.0f, 17.071068f, 43.656853f, 18.75f, 42.0f, 18.75f);
        pathInstancePath3.cubicTo(40.343147f, 18.75f, 39.0f, 17.071068f, 39.0f, 15.0f);
        pathInstancePath3.cubicTo(39.0f, 12.928932f, 40.343147f, 11.25f, 42.0f, 11.25f);
        pathInstancePath3.close();
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(48.75f, 15.0f);
        pathInstancePath4.cubicTo(49.99264f, 15.0f, 51.0f, 16.343145f, 51.0f, 18.0f);
        pathInstancePath4.cubicTo(51.0f, 19.656855f, 49.99264f, 21.0f, 48.75f, 21.0f);
        pathInstancePath4.cubicTo(47.50736f, 21.0f, 46.5f, 19.656855f, 46.5f, 18.0f);
        pathInstancePath4.cubicTo(46.5f, 16.343145f, 47.50736f, 15.0f, 48.75f, 15.0f);
        pathInstancePath4.close();
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-16777216);
        Path pathInstancePath5 = c.instancePath(looper);
        pathInstancePath5.moveTo(31.13086f, 46.280273f);
        pathInstancePath5.cubicTo(32.26222f, 42.195225f, 29.339392f, 38.728355f, 23.910645f, 34.257202f);
        pathInstancePath5.cubicTo(18.481897f, 29.786047f, 20.38916f, 21.634277f, 28.19458f, 19.817139f);
        pathInstancePath5.cubicTo(36.0f, 18.0f, 52.96387f, 22.421211f, 53.517334f, 36.619263f);
        pathInstancePath5.cubicTo(54.070797f, 50.817314f, 44.246662f, 67.37415f, 34.34871f, 65.9008f);
        pathInstancePath5.cubicTo(24.450758f, 64.42745f, 29.999498f, 50.365322f, 31.13086f, 46.280273f);
        pathInstancePath5.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
        canvas.drawPath(pathInstancePath5, paintInstancePaint7);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
