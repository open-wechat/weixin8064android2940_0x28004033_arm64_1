package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_pay_split_bill extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 15.0f, 0.0f, 1.0f, 9.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(39.0f, 0.0f);
        pathInstancePath.cubicTo(40.656853f, 0.0f, 42.0f, 1.3431457f, 42.0f, 3.0f);
        pathInstancePath.lineTo(42.0f, 51.0f);
        pathInstancePath.cubicTo(42.0f, 52.656853f, 40.656853f, 54.0f, 39.0f, 54.0f);
        pathInstancePath.lineTo(3.0f, 54.0f);
        pathInstancePath.cubicTo(1.3431457f, 54.0f, 0.0f, 52.656853f, 0.0f, 51.0f);
        pathInstancePath.lineTo(0.0f, 3.0f);
        pathInstancePath.cubicTo(0.0f, 1.3431457f, 1.3431457f, 0.0f, 3.0f, 0.0f);
        pathInstancePath.lineTo(39.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(38.4f, 3.6f);
        pathInstancePath.lineTo(3.6f, 3.6f);
        pathInstancePath.lineTo(3.6f, 50.4f);
        pathInstancePath.lineTo(38.4f, 50.4f);
        pathInstancePath.lineTo(38.399f, 29.511f);
        pathInstancePath.lineTo(24.674976f, 44.051704f);
        pathInstancePath.cubicTo(24.643566f, 44.084984f, 24.61142f, 44.117554f, 24.578566f, 44.14939f);
        pathInstancePath.lineTo(24.4779f, 44.24269f);
        pathInstancePath.cubicTo(23.20458f, 45.37111f, 21.257587f, 45.25365f, 20.129166f, 43.98033f);
        pathInstancePath.lineTo(20.129166f, 43.98033f);
        pathInstancePath.lineTo(12.0f, 34.80733f);
        pathInstancePath.lineTo(13.727176f, 33.110573f);
        pathInstancePath.lineTo(22.363054f, 40.08119f);
        pathInstancePath.lineTo(38.399f, 25.682f);
        pathInstancePath.lineTo(38.4f, 3.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.5f, 18.0f);
        pathInstancePath.lineTo(25.5f, 21.6f);
        pathInstancePath.lineTo(7.5f, 21.6f);
        pathInstancePath.lineTo(7.5f, 18.0f);
        pathInstancePath.lineTo(25.5f, 18.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.5f, 9.0f);
        pathInstancePath.lineTo(25.5f, 12.6f);
        pathInstancePath.lineTo(7.5f, 12.6f);
        pathInstancePath.lineTo(7.5f, 9.0f);
        pathInstancePath.lineTo(25.5f, 9.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
