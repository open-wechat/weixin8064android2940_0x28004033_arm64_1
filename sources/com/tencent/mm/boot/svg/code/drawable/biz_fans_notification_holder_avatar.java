package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class biz_fans_notification_holder_avatar extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 48;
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(48.0f, 0.0f);
                pathInstancePath.lineTo(48.0f, 48.0f);
                pathInstancePath.lineTo(0.0f, 48.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-1);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(31.4064f, 17.3356f);
                pathInstancePath2.cubicTo(30.2327f, 14.9549f, 27.2637f, 12.9172f, 23.902f, 12.9167f);
                pathInstancePath2.cubicTo(22.1378f, 12.9163f, 19.4429f, 13.5136f, 17.4292f, 15.9156f);
                pathInstancePath2.cubicTo(16.0844f, 17.5195f, 15.6316f, 19.3967f, 15.9152f, 21.2687f);
                pathInstancePath2.cubicTo(16.1097f, 22.5549f, 16.8361f, 24.2517f, 17.8751f, 25.325f);
                pathInstancePath2.cubicTo(18.2668f, 22.6041f, 19.7197f, 20.4642f, 21.6247f, 18.8913f);
                pathInstancePath2.cubicTo(25.0642f, 16.2994f, 28.7362f, 16.4462f, 31.4064f, 17.3356f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint5.setColor(-1);
                Path pathInstancePath3 = c.instancePath(looper);
                pathInstancePath3.moveTo(34.0903f, 21.4176f);
                pathInstancePath3.cubicTo(31.9859f, 18.7238f, 28.3482f, 17.9701f, 25.0644f, 19.1713f);
                pathInstancePath3.cubicTo(25.1701f, 19.2028f, 25.2761f, 19.2339f, 25.3816f, 19.2691f);
                pathInstancePath3.cubicTo(30.2435f, 20.9029f, 32.8711f, 26.1056f, 31.2507f, 30.8894f);
                pathInstancePath3.cubicTo(30.8195f, 32.162f, 30.1292f, 33.275f, 29.2594f, 34.1951f);
                pathInstancePath3.cubicTo(30.3071f, 33.909f, 31.3792f, 33.5f, 32.2989f, 32.8009f);
                pathInstancePath3.cubicTo(36.0017f, 29.9866f, 36.7305f, 24.7973f, 34.0903f, 21.4176f);
                pathInstancePath3.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 2);
                canvas.drawPath(pathInstancePath3, paintInstancePaint5);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint6.setColor(-1);
                Path pathInstancePath4 = c.instancePath(looper);
                pathInstancePath4.moveTo(23.8926f, 30.0234f);
                pathInstancePath4.cubicTo(23.1538f, 30.0234f, 22.4383f, 29.9396f, 21.7499f, 29.7879f);
                pathInstancePath4.cubicTo(21.6659f, 29.7709f, 21.5793f, 29.7609f, 21.4895f, 29.7648f);
                pathInstancePath4.cubicTo(21.2855f, 29.7735f, 21.1027f, 29.843f, 20.9319f, 29.951f);
                pathInstancePath4.lineTo(18.6614f, 31.3867f);
                pathInstancePath4.cubicTo(18.5978f, 31.4266f, 18.5363f, 31.4579f, 18.4592f, 31.4612f);
                pathInstancePath4.cubicTo(18.2629f, 31.4696f, 18.0975f, 31.3181f, 18.089f, 31.124f);
                pathInstancePath4.cubicTo(18.0852f, 31.0363f, 18.1167f, 30.9478f, 18.1351f, 30.8636f);
                pathInstancePath4.cubicTo(18.1462f, 30.8132f, 18.3868f, 29.7368f, 18.5368f, 29.0653f);
                pathInstancePath4.cubicTo(18.5543f, 28.9897f, 18.568f, 28.9169f, 18.5647f, 28.8392f);
                pathInstancePath4.cubicTo(18.5545f, 28.6056f, 18.4301f, 28.4038f, 18.2482f, 28.2829f);
                pathInstancePath4.cubicTo(15.8552f, 26.6734f, 14.2142f, 24.1442f, 13.853f, 21.544f);
                pathInstancePath4.cubicTo(13.2515f, 22.4771f, 12.9309f, 23.2186f, 12.6172f, 24.2996f);
                pathInstancePath4.cubicTo(11.4475f, 28.3333f, 14.0077f, 33.1657f, 18.1857f, 34.5193f);
                pathInstancePath4.cubicTo(22.9906f, 36.0758f, 27.5753f, 34.3286f, 29.1592f, 30.2978f);
                pathInstancePath4.cubicTo(29.3516f, 29.8082f, 29.5621f, 28.9769f, 29.6059f, 28.2862f);
                pathInstancePath4.cubicTo(27.9233f, 29.5072f, 26.1418f, 30.0234f, 23.8926f, 30.0234f);
                pathInstancePath4.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
                canvas.drawPath(pathInstancePath4, paintInstancePaint6);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
