package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_play_quickly extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 32;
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 2.0f, 0.0f, 1.0f, 2.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(28.0f, 0.0f);
                pathInstancePath.lineTo(28.0f, 28.0f);
                pathInstancePath.lineTo(0.0f, 28.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                float[] matrixFloatArray2 = c.setMatrixFloatArray(matrixFloatArray, 1.0f, 0.0f, 1.866667f, 0.0f, 1.0f, 4.2f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray2);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(23.299828f, 10.403306f);
                pathInstancePath2.lineTo(10.333587f, 19.424025f);
                pathInstancePath2.cubicTo(10.104387f, 19.58348f, 9.789319f, 19.526941f, 9.629864f, 19.297743f);
                pathInstancePath2.cubicTo(9.57091f, 19.213003f, 9.53931f, 19.11225f, 9.53931f, 19.009022f);
                pathInstancePath2.lineTo(9.53931f, 0.96758646f);
                pathInstancePath2.cubicTo(9.53931f, 0.68837583f, 9.7656555f, 0.4620309f, 10.044866f, 0.4620309f);
                pathInstancePath2.cubicTo(10.148094f, 0.4620309f, 10.248848f, 0.49363106f, 10.333587f, 0.5525841f);
                pathInstancePath2.lineTo(23.299828f, 9.573301f);
                pathInstancePath2.cubicTo(23.529028f, 9.732758f, 23.585566f, 10.047825f, 23.42611f, 10.277024f);
                pathInstancePath2.cubicTo(23.391844f, 10.326279f, 23.349083f, 10.36904f, 23.299828f, 10.403306f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(10.894444f, 12.605559f);
                pathInstancePath3.lineTo(0.78885674f, 19.442877f);
                pathInstancePath3.cubicTo(0.55760384f, 19.59934f, 0.24329802f, 19.538712f, 0.08683508f, 19.307459f);
                pathInstancePath3.cubicTo(0.030244356f, 19.223816f, 4.564566E-16f, 19.125143f, 4.440892E-16f, 19.024157f);
                pathInstancePath3.lineTo(0.0f, 0.9634772f);
                pathInstancePath3.cubicTo(-3.419344E-17f, 0.68426657f, 0.22634493f, 0.45792165f, 0.50555557f, 0.45792165f);
                pathInstancePath3.cubicTo(0.6081804f, 0.45792165f, 0.70837504f, 0.48915398f, 0.7928226f, 0.5474675f);
                pathInstancePath3.lineTo(10.894444f, 7.522937f);
                pathInstancePath3.lineTo(10.894444f, 12.605559f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
