package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class websearch_icon_product extends c {
    private final int width = 12;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 12;
        }
        if (i16 == 1) {
            return 16;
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
        paintInstancePaint3.setColor(-5066062);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -396.0f, 0.0f, 1.0f, -671.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 66.0f, 0.0f, 1.0f, 602.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 327.0f, 0.0f, 1.0f, 68.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray4 = c.setMatrixFloatArray(matrixFloatArray3, 1.0f, 0.0f, 3.0f, 0.0f, 1.0f, 1.5f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray4);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.9f, 4.65f);
        pathInstancePath.lineTo(0.9f, 13.506087f);
        pathInstancePath.cubicTo(0.9f, 13.833202f, 1.1669413f, 14.1f, 1.4955453f, 14.1f);
        pathInstancePath.lineTo(10.504455f, 14.1f);
        pathInstancePath.cubicTo(10.832851f, 14.1f, 11.1f, 13.833303f, 11.1f, 13.506087f);
        pathInstancePath.lineTo(11.1f, 4.65f);
        pathInstancePath.lineTo(0.9f, 4.65f);
        pathInstancePath.close();
        pathInstancePath.moveTo(0.0f, 4.505613f);
        pathInstancePath.cubicTo(0.0f, 4.0882993f, 0.33347315f, 3.75f, 0.75065374f, 3.75f);
        pathInstancePath.lineTo(11.249347f, 3.75f);
        pathInstancePath.cubicTo(11.663921f, 3.75f, 12.0f, 4.08669f, 12.0f, 4.505613f);
        pathInstancePath.lineTo(12.0f, 13.506087f);
        pathInstancePath.cubicTo(12.0f, 14.331152f, 11.329115f, 15.0f, 10.504455f, 15.0f);
        pathInstancePath.lineTo(1.4955453f, 15.0f);
        pathInstancePath.cubicTo(0.6695784f, 15.0f, 0.0f, 14.329952f, 0.0f, 13.506087f);
        pathInstancePath.lineTo(0.0f, 4.505613f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(3.0f, 3.0f);
        pathInstancePath2.cubicTo(3.0f, 1.3431457f, 4.343146f, 0.0f, 6.0f, 0.0f);
        pathInstancePath2.cubicTo(7.656854f, 0.0f, 9.0f, 1.3431457f, 9.0f, 3.0f);
        pathInstancePath2.lineTo(8.999999f, 6.75f);
        pathInstancePath2.lineTo(8.099999f, 6.75f);
        pathInstancePath2.lineTo(8.099999f, 3.0f);
        pathInstancePath2.cubicTo(8.0999975f, 1.8401997f, 7.1597958f, 0.8999977f, 5.9999976f, 0.8999977f);
        pathInstancePath2.cubicTo(4.8402f, 0.8999977f, 3.8999977f, 1.8401997f, 3.8999977f, 2.9999976f);
        pathInstancePath2.lineTo(3.9f, 6.75f);
        pathInstancePath2.lineTo(3.0f, 6.75f);
        pathInstancePath2.lineTo(3.0f, 3.0f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
