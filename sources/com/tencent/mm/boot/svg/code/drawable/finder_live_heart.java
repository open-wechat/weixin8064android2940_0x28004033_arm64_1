package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_heart extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(15.0541f, 8.35265f);
                pathInstancePath.lineTo(15.569f, 8.85554f);
                pathInstancePath.lineTo(15.9969f, 9.26209f);
                pathInstancePath.lineTo(16.6134f, 8.67365f);
                pathInstancePath.lineTo(16.9397f, 8.35265f);
                pathInstancePath.cubicTo(19.5432f, 5.74915f, 23.7643f, 5.74915f, 26.3678f, 8.35265f);
                pathInstancePath.cubicTo(28.9471f, 10.9319f, 28.9711f, 15.0989f, 26.4398f, 17.7077f);
                pathInstancePath.lineTo(16.9397f, 27.2088f);
                pathInstancePath.cubicTo(16.4591f, 27.6895f, 15.7028f, 27.7265f, 15.1797f, 27.3198f);
                pathInstancePath.lineTo(15.0541f, 27.2088f);
                pathInstancePath.lineTo(5.55351f, 17.7082f);
                pathInstancePath.cubicTo(3.02276f, 15.0989f, 3.04675f, 10.9319f, 5.62603f, 8.35265f);
                pathInstancePath.cubicTo(8.22953f, 5.74915f, 12.4506f, 5.74915f, 15.0541f, 8.35265f);
                pathInstancePath.close();
                pathInstancePath.moveTo(13.6399f, 9.76686f);
                pathInstancePath.cubicTo(11.8175f, 7.94441f, 8.86269f, 7.94441f, 7.04025f, 9.76686f);
                pathInstancePath.cubicTo(5.30121f, 11.5059f, 5.21974f, 14.2806f, 6.78682f, 16.0963f);
                pathInstancePath.lineTo(6.96772f, 16.294f);
                pathInstancePath.lineTo(15.9933f, 25.3254f);
                pathInstancePath.lineTo(25.0044f, 16.3149f);
                pathInstancePath.cubicTo(26.7144f, 14.5526f, 26.7563f, 11.7773f, 25.14f, 9.96425f);
                pathInstancePath.lineTo(24.9536f, 9.76686f);
                pathInstancePath.cubicTo(23.1963f, 8.0095f, 20.386f, 7.94674f, 18.5429f, 9.58899f);
                pathInstancePath.lineTo(18.3422f, 9.77847f);
                pathInstancePath.lineTo(17.9943f, 10.1204f);
                pathInstancePath.lineTo(16.0001f, 12.0239f);
                pathInstancePath.lineTo(14.1716f, 10.2863f);
                pathInstancePath.lineTo(13.6399f, 9.76686f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
