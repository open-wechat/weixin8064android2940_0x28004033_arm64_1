package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icon_outlined_mini_window_2 extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 10.2f, 0.0f, 1.0f, 10.2f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(45.84045f, 24.0f);
        pathInstancePath.cubicTo(48.86989f, 24.0f, 51.35305f, 26.338902f, 51.582672f, 29.309444f);
        pathInstancePath.lineTo(51.6f, 29.75955f);
        pathInstancePath.lineTo(51.6f, 45.3f);
        pathInstancePath.cubicTo(51.6f, 48.628117f, 49.019333f, 51.353485f, 45.74992f, 51.584183f);
        pathInstancePath.lineTo(45.3f, 51.6f);
        pathInstancePath.lineTo(30.3f, 51.6f);
        pathInstancePath.cubicTo(26.971884f, 51.6f, 24.246515f, 49.019333f, 24.015818f, 45.74992f);
        pathInstancePath.lineTo(24.0f, 45.3f);
        pathInstancePath.lineTo(24.0f, 30.3f);
        pathInstancePath.cubicTo(24.0f, 26.971884f, 26.580667f, 24.246515f, 29.85008f, 24.015818f);
        pathInstancePath.lineTo(30.3f, 24.0f);
        pathInstancePath.lineTo(45.84045f, 24.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.84045f, 27.6f);
        pathInstancePath.lineTo(30.3f, 27.6f);
        pathInstancePath.cubicTo(28.923536f, 27.6f, 27.787645f, 28.63001f, 27.621037f, 29.961317f);
        pathInstancePath.lineTo(27.6f, 30.3f);
        pathInstancePath.lineTo(27.6f, 45.3f);
        pathInstancePath.cubicTo(27.6f, 46.676464f, 28.63001f, 47.812355f, 29.961317f, 47.978962f);
        pathInstancePath.lineTo(30.3f, 48.0f);
        pathInstancePath.lineTo(45.3f, 48.0f);
        pathInstancePath.cubicTo(46.676464f, 48.0f, 47.812355f, 46.96999f, 47.978962f, 45.638683f);
        pathInstancePath.lineTo(48.0f, 45.3f);
        pathInstancePath.lineTo(48.0f, 29.75955f);
        pathInstancePath.cubicTo(48.0f, 28.666254f, 47.187565f, 27.762712f, 46.133488f, 27.619715f);
        pathInstancePath.lineTo(45.84045f, 27.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(37.8f, 0.0f);
        pathInstancePath.cubicTo(40.30369f, 0.0f, 42.35967f, 1.9168845f, 42.580383f, 4.363102f);
        pathInstancePath.lineTo(42.6f, 4.8f);
        pathInstancePath.lineTo(42.6f, 18.0f);
        pathInstancePath.lineTo(39.0f, 18.0f);
        pathInstancePath.lineTo(39.0f, 4.8f);
        pathInstancePath.cubicTo(39.0f, 4.220101f, 38.58866f, 3.7362752f, 38.041843f, 3.6243796f);
        pathInstancePath.lineTo(37.8f, 3.6f);
        pathInstancePath.lineTo(4.8f, 3.6f);
        pathInstancePath.cubicTo(4.220101f, 3.6f, 3.7362752f, 4.011338f, 3.6243796f, 4.558158f);
        pathInstancePath.lineTo(3.6f, 4.8f);
        pathInstancePath.lineTo(3.6f, 37.8f);
        pathInstancePath.cubicTo(3.6f, 38.379898f, 4.011338f, 38.863724f, 4.558158f, 38.97562f);
        pathInstancePath.lineTo(4.8f, 39.0f);
        pathInstancePath.lineTo(18.0f, 39.0f);
        pathInstancePath.lineTo(18.0f, 42.6f);
        pathInstancePath.lineTo(4.8f, 42.6f);
        pathInstancePath.cubicTo(2.2963092f, 42.6f, 0.24033065f, 40.683117f, 0.019616032f, 38.236897f);
        pathInstancePath.lineTo(0.0f, 37.8f);
        pathInstancePath.lineTo(0.0f, 4.8f);
        pathInstancePath.cubicTo(0.0f, 2.2963092f, 1.9168845f, 0.24033065f, 4.363102f, 0.019616032f);
        pathInstancePath.lineTo(4.8f, 0.0f);
        pathInstancePath.lineTo(37.8f, 0.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
