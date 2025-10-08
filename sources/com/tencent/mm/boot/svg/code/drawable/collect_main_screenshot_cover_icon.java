package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class collect_main_screenshot_cover_icon extends c {
    private final int width = 56;
    private final int height = 56;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 56;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(1275068416);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, -508.0f, 0.0f, 1.0f, -303.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 508.0f, 0.0f, 1.0f, 303.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(28.0f, 4.6666665f);
                pathInstancePath.cubicTo(40.886642f, 4.6666665f, 51.333332f, 15.113356f, 51.333332f, 28.0f);
                pathInstancePath.cubicTo(51.333332f, 40.886642f, 40.886642f, 51.333332f, 28.0f, 51.333332f);
                pathInstancePath.cubicTo(15.113356f, 51.333332f, 4.6666665f, 40.886642f, 4.6666665f, 28.0f);
                pathInstancePath.cubicTo(4.6666665f, 15.113356f, 15.113356f, 4.6666665f, 28.0f, 4.6666665f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.0f, 7.4666667f);
                pathInstancePath.cubicTo(16.659754f, 7.4666667f, 7.4666667f, 16.659754f, 7.4666667f, 28.0f);
                pathInstancePath.cubicTo(7.4666667f, 39.34025f, 16.659754f, 48.533333f, 28.0f, 48.533333f);
                pathInstancePath.cubicTo(39.34025f, 48.533333f, 48.533333f, 39.34025f, 48.533333f, 28.0f);
                pathInstancePath.cubicTo(48.533333f, 16.659754f, 39.34025f, 7.4666667f, 28.0f, 7.4666667f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.0f, 35.941082f);
                pathInstancePath.cubicTo(29.11084f, 35.941082f, 29.948242f, 36.778484f, 29.948242f, 37.889324f);
                pathInstancePath.cubicTo(29.948242f, 38.983074f, 29.11084f, 39.837566f, 28.0f, 39.837566f);
                pathInstancePath.cubicTo(26.90625f, 39.837566f, 26.051758f, 38.983074f, 26.051758f, 37.889324f);
                pathInstancePath.cubicTo(26.051758f, 36.778484f, 26.90625f, 35.941082f, 28.0f, 35.941082f);
                pathInstancePath.close();
                pathInstancePath.moveTo(29.538086f, 15.006022f);
                pathInstancePath.lineTo(29.333008f, 31.48063f);
                pathInstancePath.lineTo(26.666992f, 31.48063f);
                pathInstancePath.lineTo(26.461914f, 15.006022f);
                pathInstancePath.lineTo(29.538086f, 15.006022f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
