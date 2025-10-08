package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class panel_icon_voipvoice extends c {
    private final int width = 192;
    private final int height = 192;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 192;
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
                paintInstancePaint3.setColor(-13421773);
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 48.0f, 0.0f, 1.0f, 48.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 9.0f, 0.0f, 1.0f, 15.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(28.1486f, 43.8514f);
                pathInstancePath.cubicTo(35.63314f, 51.33594f, 42.724827f, 54.84645f, 45.347363f, 54.640877f);
                pathInstancePath.cubicTo(47.9699f, 54.435303f, 54.500744f, 49.944027f, 57.583836f, 50.003807f);
                pathInstancePath.cubicTo(59.065594f, 50.03254f, 68.74844f, 56.581047f, 69.92055f, 57.33816f);
                pathInstancePath.cubicTo(71.09266f, 58.095276f, 72.17947f, 58.979683f, 71.975105f, 60.09881f);
                pathInstancePath.cubicTo(71.77075f, 61.217937f, 67.51525f, 73.545105f, 56.65097f, 71.83807f);
                pathInstancePath.cubicTo(45.786686f, 70.13104f, 30.640358f, 58.419163f, 22.009607f, 49.99039f);
                pathInstancePath.lineTo(28.1486f, 43.8514f);
                pathInstancePath.lineTo(28.1486f, 43.8514f);
                pathInstancePath.close();
                pathInstancePath.moveTo(28.1486f, 43.8514f);
                pathInstancePath.cubicTo(20.66406f, 36.36686f, 17.15355f, 29.275175f, 17.359123f, 26.65264f);
                pathInstancePath.cubicTo(17.564697f, 24.030104f, 22.055973f, 17.499258f, 21.996193f, 14.416165f);
                pathInstancePath.cubicTo(21.967463f, 12.934404f, 15.418953f, 3.2515578f, 14.661838f, 2.079449f);
                pathInstancePath.cubicTo(13.904722f, 0.9073399f, 13.020318f, -0.17946438f, 11.901191f, 0.024891442f);
                pathInstancePath.cubicTo(10.782063f, 0.22924727f, -1.5451031f, 4.484747f, 0.16192652f, 15.34903f);
                pathInstancePath.cubicTo(1.8689562f, 26.213312f, 13.580837f, 41.359642f, 22.009607f, 49.99039f);
                pathInstancePath.lineTo(28.1486f, 43.8514f);
                pathInstancePath.lineTo(28.1486f, 43.8514f);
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
