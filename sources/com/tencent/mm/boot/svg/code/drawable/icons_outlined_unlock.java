package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_unlock extends c {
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-436207616);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(14.8f, 9.0f);
        pathInstancePath.lineTo(14.8f, 6.0f);
        pathInstancePath.cubicTo(14.8f, 3.790861f, 16.59086f, 2.0f, 18.8f, 2.0f);
        pathInstancePath.cubicTo(21.009138f, 2.0f, 22.8f, 3.790861f, 22.8f, 6.0f);
        pathInstancePath.lineTo(22.8f, 9.0f);
        pathInstancePath.lineTo(21.599998f, 9.0f);
        pathInstancePath.lineTo(21.599998f, 6.0f);
        pathInstancePath.cubicTo(21.599997f, 4.4535995f, 20.346394f, 3.199997f, 18.799997f, 3.199997f);
        pathInstancePath.cubicTo(17.2536f, 3.199997f, 15.999997f, 4.4535995f, 15.999997f, 5.9999967f);
        pathInstancePath.lineTo(16.0f, 9.0f);
        pathInstancePath.lineTo(18.999128f, 9.0f);
        pathInstancePath.cubicTo(19.551895f, 9.0f, 20.0f, 9.44749f, 20.0f, 9.998503f);
        pathInstancePath.lineTo(20.0f, 21.001497f);
        pathInstancePath.cubicTo(20.0f, 21.552956f, 19.555368f, 22.0f, 18.999128f, 22.0f);
        pathInstancePath.lineTo(5.0008717f, 22.0f);
        pathInstancePath.cubicTo(4.4481053f, 22.0f, 4.0f, 21.552511f, 4.0f, 21.001497f);
        pathInstancePath.lineTo(4.0f, 9.998503f);
        pathInstancePath.cubicTo(4.0f, 9.447044f, 4.4446306f, 9.0f, 5.0008717f, 9.0f);
        pathInstancePath.lineTo(14.8f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.2f, 10.2f);
        pathInstancePath.lineTo(5.2f, 20.8f);
        pathInstancePath.lineTo(18.8f, 20.8f);
        pathInstancePath.lineTo(18.8f, 10.2f);
        pathInstancePath.lineTo(5.2f, 10.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(11.4f, 15.875187f);
        pathInstancePath.cubicTo(10.870229f, 15.64372f, 10.5f, 15.115095f, 10.5f, 14.5f);
        pathInstancePath.cubicTo(10.5f, 13.671573f, 11.171573f, 13.0f, 12.0f, 13.0f);
        pathInstancePath.cubicTo(12.828427f, 13.0f, 13.5f, 13.671573f, 13.5f, 14.5f);
        pathInstancePath.cubicTo(13.5f, 15.115096f, 13.129771f, 15.64372f, 12.599999f, 15.875187f);
        pathInstancePath.lineTo(12.599999f, 18.0f);
        pathInstancePath.lineTo(11.4f, 18.0f);
        pathInstancePath.lineTo(11.4f, 15.875187f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
