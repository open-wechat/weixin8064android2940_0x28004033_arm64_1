package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_not_show_comments_on_dark extends c {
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
                c.instanceMatrix(looper);
                c.instanceMatrixArray(looper);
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
                paintInstancePaint3.setColor(-855638017);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(14.2358f, 20.4951f);
                pathInstancePath.cubicTo(9.43401f, 20.0153f, 5.18427f, 17.1425f, 2.80284f, 12.8329f);
                pathInstancePath.cubicTo(5.41837f, 8.09978f, 10.2876f, 5.09961f, 15.6667f, 5.09961f);
                pathInstancePath.cubicTo(21.0458f, 5.09961f, 25.915f, 8.09978f, 28.5305f, 12.8329f);
                pathInstancePath.cubicTo(28.0502f, 13.702f, 27.494f, 14.5127f, 26.8726f, 15.2571f);
                pathInstancePath.cubicTo(27.3195f, 15.5512f, 27.7362f, 15.8876f, 28.1169f, 16.2605f);
                pathInstancePath.cubicTo(28.9831f, 15.2202f, 29.7293f, 14.0702f, 30.3333f, 12.8333f);
                pathInstancePath.cubicTo(27.6294f, 7.29684f, 22.0771f, 3.5f, 15.6667f, 3.5f);
                pathInstancePath.cubicTo(9.25628f, 3.5f, 3.70392f, 7.29684f, 1.0f, 12.8333f);
                pathInstancePath.cubicTo(3.47627f, 17.9037f, 8.34157f, 21.515f, 14.067f, 22.0872f);
                pathInstancePath.cubicTo(14.0722f, 21.5422f, 14.1301f, 21.0099f, 14.2358f, 20.4951f);
                pathInstancePath.close();
                pathInstancePath.moveTo(20.8651f, 14.0304f);
                pathInstancePath.cubicTo(20.9534f, 13.6456f, 21.0f, 13.2449f, 21.0f, 12.8333f);
                pathInstancePath.cubicTo(21.0f, 9.88781f, 18.6122f, 7.5f, 15.6667f, 7.5f);
                pathInstancePath.cubicTo(12.7211f, 7.5f, 10.3333f, 9.88781f, 10.3333f, 12.8333f);
                pathInstancePath.cubicTo(10.3333f, 15.5919f, 12.4277f, 17.8614f, 15.1131f, 18.1383f);
                pathInstancePath.cubicTo(15.4433f, 17.5478f, 15.8438f, 17.002f, 16.3033f, 16.5122f);
                pathInstancePath.cubicTo(16.0964f, 16.5478f, 15.8837f, 16.5663f, 15.6667f, 16.5663f);
                pathInstancePath.cubicTo(13.6048f, 16.5663f, 11.9333f, 14.8948f, 11.9333f, 12.8329f);
                pathInstancePath.cubicTo(11.9333f, 10.7711f, 13.6048f, 9.09961f, 15.6667f, 9.09961f);
                pathInstancePath.cubicTo(17.7285f, 9.09961f, 19.4f, 10.7711f, 19.4f, 12.8329f);
                pathInstancePath.cubicTo(19.4f, 13.4827f, 19.234f, 14.0936f, 18.9422f, 14.6257f);
                pathInstancePath.cubicTo(19.5479f, 14.3529f, 20.1924f, 14.151f, 20.8651f, 14.0304f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-372399);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(22.3367f, 15.5f);
                pathInstancePath2.cubicTo(26.0186f, 15.5f, 29.0033f, 18.4848f, 29.0033f, 22.1667f);
                pathInstancePath2.cubicTo(29.0033f, 25.8486f, 26.0186f, 28.8333f, 22.3367f, 28.8333f);
                pathInstancePath2.cubicTo(18.6548f, 28.8333f, 15.67f, 25.8486f, 15.67f, 22.1667f);
                pathInstancePath2.cubicTo(15.67f, 18.4848f, 18.6548f, 15.5f, 22.3367f, 15.5f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(18.4522f, 18.9131f);
                pathInstancePath2.cubicTo(17.7141f, 19.7933f, 17.2696f, 20.9281f, 17.2696f, 22.1668f);
                pathInstancePath2.cubicTo(17.2696f, 24.965f, 19.538f, 27.2334f, 22.3363f, 27.2334f);
                pathInstancePath2.cubicTo(23.5749f, 27.2334f, 24.7097f, 26.789f, 25.5899f, 26.0508f);
                pathInstancePath2.lineTo(18.4522f, 18.9131f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(19.6635f, 17.8616f);
                pathInstancePath2.lineTo(26.6414f, 24.8396f);
                pathInstancePath2.cubicTo(27.1241f, 24.0637f, 27.4029f, 23.1478f, 27.4029f, 22.1668f);
                pathInstancePath2.cubicTo(27.4029f, 19.3685f, 25.1345f, 17.1001f, 22.3363f, 17.1001f);
                pathInstancePath2.cubicTo(21.3553f, 17.1001f, 20.4393f, 17.3789f, 19.6635f, 17.8616f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
