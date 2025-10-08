package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_icon_simple_dark extends c {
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 8.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(16.0f, 0.0f);
        pathInstancePath.lineTo(24.0f, 8.0f);
        pathInstancePath.lineTo(23.999863f, 1.0494322f);
        pathInstancePath.cubicTo(23.999954f, 1.0551661f, 24.0f, 1.060911f, 24.0f, 1.0666667f);
        pathInstancePath.lineTo(24.0f, 30.933332f);
        pathInstancePath.cubicTo(24.0f, 31.522438f, 23.522438f, 32.0f, 22.933332f, 32.0f);
        pathInstancePath.lineTo(1.0666667f, 32.0f);
        pathInstancePath.cubicTo(0.47756293f, 32.0f, 2.1650613E-15f, 31.522438f, 0.0f, 30.933332f);
        pathInstancePath.lineTo(0.0f, 1.0666667f);
        pathInstancePath.cubicTo(-7.2144403E-17f, 0.47756293f, 0.47756293f, 1.082166E-16f, 1.0666667f, 0.0f);
        pathInstancePath.lineTo(16.0f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(218103807);
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(16.0f, 0.0f);
        pathInstancePath2.lineTo(24.0f, 8.0f);
        pathInstancePath2.lineTo(23.999863f, 1.0494322f);
        pathInstancePath2.cubicTo(23.999954f, 1.0551661f, 24.0f, 1.060911f, 24.0f, 1.0666667f);
        pathInstancePath2.lineTo(24.0f, 30.933332f);
        pathInstancePath2.cubicTo(24.0f, 31.522438f, 23.522438f, 32.0f, 22.933332f, 32.0f);
        pathInstancePath2.lineTo(1.0666667f, 32.0f);
        pathInstancePath2.cubicTo(0.47756293f, 32.0f, 2.1650613E-15f, 31.522438f, 0.0f, 30.933332f);
        pathInstancePath2.lineTo(0.0f, 1.0666667f);
        pathInstancePath2.cubicTo(-7.2144403E-17f, 0.47756293f, 0.47756293f, 1.082166E-16f, 1.0666667f, 0.0f);
        pathInstancePath2.lineTo(16.0f, 0.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint7.setColor(-1);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(24.0f, 8.0f);
        pathInstancePath3.lineTo(17.066668f, 8.0f);
        pathInstancePath3.cubicTo(16.477562f, 8.0f, 16.0f, 7.522437f, 16.0f, 6.9333334f);
        pathInstancePath3.lineTo(16.0f, 0.0f);
        pathInstancePath3.lineTo(16.0f, 0.0f);
        pathInstancePath3.lineTo(24.0f, 8.0f);
        pathInstancePath3.close();
        canvas.saveLayerAlpha(null, 25, 31);
        Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint7, looper);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint8);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
