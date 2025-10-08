package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_max_window extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
        }
        if (i16 == 2) {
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
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 6.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(54.0f, 42.0f);
            pathInstancePath.lineTo(54.0f, 54.0f);
            pathInstancePath.cubicTo(54.0f, 55.656853f, 52.656853f, 57.0f, 51.0f, 57.0f);
            pathInstancePath.lineTo(39.0f, 57.0f);
            pathInstancePath.lineTo(39.0f, 53.4f);
            pathInstancePath.lineTo(50.4f, 53.4f);
            pathInstancePath.lineTo(50.4f, 42.0f);
            pathInstancePath.lineTo(54.0f, 42.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.0f, 3.0f);
            pathInstancePath.lineTo(15.0f, 6.6f);
            pathInstancePath.lineTo(3.6f, 6.6f);
            pathInstancePath.lineTo(3.6f, 18.0f);
            pathInstancePath.lineTo(0.0f, 18.0f);
            pathInstancePath.lineTo(0.0f, 6.0f);
            pathInstancePath.cubicTo(0.0f, 4.343146f, 1.3431457f, 3.0f, 3.0f, 3.0f);
            pathInstancePath.lineTo(15.0f, 3.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(50.390564f, 9.136879f);
            pathInstancePath.lineTo(33.974762f, 25.552683f);
            pathInstancePath.lineTo(31.429176f, 23.007097f);
            pathInstancePath.lineTo(47.84495f, 6.5913205f);
            pathInstancePath.lineTo(38.990562f, 6.5913205f);
            pathInstancePath.lineTo(38.990562f, 2.9913204f);
            pathInstancePath.lineTo(50.990562f, 2.9913204f);
            pathInstancePath.cubicTo(52.64742f, 2.9913204f, 53.990562f, 4.334466f, 53.990562f, 5.9913206f);
            pathInstancePath.lineTo(53.990562f, 17.99132f);
            pathInstancePath.lineTo(50.390564f, 17.99132f);
            pathInstancePath.lineTo(50.390564f, 9.136879f);
            pathInstancePath.close();
            pathInstancePath.moveTo(3.609437f, 50.86312f);
            pathInstancePath.lineTo(20.02524f, 34.44732f);
            pathInstancePath.lineTo(22.570824f, 36.9929f);
            pathInstancePath.lineTo(6.1550474f, 53.40868f);
            pathInstancePath.lineTo(15.009437f, 53.40868f);
            pathInstancePath.lineTo(15.009437f, 57.00868f);
            pathInstancePath.lineTo(3.0094368f, 57.00868f);
            pathInstancePath.cubicTo(1.3525826f, 57.00868f, 0.009436794f, 55.665535f, 0.009436794f, 54.00868f);
            pathInstancePath.lineTo(0.009436794f, 42.00868f);
            pathInstancePath.lineTo(3.609437f, 42.00868f);
            pathInstancePath.lineTo(3.609437f, 50.86312f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
