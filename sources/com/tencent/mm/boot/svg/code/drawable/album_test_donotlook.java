package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_test_donotlook extends c {
    private final int width = 47;
    private final int height = 47;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 47;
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
        paintInstancePaint3.setColor(-11184811);
        float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 5.0f, 0.0f, 0.0f, 1.0f);
        matrixInstanceMatrix.reset();
        matrixInstanceMatrix.setValues(matrixFloatArray);
        canvas.concat(matrixInstanceMatrix);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.18948f, 4.4879947f);
        pathInstancePath.cubicTo(6.9855037f, 3.6185236f, 6.176108f, 1.2123127f, 8.401946f, 1.0f);
        pathInstancePath.cubicTo(11.35624f, 2.4962993f, 13.227967f, 5.438347f, 15.676389f, 7.5918045f);
        pathInstancePath.cubicTo(27.230513f, 4.1745806f, 41.273525f, 8.5118265f, 47.0f, 19.572308f);
        pathInstancePath.cubicTo(44.753925f, 23.6568f, 41.42529f, 26.972923f, 37.469368f, 29.399353f);
        pathInstancePath.cubicTo(39.300625f, 31.43149f, 41.910927f, 33.01878f, 42.96314f, 35.596863f);
        pathInstancePath.cubicTo(42.993492f, 37.770542f, 40.332603f, 37.06283f, 39.573795f, 35.859726f);
        pathInstancePath.cubicTo(29.122475f, 25.395742f, 18.650917f, 14.941869f, 8.18948f, 4.4879947f);
        pathInstancePath.lineTo(8.18948f, 4.4879947f);
        pathInstancePath.close();
        pathInstancePath.moveTo(20.0f, 12.398834f);
        pathInstancePath.cubicTo(20.580166f, 12.969742f, 21.730663f, 14.111557f, 22.310827f, 14.682465f);
        pathInstancePath.cubicTo(25.722986f, 14.721838f, 28.28948f, 17.28108f, 28.318981f, 20.696682f);
        pathInstancePath.cubicTo(28.889313f, 21.277433f, 30.029976f, 22.429092f, 30.610142f, 23.0f);
        pathInstancePath.cubicTo(31.357473f, 19.978127f, 31.180473f, 16.444405f, 28.741814f, 14.20999f);
        pathInstancePath.cubicTo(26.499819f, 11.798397f, 22.999159f, 11.650748f, 20.0f, 12.398834f);
        pathInstancePath.lineTo(20.0f, 12.398834f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(1.0f, 19.16008f);
        pathInstancePath2.cubicTo(3.10299f, 15.428926f, 6.10299f, 12.309762f, 9.730897f, 10.0f);
        pathInstancePath2.cubicTo(11.724253f, 11.974155f, 13.727574f, 13.938439f, 15.681063f, 15.942207f);
        pathInstancePath2.cubicTo(14.953488f, 18.982407f, 15.10299f, 22.506273f, 17.564785f, 24.75681f);
        pathInstancePath2.cubicTo(19.83721f, 27.18502f, 23.39535f, 27.313341f, 26.445183f, 26.602646f);
        pathInstancePath2.cubicTo(27.990034f, 28.073391f, 29.504984f, 29.58362f, 31.0f, 31.11359f);
        pathInstancePath2.cubicTo(19.797342f, 34.025467f, 6.4817276f, 29.692198f, 1.0f, 19.16008f);
        pathInstancePath2.lineTo(1.0f, 19.16008f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(18.0f, 18.0f);
        pathInstancePath3.cubicTo(20.119404f, 19.870647f, 22.129353f, 21.870647f, 24.0f, 24.0f);
        pathInstancePath3.cubicTo(20.616915f, 23.910448f, 18.089552f, 21.383085f, 18.0f, 18.0f);
        pathInstancePath3.lineTo(18.0f, 18.0f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
        canvas.drawPath(pathInstancePath3, paintInstancePaint6);
        canvas.restore();
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
