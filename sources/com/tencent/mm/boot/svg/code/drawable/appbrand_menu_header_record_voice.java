package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class appbrand_menu_header_record_voice extends c {
    private final int width = 10;
    private final int height = 13;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 10;
        }
        if (i16 == 1) {
            return 13;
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
            paintInstancePaint3.setColor(-1);
            float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -287.0f, 0.0f, 1.0f, -422.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 279.0f, 0.0f, 1.0f, 417.0f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray2);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 6.0f, 0.0f, 1.0f, 4.7f, 0.0f, 0.0f, 1.0f);
            matrixInstanceMatrix.reset();
            matrixInstanceMatrix.setValues(matrixFloatArray3);
            canvas.concat(matrixInstanceMatrix);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(7.4375f, 11.06017f);
            pathInstancePath.lineTo(7.4375f, 12.833333f);
            pathInstancePath.lineTo(6.5625f, 12.833333f);
            pathInstancePath.lineTo(6.5625f, 11.06017f);
            pathInstancePath.cubicTo(4.5130606f, 10.84187f, 2.9166667f, 9.107364f, 2.9166667f, 7.0f);
            pathInstancePath.lineTo(2.9166667f, 5.8333335f);
            pathInstancePath.lineTo(3.7916667f, 5.8333335f);
            pathInstancePath.lineTo(3.7916667f, 7.0f);
            pathInstancePath.cubicTo(3.7916667f, 8.771914f, 5.2280865f, 10.208333f, 7.0f, 10.208333f);
            pathInstancePath.cubicTo(8.771914f, 10.208333f, 10.208333f, 8.771914f, 10.208333f, 7.0f);
            pathInstancePath.lineTo(10.208333f, 5.8333335f);
            pathInstancePath.lineTo(11.083333f, 5.8333335f);
            pathInstancePath.lineTo(11.083333f, 7.0f);
            pathInstancePath.cubicTo(11.083333f, 9.107364f, 9.486939f, 10.84187f, 7.4375f, 11.06017f);
            pathInstancePath.close();
            pathInstancePath.moveTo(4.6666665f, 3.5f);
            pathInstancePath.cubicTo(4.6666665f, 2.2113357f, 5.7113357f, 1.1666666f, 7.0f, 1.1666666f);
            pathInstancePath.cubicTo(8.288665f, 1.1666666f, 9.333333f, 2.2113357f, 9.333333f, 3.5f);
            pathInstancePath.lineTo(9.333333f, 7.0f);
            pathInstancePath.cubicTo(9.333333f, 8.288665f, 8.288665f, 9.333333f, 7.0f, 9.333333f);
            pathInstancePath.cubicTo(5.7113357f, 9.333333f, 4.6666665f, 8.288665f, 4.6666665f, 7.0f);
            pathInstancePath.lineTo(4.6666665f, 3.5f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            canvas.restore();
            canvas.restore();
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
