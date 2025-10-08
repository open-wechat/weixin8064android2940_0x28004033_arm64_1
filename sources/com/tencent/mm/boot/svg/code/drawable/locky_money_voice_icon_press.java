package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class locky_money_voice_icon_press extends c {
    private final int width = 189;
    private final int height = 189;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 189;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-4942);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(94.5f, 0.0f);
                pathInstancePath.cubicTo(146.69092f, 0.0f, 189.0f, 42.30909f, 189.0f, 94.5f);
                pathInstancePath.cubicTo(189.0f, 146.69092f, 146.69092f, 189.0f, 94.5f, 189.0f);
                pathInstancePath.cubicTo(42.30909f, 189.0f, 0.0f, 146.69092f, 0.0f, 94.5f);
                pathInstancePath.cubicTo(0.0f, 42.30909f, 42.30909f, 0.0f, 94.5f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-16777216);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 44.5f, 0.0f, 1.0f, 39.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 0.8660254f, -0.5f, 46.36397f, 0.5f, 0.8660254f, 0.12389612f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(14.281093f, 17.051855f);
                pathInstancePath2.cubicTo(14.281093f, 7.8682823f, 21.725847f, 0.4235266f, 30.90942f, 0.4235266f);
                pathInstancePath2.lineTo(30.909422f, 0.4235266f);
                pathInstancePath2.cubicTo(40.092995f, 0.4235266f, 47.53775f, 7.8682823f, 47.53775f, 17.051855f);
                pathInstancePath2.lineTo(47.53775f, 43.997627f);
                pathInstancePath2.cubicTo(47.53775f, 53.1812f, 40.092995f, 60.625954f, 30.909422f, 60.625954f);
                pathInstancePath2.lineTo(30.90942f, 60.625954f);
                pathInstancePath2.cubicTo(21.725847f, 60.625954f, 14.281093f, 53.1812f, 14.281093f, 43.997627f);
                pathInstancePath2.lineTo(14.281093f, 17.051855f);
                pathInstancePath2.close();
                canvas.drawPath(pathInstancePath2, paintInstancePaint6);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint7 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(7.629761f, 33.86932f);
                pathInstancePath3.lineTo(7.629761f, 44.035454f);
                pathInstancePath3.cubicTo(7.629761f, 56.892452f, 18.05242f, 67.31511f, 30.90942f, 67.31511f);
                pathInstancePath3.cubicTo(43.76642f, 67.31511f, 54.18908f, 56.892452f, 54.18908f, 44.035454f);
                pathInstancePath3.lineTo(54.18908f, 33.86932f);
                pathInstancePath3.lineTo(60.84041f, 33.86932f);
                pathInstancePath3.lineTo(60.84041f, 44.07328f);
                pathInstancePath3.cubicTo(60.84041f, 60.60371f, 47.43985f, 74.00427f, 30.90942f, 74.00427f);
                pathInstancePath3.cubicTo(14.378991f, 74.00427f, 0.97843033f, 60.60371f, 0.97843033f, 44.07328f);
                pathInstancePath3.lineTo(0.97843033f, 33.86932f);
                pathInstancePath3.lineTo(7.629761f, 33.86932f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint7);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint8 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(27.583754f, 70.65969f);
                pathInstancePath4.lineTo(34.235085f, 70.65969f);
                pathInstancePath4.lineTo(34.235085f, 80.69343f);
                pathInstancePath4.lineTo(27.583754f, 80.69343f);
                pathInstancePath4.lineTo(27.583754f, 70.65969f);
                pathInstancePath4.close();
                canvas.drawPath(pathInstancePath4, paintInstancePaint8);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint9 = c.instancePaint(paintInstancePaint5, looper);
                Path pathInstancePath5 = c.instancePath(looper);
                pathInstancePath5.moveTo(27.583754f, 84.03801f);
                pathInstancePath5.lineTo(34.235085f, 84.03801f);
                pathInstancePath5.lineTo(31.560646f, 90.28269f);
                pathInstancePath5.cubicTo(31.406612f, 90.64236f, 30.99018f, 90.80905f, 30.630516f, 90.655014f);
                pathInstancePath5.cubicTo(30.463182f, 90.58335f, 30.329857f, 90.45002f, 30.258192f, 90.28269f);
                pathInstancePath5.lineTo(27.583754f, 84.03801f);
                pathInstancePath5.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath5, 2);
                canvas.drawPath(pathInstancePath5, paintInstancePaint9);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
