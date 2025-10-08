package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class app_attach_file_arrow_down extends c {
    private final int width = 36;
    private final int height = 36;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 36;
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, -6.123234E-17f, -1.0f, 33.0f, -1.0f, 6.123234E-17f, 37.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.0f, -2.2737368E-13f);
        pathInstancePath.lineTo(37.0f, -2.2737368E-13f);
        pathInstancePath.lineTo(37.0f, 30.0f);
        pathInstancePath.lineTo(1.0f, 30.0f);
        pathInstancePath.lineTo(1.0f, -2.2737368E-13f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.684951f, 3.75f);
        pathInstancePath2.lineTo(15.354067f, 7.5f);
        pathInstancePath2.lineTo(10.609327f, 12.348f);
        pathInstancePath2.lineTo(21.433258f, 12.34835f);
        pathInstancePath2.lineTo(21.433258f, 17.65165f);
        pathInstancePath2.lineTo(10.610328f, 17.651f);
        pathInstancePath2.lineTo(15.354067f, 22.5f);
        pathInstancePath2.lineTo(11.684951f, 26.25f);
        pathInstancePath2.lineTo(1.2001371f, 15.534054f);
        pathInstancePath2.cubicTo(0.9097244f, 15.237239f, 0.9097244f, 14.762761f, 1.2001371f, 14.465946f);
        pathInstancePath2.lineTo(4.3467183f, 11.25f);
        pathInstancePath2.lineTo(11.684951f, 3.75f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(29.216629f, 12.34835f);
        pathInstancePath2.lineTo(29.216629f, 17.65165f);
        pathInstancePath2.lineTo(24.027716f, 17.65165f);
        pathInstancePath2.lineTo(24.027716f, 12.34835f);
        pathInstancePath2.lineTo(29.216629f, 12.34835f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(37.0f, 12.34835f);
        pathInstancePath2.lineTo(37.0f, 17.65165f);
        pathInstancePath2.lineTo(31.811087f, 17.65165f);
        pathInstancePath2.lineTo(31.811087f, 12.34835f);
        pathInstancePath2.lineTo(37.0f, 12.34835f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint3);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
