package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class panel_icon_file_explorer extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 192;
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
        paintInstancePaint3.setColor(-13421773);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 48.0f, 0.0f, 1.0f, 48.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 18.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(78.0f, 27.0f);
        pathInstancePath.lineTo(78.0f, 57.0f);
        pathInstancePath.cubicTo(78.0f, 58.656853f, 76.65685f, 60.0f, 75.0f, 60.0f);
        pathInstancePath.lineTo(3.0f, 60.0f);
        pathInstancePath.cubicTo(1.3431457f, 60.0f, 2.0290612E-16f, 58.656853f, 0.0f, 57.0f);
        pathInstancePath.lineTo(0.0f, 27.0f);
        pathInstancePath.lineTo(-1.3322676E-15f, 3.0f);
        pathInstancePath.cubicTo(-1.5351737E-15f, 1.3431457f, 1.3431457f, -3.2483544E-15f, 3.0f, -3.5527137E-15f);
        pathInstancePath.lineTo(25.947657f, 1.0214052E-14f);
        pathInstancePath.cubicTo(26.628872f, 1.06939544E-14f, 27.289803f, 0.23184225f, 27.821741f, 0.6573936f);
        pathInstancePath.lineTo(33.678257f, 5.3426065f);
        pathInstancePath.cubicTo(34.210197f, 5.768158f, 34.871128f, 6.0f, 35.55234f, 6.0f);
        pathInstancePath.lineTo(75.0f, 6.0f);
        pathInstancePath.cubicTo(76.65685f, 6.0f, 78.0f, 7.343146f, 78.0f, 9.0f);
        pathInstancePath.lineTo(78.0f, 27.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(75.0f, 18.802692f);
        pathInstancePath.lineTo(75.0f, 15.0f);
        pathInstancePath.cubicTo(75.0f, 13.343145f, 73.65685f, 12.0f, 72.0f, 12.0f);
        pathInstancePath.lineTo(6.0f, 12.0f);
        pathInstancePath.cubicTo(4.343146f, 12.0f, 3.0f, 13.343145f, 3.0f, 15.0f);
        pathInstancePath.lineTo(3.0f, 18.802692f);
        pathInstancePath.cubicTo(3.8825202f, 18.292183f, 4.9071383f, 18.0f, 6.0f, 18.0f);
        pathInstancePath.lineTo(72.0f, 18.0f);
        pathInstancePath.cubicTo(73.092865f, 18.0f, 74.11748f, 18.292183f, 75.0f, 18.802692f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
