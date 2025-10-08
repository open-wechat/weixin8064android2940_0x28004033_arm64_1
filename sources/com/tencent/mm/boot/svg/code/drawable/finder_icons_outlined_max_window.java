package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_max_window extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(18.0f, 14.0f);
        pathInstancePath.lineTo(18.0f, 18.0f);
        pathInstancePath.cubicTo(18.0f, 18.552284f, 17.552284f, 19.0f, 17.0f, 19.0f);
        pathInstancePath.lineTo(13.0f, 19.0f);
        pathInstancePath.lineTo(13.0f, 17.8f);
        pathInstancePath.lineTo(16.8f, 17.8f);
        pathInstancePath.lineTo(16.8f, 14.0f);
        pathInstancePath.lineTo(18.0f, 14.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.0f, 1.0f);
        pathInstancePath.lineTo(5.0f, 2.2f);
        pathInstancePath.lineTo(1.2f, 2.2f);
        pathInstancePath.lineTo(1.2f, 6.0f);
        pathInstancePath.lineTo(0.0f, 6.0f);
        pathInstancePath.lineTo(0.0f, 2.0f);
        pathInstancePath.cubicTo(0.0f, 1.4477153f, 0.44771525f, 1.0f, 1.0f, 1.0f);
        pathInstancePath.lineTo(5.0f, 1.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.796854f, 3.0456264f);
        pathInstancePath.lineTo(11.32492f, 8.517561f);
        pathInstancePath.lineTo(10.476392f, 7.6690326f);
        pathInstancePath.lineTo(15.948318f, 2.1971068f);
        pathInstancePath.lineTo(12.996855f, 2.1971068f);
        pathInstancePath.lineTo(12.996855f, 0.9971068f);
        pathInstancePath.lineTo(16.996855f, 0.9971068f);
        pathInstancePath.cubicTo(17.549139f, 0.9971068f, 17.996855f, 1.4448221f, 17.996855f, 1.9971068f);
        pathInstancePath.lineTo(17.996855f, 5.997107f);
        pathInstancePath.lineTo(16.796854f, 5.997107f);
        pathInstancePath.lineTo(16.796854f, 3.0456264f);
        pathInstancePath.close();
        pathInstancePath.moveTo(1.2031456f, 16.954374f);
        pathInstancePath.lineTo(6.67508f, 11.482439f);
        pathInstancePath.lineTo(7.523608f, 12.330968f);
        pathInstancePath.lineTo(2.0516825f, 17.802893f);
        pathInstancePath.lineTo(5.0031457f, 17.802893f);
        pathInstancePath.lineTo(5.0031457f, 19.002893f);
        pathInstancePath.lineTo(1.0031456f, 19.002893f);
        pathInstancePath.cubicTo(0.45086086f, 19.002893f, 0.0031455979f, 18.555178f, 0.0031455979f, 18.002893f);
        pathInstancePath.lineTo(0.0031455979f, 14.002893f);
        pathInstancePath.lineTo(1.2031456f, 14.002893f);
        pathInstancePath.lineTo(1.2031456f, 16.954374f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
