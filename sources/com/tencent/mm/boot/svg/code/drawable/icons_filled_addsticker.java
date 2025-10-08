package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_addsticker extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 72;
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
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(58.153847f, 37.384617f);
                pathInstancePath.cubicTo(65.800865f, 37.384617f, 72.0f, 43.583748f, 72.0f, 51.23077f);
                pathInstancePath.cubicTo(72.0f, 58.87779f, 65.800865f, 65.07692f, 58.153847f, 65.07692f);
                pathInstancePath.cubicTo(50.50683f, 65.07692f, 44.307693f, 58.87779f, 44.307693f, 51.23077f);
                pathInstancePath.cubicTo(44.307693f, 43.583748f, 50.50683f, 37.384617f, 58.153847f, 37.384617f);
                pathInstancePath.close();
                pathInstancePath.moveTo(27.692308f, 6.923077f);
                pathInstancePath.cubicTo(42.986347f, 6.923077f, 55.384617f, 19.321346f, 55.384617f, 34.615383f);
                pathInstancePath.lineTo(55.38238f, 34.84549f);
                pathInstancePath.cubicTo(47.525196f, 36.16478f, 41.53846f, 42.99864f, 41.53846f, 51.23077f);
                pathInstancePath.cubicTo(41.53846f, 53.554977f, 42.01568f, 55.767723f, 42.877472f, 57.77637f);
                pathInstancePath.cubicTo(38.517075f, 60.641308f, 33.299294f, 62.307693f, 27.692308f, 62.307693f);
                pathInstancePath.cubicTo(12.398269f, 62.307693f, 0.0f, 49.909424f, 0.0f, 34.615383f);
                pathInstancePath.cubicTo(0.0f, 19.321346f, 12.398269f, 6.923077f, 27.692308f, 6.923077f);
                pathInstancePath.close();
                pathInstancePath.moveTo(59.746155f, 42.923077f);
                pathInstancePath.lineTo(56.423077f, 42.923077f);
                pathInstancePath.lineTo(56.420307f, 49.5f);
                pathInstancePath.lineTo(49.846153f, 49.5f);
                pathInstancePath.lineTo(49.846153f, 52.82308f);
                pathInstancePath.lineTo(56.420307f, 52.82308f);
                pathInstancePath.lineTo(56.423077f, 59.53846f);
                pathInstancePath.lineTo(59.746155f, 59.53846f);
                pathInstancePath.lineTo(59.743385f, 52.82308f);
                pathInstancePath.lineTo(66.46154f, 52.82308f);
                pathInstancePath.lineTo(66.46154f, 49.5f);
                pathInstancePath.lineTo(59.743385f, 49.5f);
                pathInstancePath.lineTo(59.746155f, 42.923077f);
                pathInstancePath.close();
                pathInstancePath.moveTo(42.860985f, 37.384617f);
                pathInstancePath.lineTo(12.523629f, 37.384617f);
                pathInstancePath.cubicTo(13.223176f, 45.14746f, 19.747326f, 51.23077f, 27.692308f, 51.23077f);
                pathInstancePath.cubicTo(35.63729f, 51.23077f, 42.161438f, 45.14746f, 42.860985f, 37.384617f);
                pathInstancePath.close();
                pathInstancePath.moveTo(18.0f, 22.153847f);
                pathInstancePath.cubicTo(15.705894f, 22.153847f, 13.846154f, 24.013586f, 13.846154f, 26.307692f);
                pathInstancePath.cubicTo(13.846154f, 28.601799f, 15.705894f, 30.461538f, 18.0f, 30.461538f);
                pathInstancePath.cubicTo(20.294106f, 30.461538f, 22.153847f, 28.601799f, 22.153847f, 26.307692f);
                pathInstancePath.cubicTo(22.153847f, 24.013586f, 20.294106f, 22.153847f, 18.0f, 22.153847f);
                pathInstancePath.close();
                pathInstancePath.moveTo(37.384617f, 22.153847f);
                pathInstancePath.cubicTo(35.09051f, 22.153847f, 33.23077f, 24.013586f, 33.23077f, 26.307692f);
                pathInstancePath.cubicTo(33.23077f, 28.601799f, 35.09051f, 30.461538f, 37.384617f, 30.461538f);
                pathInstancePath.cubicTo(39.678722f, 30.461538f, 41.53846f, 28.601799f, 41.53846f, 26.307692f);
                pathInstancePath.cubicTo(41.53846f, 24.013586f, 39.678722f, 22.153847f, 37.384617f, 22.153847f);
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
