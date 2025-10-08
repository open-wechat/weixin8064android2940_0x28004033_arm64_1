package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class card_empty extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 4.0f, 0.0f, 1.0f, 4.0f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.6f, 5.6614323f);
                pathInstancePath.lineTo(1.6f, 19.100517f);
                pathInstancePath.lineTo(23.733334f, 22.012798f);
                pathInstancePath.lineTo(23.733334f, 8.573713f);
                pathInstancePath.lineTo(1.6f, 5.6614323f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.87462f, 0.8229694f);
                pathInstancePath.cubicTo(23.496151f, 0.73664576f, 24.0f, 1.1719935f, 24.0f, 1.8082237f);
                pathInstancePath.lineTo(24.0f, 1.8082237f);
                pathInstancePath.lineTo(24.0f, 6.994067f);
                pathInstancePath.lineTo(24.212105f, 7.022918f);
                pathInstancePath.cubicTo(24.831343f, 7.104397f, 25.333334f, 7.6875243f, 25.333334f, 8.316016f);
                pathInstancePath.lineTo(25.333334f, 22.501385f);
                pathInstancePath.cubicTo(25.333334f, 23.239088f, 24.7321f, 23.758005f, 24.006971f, 23.662594f);
                pathInstancePath.lineTo(1.1212294f, 20.651312f);
                pathInstancePath.cubicTo(0.5019915f, 20.569834f, 0.0f, 19.986706f, 0.0f, 19.358213f);
                pathInstancePath.lineTo(0.0f, 5.172845f);
                pathInstancePath.lineTo(0.001f, 5.141067f);
                pathInstancePath.cubicTo(0.0f, 4.5531235f, 0.43666545f, 4.008028f, 1.0023082f, 3.867489f);
                pathInstancePath.lineTo(1.1253794f, 3.8436973f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.4f, 2.5042472f);
                pathInstancePath.lineTo(6.576f, 4.702067f);
                pathInstancePath.lineTo(22.399f, 6.783067f);
                pathInstancePath.lineTo(22.4f, 2.5042472f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
