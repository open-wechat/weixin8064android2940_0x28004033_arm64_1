package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class wifi_logo extends c {
    private final int width = 245;
    private final int height = 242;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 245;
        }
        if (i16 == 1) {
            return 242;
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
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-3552823);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 55.0f, 0.0f, 1.0f, 75.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint4, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(134.481f, 27.64f);
        pathInstancePath.lineTo(125.895f, 36.226f);
        pathInstancePath.cubicTo(110.961f, 21.261f, 90.312f, 12.0f, 67.499f, 12.0f);
        pathInstancePath.cubicTo(44.686f, 12.0f, 24.037f, 21.261f, 9.103f, 36.226f);
        pathInstancePath.lineTo(0.517f, 27.64f);
        pathInstancePath.cubicTo(17.694f, 10.56f, 41.362f, 0.0f, 67.499f, 0.0f);
        pathInstancePath.cubicTo(93.636f, 0.0f, 117.304f, 10.56f, 134.481f, 27.64f);
        pathInstancePath.lineTo(134.481f, 27.64f);
        pathInstancePath.close();
        pathInstancePath.moveTo(115.389f, 46.732f);
        pathInstancePath.lineTo(106.807f, 55.314f);
        pathInstancePath.cubicTo(96.758f, 45.234f, 82.859f, 38.996f, 67.501f, 38.996f);
        pathInstancePath.cubicTo(52.142f, 38.996f, 38.242f, 45.235f, 28.192f, 55.316f);
        pathInstancePath.lineTo(19.608f, 46.732f);
        pathInstancePath.cubicTo(31.899f, 34.537f, 48.817f, 27.0f, 67.499f, 27.0f);
        pathInstancePath.cubicTo(86.181f, 27.0f, 103.098f, 34.537f, 115.389f, 46.732f);
        pathInstancePath.lineTo(115.389f, 46.732f);
        pathInstancePath.close();
        pathInstancePath.moveTo(96.196f, 65.925f);
        pathInstancePath.lineTo(87.607f, 74.514f);
        pathInstancePath.cubicTo(82.517f, 69.262f, 75.393f, 65.993f, 67.502f, 65.993f);
        pathInstancePath.cubicTo(59.609f, 65.993f, 52.484f, 69.263f, 47.394f, 74.517f);
        pathInstancePath.lineTo(38.802f, 65.925f);
        pathInstancePath.cubicTo(46.135f, 58.56f, 56.284f, 54.0f, 67.499f, 54.0f);
        pathInstancePath.cubicTo(78.714f, 54.0f, 88.862f, 58.56f, 96.196f, 65.925f);
        pathInstancePath.lineTo(96.196f, 65.925f);
        pathInstancePath.close();
        pathInstancePath.moveTo(77.2f, 84.921f);
        pathInstancePath.lineTo(67.498f, 94.623f);
        pathInstancePath.lineTo(57.796f, 84.922f);
        pathInstancePath.cubicTo(60.314f, 82.497f, 63.729f, 81.0f, 67.499f, 81.0f);
        pathInstancePath.cubicTo(71.269f, 81.0f, 74.683f, 82.497f, 77.2f, 84.921f);
        pathInstancePath.lineTo(77.2f, 84.921f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint5);
        canvas.restore();
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        paintInstancePaint6.setColor(-3552823);
        paintInstancePaint6.setStrokeWidth(4.0f);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(123.0f, 7.0f);
        pathInstancePath2.cubicTo(185.96046f, 7.0f, 237.0f, 58.039536f, 237.0f, 121.0f);
        pathInstancePath2.cubicTo(237.0f, 183.96046f, 185.96046f, 235.0f, 123.0f, 235.0f);
        pathInstancePath2.cubicTo(60.039536f, 235.0f, 9.0f, 183.96046f, 9.0f, 121.0f);
        pathInstancePath2.cubicTo(9.0f, 58.039536f, 60.039536f, 7.0f, 123.0f, 7.0f);
        pathInstancePath2.close();
        canvas.drawPath(pathInstancePath2, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
