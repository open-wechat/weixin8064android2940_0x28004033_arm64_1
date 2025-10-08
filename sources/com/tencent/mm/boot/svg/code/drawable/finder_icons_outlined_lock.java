package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_lock extends c {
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
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.799999f, 7.0f);
        pathInstancePath.lineTo(10.799999f, 4.0f);
        pathInstancePath.cubicTo(10.799997f, 2.4535997f, 9.546394f, 1.199997f, 8.0f, 1.199997f);
        pathInstancePath.cubicTo(6.4535995f, 1.199997f, 5.199997f, 2.4535997f, 5.199997f, 4.0f);
        pathInstancePath.lineTo(5.2000003f, 7.0f);
        pathInstancePath.lineTo(10.799999f, 7.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.8f, 8.2f);
        pathInstancePath.lineTo(1.2f, 8.2f);
        pathInstancePath.lineTo(1.2f, 18.8f);
        pathInstancePath.lineTo(14.8f, 18.8f);
        pathInstancePath.lineTo(14.8f, 8.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(8.0f, 11.0f);
        pathInstancePath.cubicTo(8.828427f, 11.0f, 9.5f, 11.671573f, 9.5f, 12.5f);
        pathInstancePath.cubicTo(9.5f, 13.115096f, 9.129771f, 13.64372f, 8.599999f, 13.875187f);
        pathInstancePath.lineTo(8.599999f, 16.0f);
        pathInstancePath.lineTo(7.3999996f, 16.0f);
        pathInstancePath.lineTo(7.3999996f, 13.875187f);
        pathInstancePath.cubicTo(6.8702283f, 13.64372f, 6.5f, 13.115095f, 6.5f, 12.5f);
        pathInstancePath.cubicTo(6.5f, 11.671573f, 7.1715727f, 11.0f, 8.0f, 11.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(4.0f, 4.0f);
        pathInstancePath.cubicTo(4.0f, 1.790861f, 5.790861f, 0.0f, 8.0f, 0.0f);
        pathInstancePath.cubicTo(10.209139f, 0.0f, 12.0f, 1.790861f, 12.0f, 4.0f);
        pathInstancePath.lineTo(12.0f, 7.0f);
        pathInstancePath.lineTo(14.999128f, 7.0f);
        pathInstancePath.cubicTo(15.551894f, 7.0f, 16.0f, 7.4474893f, 16.0f, 7.9985023f);
        pathInstancePath.lineTo(16.0f, 19.001497f);
        pathInstancePath.cubicTo(16.0f, 19.552956f, 15.555369f, 20.0f, 14.999128f, 20.0f);
        pathInstancePath.lineTo(1.0008717f, 20.0f);
        pathInstancePath.cubicTo(0.4481055f, 20.0f, 0.0f, 19.552511f, 0.0f, 19.001497f);
        pathInstancePath.lineTo(0.0f, 7.9985023f);
        pathInstancePath.cubicTo(0.0f, 7.447045f, 0.44463086f, 7.0f, 1.0008717f, 7.0f);
        pathInstancePath.lineTo(4.0f, 7.0f);
        pathInstancePath.lineTo(4.0f, 4.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
