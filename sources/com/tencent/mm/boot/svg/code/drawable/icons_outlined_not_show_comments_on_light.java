package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_not_show_comments_on_light extends c {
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
                float[] matrixFloatArray = c.setMatrixFloatArray(fArrInstanceMatrixArray, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 3.5f, 0.0f, 0.0f, 1.0f);
                matrixInstanceMatrix.reset();
                matrixInstanceMatrix.setValues(matrixFloatArray);
                canvas.concat(matrixInstanceMatrix);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-372399);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(21.3367f, 12.0f);
                pathInstancePath.cubicTo(25.0186f, 12.0f, 28.0033f, 14.9848f, 28.0033f, 18.6667f);
                pathInstancePath.cubicTo(28.0033f, 22.3486f, 25.0186f, 25.3333f, 21.3367f, 25.3333f);
                pathInstancePath.cubicTo(17.6548f, 25.3333f, 14.67f, 22.3486f, 14.67f, 18.6667f);
                pathInstancePath.cubicTo(14.67f, 14.9848f, 17.6548f, 12.0f, 21.3367f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(17.4522f, 15.4131f);
                pathInstancePath.cubicTo(16.7141f, 16.2933f, 16.2696f, 17.4281f, 16.2696f, 18.6668f);
                pathInstancePath.cubicTo(16.2696f, 21.465f, 18.538f, 23.7334f, 21.3363f, 23.7334f);
                pathInstancePath.cubicTo(22.5749f, 23.7334f, 23.7097f, 23.289f, 24.5899f, 22.5508f);
                pathInstancePath.lineTo(17.4522f, 15.4131f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.6635f, 14.3616f);
                pathInstancePath.lineTo(25.6414f, 21.3396f);
                pathInstancePath.cubicTo(26.1241f, 20.5637f, 26.4029f, 19.6478f, 26.4029f, 18.6668f);
                pathInstancePath.cubicTo(26.4029f, 15.8685f, 24.1345f, 13.6001f, 21.3363f, 13.6001f);
                pathInstancePath.cubicTo(20.3553f, 13.6001f, 19.4393f, 13.8789f, 18.6635f, 14.3616f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-436207616);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(13.2358f, 16.9951f);
                pathInstancePath2.cubicTo(8.43401f, 16.5153f, 4.18427f, 13.6425f, 1.80284f, 9.3329f);
                pathInstancePath2.cubicTo(4.41837f, 4.59978f, 9.2876f, 1.59961f, 14.6667f, 1.59961f);
                pathInstancePath2.cubicTo(20.0458f, 1.59961f, 24.915f, 4.59978f, 27.5305f, 9.3329f);
                pathInstancePath2.cubicTo(27.0502f, 10.202f, 26.494f, 11.0127f, 25.8726f, 11.7571f);
                pathInstancePath2.cubicTo(26.3195f, 12.0512f, 26.7362f, 12.3876f, 27.1169f, 12.7605f);
                pathInstancePath2.cubicTo(27.9831f, 11.7202f, 28.7293f, 10.5702f, 29.3333f, 9.3333f);
                pathInstancePath2.cubicTo(26.6294f, 3.79684f, 21.0771f, 0.0f, 14.6667f, 0.0f);
                pathInstancePath2.cubicTo(8.25628f, 0.0f, 2.70392f, 3.79684f, 0.0f, 9.3333f);
                pathInstancePath2.cubicTo(2.47627f, 14.4037f, 7.34157f, 18.015f, 13.067f, 18.5872f);
                pathInstancePath2.cubicTo(13.0722f, 18.0422f, 13.1301f, 17.5099f, 13.2358f, 16.9951f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(19.8651f, 10.5304f);
                pathInstancePath2.cubicTo(19.9534f, 10.1456f, 20.0f, 9.7449f, 20.0f, 9.3333f);
                pathInstancePath2.cubicTo(20.0f, 6.38781f, 17.6122f, 4.0f, 14.6667f, 4.0f);
                pathInstancePath2.cubicTo(11.7211f, 4.0f, 9.3333f, 6.38781f, 9.3333f, 9.3333f);
                pathInstancePath2.cubicTo(9.3333f, 12.0919f, 11.4277f, 14.3614f, 14.1131f, 14.6383f);
                pathInstancePath2.cubicTo(14.4433f, 14.0478f, 14.8438f, 13.502f, 15.3033f, 13.0122f);
                pathInstancePath2.cubicTo(15.0964f, 13.0478f, 14.8837f, 13.0663f, 14.6667f, 13.0663f);
                pathInstancePath2.cubicTo(12.6048f, 13.0663f, 10.9333f, 11.3948f, 10.9333f, 9.3329f);
                pathInstancePath2.cubicTo(10.9333f, 7.2711f, 12.6048f, 5.59961f, 14.6667f, 5.59961f);
                pathInstancePath2.cubicTo(16.7285f, 5.59961f, 18.4f, 7.2711f, 18.4f, 9.3329f);
                pathInstancePath2.cubicTo(18.4f, 9.9827f, 18.234f, 10.5936f, 17.9422f, 11.1257f);
                pathInstancePath2.cubicTo(18.5479f, 10.8529f, 19.1924f, 10.651f, 19.8651f, 10.5304f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
