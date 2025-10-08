package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class websearch_icon_question extends c {
    private final int width = 16;
    private final int height = 14;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 16;
        }
        if (i16 == 1) {
            return 14;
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
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
        paintInstancePaint3.setStrokeWidth(1.0f);
        canvas.save();
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -201.0f, 0.0f, 1.0f, -672.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 66.0f, 0.0f, 1.0f, 602.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray2);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        float[] matrixFloatArray3 = c.setMatrixFloatArray(matrixFloatArray2, 1.0f, 0.0f, 134.0f, 0.0f, 1.0f, 68.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray3);
        canvas.concat(matrixInstanceMatrix);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(18.0f, 0.0f);
        pathInstancePath.lineTo(18.0f, 18.0f);
        pathInstancePath.lineTo(0.0f, 18.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint4.setColor(-5066062);
        paintInstancePaint5.setColor(-5066062);
        paintInstancePaint5.setStrokeWidth(0.2f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(6.8642535f, 4.9974422f);
        pathInstancePath2.lineTo(6.21267f, 4.9974422f);
        pathInstancePath2.lineTo(6.21267f, 3.0639386f);
        pathInstancePath2.cubicTo(6.21267f, 2.6062908f, 6.577325f, 2.235294f, 7.027149f, 2.235294f);
        pathInstancePath2.lineTo(15.714932f, 2.235294f);
        pathInstancePath2.cubicTo(16.164757f, 2.235294f, 16.529411f, 2.6062908f, 16.529411f, 3.0639386f);
        pathInstancePath2.lineTo(16.529411f, 9.693094f);
        pathInstancePath2.cubicTo(16.529411f, 10.150743f, 16.164757f, 10.521739f, 15.714932f, 10.521739f);
        pathInstancePath2.lineTo(14.357466f, 10.521739f);
        pathInstancePath2.lineTo(14.357466f, 11.397775f);
        pathInstancePath2.cubicTo(14.357466f, 11.544288f, 14.300259f, 11.684801f, 14.198429f, 11.788402f);
        pathInstancePath2.cubicTo(13.98638f, 12.004139f, 13.64258f, 12.004139f, 13.430531f, 11.788402f);
        pathInstancePath2.lineTo(12.728507f, 11.074169f);
        pathInstancePath2.lineTo(12.728507f, 10.136664f);
        pathInstancePath2.lineTo(13.705882f, 11.131038f);
        pathInstancePath2.lineTo(13.705882f, 9.858824f);
        pathInstancePath2.lineTo(15.714932f, 9.858824f);
        pathInstancePath2.cubicTo(15.804897f, 9.858824f, 15.877828f, 9.784624f, 15.877828f, 9.693094f);
        pathInstancePath2.lineTo(15.877828f, 3.0639386f);
        pathInstancePath2.cubicTo(15.877828f, 2.972409f, 15.804897f, 2.8982098f, 15.714932f, 2.8982098f);
        pathInstancePath2.lineTo(7.027149f, 2.8982098f);
        pathInstancePath2.cubicTo(6.9371843f, 2.8982098f, 6.8642535f, 2.972409f, 6.8642535f, 3.0639386f);
        pathInstancePath2.lineTo(6.8642535f, 4.9974422f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-5066062);
        paintInstancePaint7.setColor(-5066062);
        paintInstancePaint7.setStrokeWidth(0.2f);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(5.5445848f, 13.562148f);
        pathInstancePath3.lineTo(11.914027f, 13.562148f);
        pathInstancePath3.cubicTo(12.003992f, 13.562148f, 12.076923f, 13.487949f, 12.076923f, 13.39642f);
        pathInstancePath3.lineTo(12.076923f, 5.826087f);
        pathInstancePath3.cubicTo(12.076923f, 5.7345576f, 12.003992f, 5.660358f, 11.914027f, 5.660358f);
        pathInstancePath3.lineTo(2.2850678f, 5.660358f);
        pathInstancePath3.cubicTo(2.195103f, 5.660358f, 2.1221719f, 5.7345576f, 2.1221719f, 5.826087f);
        pathInstancePath3.lineTo(2.1221719f, 13.39642f);
        pathInstancePath3.cubicTo(2.1221719f, 13.487949f, 2.195103f, 13.562148f, 2.2850678f, 13.562148f);
        pathInstancePath3.lineTo(4.2941175f, 13.562148f);
        pathInstancePath3.lineTo(4.2941175f, 14.834363f);
        pathInstancePath3.lineTo(5.5445848f, 13.562148f);
        pathInstancePath3.close();
        pathInstancePath3.moveTo(4.56947f, 15.491726f);
        pathInstancePath3.cubicTo(4.3574204f, 15.707463f, 4.0136204f, 15.707463f, 3.801571f, 15.491726f);
        pathInstancePath3.cubicTo(3.6997414f, 15.388125f, 3.642534f, 15.247613f, 3.642534f, 15.101099f);
        pathInstancePath3.lineTo(3.642534f, 14.225064f);
        pathInstancePath3.lineTo(2.2850678f, 14.225064f);
        pathInstancePath3.cubicTo(1.8352432f, 14.225064f, 1.4705882f, 13.854067f, 1.4705882f, 13.39642f);
        pathInstancePath3.lineTo(1.4705882f, 5.826087f);
        pathInstancePath3.cubicTo(1.4705882f, 5.368439f, 1.8352432f, 4.9974422f, 2.2850678f, 4.9974422f);
        pathInstancePath3.lineTo(11.914027f, 4.9974422f);
        pathInstancePath3.cubicTo(12.363852f, 4.9974422f, 12.728507f, 5.368439f, 12.728507f, 5.826087f);
        pathInstancePath3.lineTo(12.728507f, 13.39642f);
        pathInstancePath3.cubicTo(12.728507f, 13.854067f, 12.363852f, 14.225064f, 11.914027f, 14.225064f);
        pathInstancePath3.lineTo(5.81448f, 14.225064f);
        pathInstancePath3.lineTo(4.56947f, 15.491726f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.drawPath(pathInstancePath3, paintInstancePaint7);
        canvas.restore();
        canvas.restore();
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
