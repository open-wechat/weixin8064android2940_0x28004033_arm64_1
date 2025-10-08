package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class default_notify_message_contact extends c {
    private final int width = 191;
    private final int height = 191;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 191;
        }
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint2, looper);
            paintInstancePaint3.setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint3, looper);
            paintInstancePaint4.setColor(-1);
            paintInstancePaint5.setColor(-6842473);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(3.5f, 7.5f);
            pathInstancePath.lineTo(178.5f, 7.5f);
            pathInstancePath.lineTo(178.5f, 177.5f);
            pathInstancePath.lineTo(3.5f, 177.5f);
            pathInstancePath.lineTo(3.5f, 7.5f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.drawPath(pathInstancePath, paintInstancePaint5);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint6.setColor(-686547);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(191.0f, 0.0f);
            pathInstancePath2.lineTo(191.0f, 191.0f);
            pathInstancePath2.lineTo(0.0f, 191.0f);
            pathInstancePath2.lineTo(0.0f, 0.0f);
            pathInstancePath2.lineTo(191.0f, 0.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(143.50204f, 51.92406f);
            pathInstancePath2.lineTo(55.177776f, 79.67322f);
            pathInstancePath2.lineTo(55.177776f, 108.65085f);
            pathInstancePath2.lineTo(71.7024f, 113.94841f);
            pathInstancePath2.lineTo(70.50466f, 117.91833f);
            pathInstancePath2.cubicTo(68.771225f, 123.66382f, 71.968994f, 129.74753f, 77.638115f, 131.50388f);
            pathInstancePath2.lineTo(96.88131f, 137.46565f);
            pathInstancePath2.cubicTo(102.55444f, 139.22325f, 108.55855f, 135.99077f, 110.29208f, 130.24493f);
            pathInstancePath2.lineTo(111.371895f, 126.665886f);
            pathInstancePath2.lineTo(143.50204f, 136.96637f);
            pathInstancePath2.cubicTo(146.29303f, 137.86111f, 148.55556f, 136.22597f, 148.55556f, 133.26476f);
            pathInstancePath2.lineTo(148.55556f, 55.65808f);
            pathInstancePath2.cubicTo(148.55556f, 52.718987f, 146.2936f, 51.04703f, 143.50204f, 51.92406f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(77.58325f, 115.833725f);
            pathInstancePath2.lineTo(105.589226f, 124.81204f);
            pathInstancePath2.lineTo(104.67921f, 127.869804f);
            pathInstancePath2.cubicTo(103.85574f, 130.63673f, 101.00234f, 132.19417f, 98.304535f, 131.34686f);
            pathInstancePath2.lineTo(80.01574f, 125.60284f);
            pathInstancePath2.cubicTo(77.32027f, 124.756256f, 75.80068f, 121.823364f, 76.6236f, 119.05828f);
            pathInstancePath2.lineTo(77.58325f, 115.833725f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(42.444443f, 80.42022f);
            pathInstancePath2.lineTo(42.444443f, 108.45738f);
            pathInstancePath2.cubicTo(42.444443f, 111.37789f, 44.49037f, 112.57163f, 47.03692f, 111.11062f);
            pathInstancePath2.lineTo(53.055557f, 107.65758f);
            pathInstancePath2.lineTo(53.055557f, 81.22003f);
            pathInstancePath2.lineTo(47.03692f, 77.76699f);
            pathInstancePath2.cubicTo(44.500565f, 76.31182f, 42.444443f, 77.51847f, 42.444443f, 80.42022f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint6);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
