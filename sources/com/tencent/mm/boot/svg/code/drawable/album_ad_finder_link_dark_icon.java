package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class album_ad_finder_link_dark_icon extends c {
    private final int width = 13;
    private final int height = 13;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 13;
        }
        if (i16 != 2) {
            return 0;
        }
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
        paintInstancePaint3.setColor(1291845631);
        paintInstancePaint3.setColor(1291845631);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.45704f, 2.73414f);
        pathInstancePath.cubicTo(1.68996f, 2.16918f, 2.0545f, 2.02672f, 2.31883f, 2.00668f);
        pathInstancePath.cubicTo(2.90221f, 1.9693f, 3.83008f, 2.35551f, 5.9052f, 5.80051f);
        pathInstancePath.cubicTo(6.05747f, 6.05309f, 6.29176f, 6.4526f, 6.49836f, 6.80689f);
        pathInstancePath.cubicTo(6.70496f, 6.4526f, 6.93926f, 6.05309f, 7.09152f, 5.80051f);
        pathInstancePath.cubicTo(9.16664f, 2.35551f, 10.0945f, 1.9693f, 10.6779f, 2.00668f);
        pathInstancePath.cubicTo(10.9422f, 2.02672f, 11.3068f, 2.16918f, 11.5397f, 2.73414f);
        pathInstancePath.cubicTo(12.1361f, 4.17605f, 11.2158f, 8.56139f, 10.2884f, 10.1918f);
        pathInstancePath.cubicTo(10.0397f, 10.631f, 9.68307f, 11.0005f, 9.15039f, 10.9973f);
        pathInstancePath.cubicTo(8.10452f, 10.9973f, 7.06454f, 9.43229f, 6.49836f, 8.41358f);
        pathInstancePath.cubicTo(5.93219f, 9.43229f, 4.89221f, 10.9973f, 3.84633f, 10.9973f);
        pathInstancePath.cubicTo(3.31365f, 11.0005f, 2.95705f, 10.631f, 2.70829f, 10.1918f);
        pathInstancePath.cubicTo(1.78096f, 8.56139f, 0.860669f, 4.17605f, 1.45704f, 2.73414f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.09322f, 6.28962f);
        pathInstancePath.cubicTo(4.0698f, 4.59059f, 3.37386f, 3.72408f, 2.90858f, 3.29323f);
        pathInstancePath.cubicTo(2.68144f, 3.08292f, 2.53723f, 3.003f, 2.46581f, 2.97294f);
        pathInstancePath.cubicTo(2.44115f, 2.96257f, 2.42348f, 2.95725f, 2.41057f, 2.95462f);
        pathInstancePath.lineTo(2.40634f, 2.96001f);
        pathInstancePath.cubicTo(2.3907f, 2.98051f, 2.36373f, 3.02188f, 2.3334f, 3.09544f);
        pathInstancePath.lineTo(2.33299f, 3.09643f);
        pathInstancePath.cubicTo(2.26285f, 3.26602f, 2.20204f, 3.64473f, 2.21813f, 4.25338f);
        pathInstancePath.cubicTo(2.2334f, 4.83078f, 2.31405f, 5.51453f, 2.44365f, 6.22132f);
        pathInstancePath.cubicTo(2.70801f, 7.66308f, 3.14639f, 9.04475f, 3.53225f, 9.72316f);
        pathInstancePath.lineTo(3.53309f, 9.72463f);
        pathInstancePath.cubicTo(3.62266f, 9.88277f, 3.70111f, 9.97154f, 3.75666f, 10.0152f);
        pathInstancePath.cubicTo(3.7972f, 10.0471f, 3.81543f, 10.0495f, 3.84061f, 10.0494f);
        pathInstancePath.lineTo(3.84633f, 10.0493f);
        pathInstancePath.cubicTo(3.88926f, 10.0493f, 4.05625f, 10.0157f, 4.35266f, 9.75184f);
        pathInstancePath.cubicTo(4.63084f, 9.50417f, 4.91729f, 9.14697f, 5.18521f, 8.74853f);
        pathInstancePath.cubicTo(5.44875f, 8.35659f, 5.6716f, 7.95912f, 5.8297f, 7.65635f);
        pathInstancePath.cubicTo(5.84044f, 7.63578f, 5.85086f, 7.61568f, 5.86095f, 7.5961f);
        pathInstancePath.lineTo(5.72313f, 7.35925f);
        pathInstancePath.cubicTo(5.50628f, 6.98705f, 5.25218f, 6.55331f, 5.09322f, 6.28962f);
        pathInstancePath.close();
        pathInstancePath.moveTo(7.90351f, 6.28962f);
        pathInstancePath.cubicTo(8.92693f, 4.59059f, 9.62286f, 3.72408f, 10.0881f, 3.29323f);
        pathInstancePath.cubicTo(10.3153f, 3.08292f, 10.4595f, 3.003f, 10.5309f, 2.97294f);
        pathInstancePath.cubicTo(10.5556f, 2.96257f, 10.5732f, 2.95725f, 10.5861f, 2.95462f);
        pathInstancePath.lineTo(10.5904f, 2.96001f);
        pathInstancePath.cubicTo(10.606f, 2.98051f, 10.633f, 3.02188f, 10.6633f, 3.09544f);
        pathInstancePath.lineTo(10.6637f, 3.09643f);
        pathInstancePath.cubicTo(10.7339f, 3.26602f, 10.7947f, 3.64473f, 10.7786f, 4.25338f);
        pathInstancePath.cubicTo(10.7633f, 4.83078f, 10.6827f, 5.51453f, 10.5531f, 6.22132f);
        pathInstancePath.cubicTo(10.2887f, 7.66308f, 9.85033f, 9.04475f, 9.46447f, 9.72316f);
        pathInstancePath.lineTo(9.46364f, 9.72463f);
        pathInstancePath.cubicTo(9.37406f, 9.88277f, 9.29562f, 9.97154f, 9.24006f, 10.0152f);
        pathInstancePath.cubicTo(9.19952f, 10.0471f, 9.1813f, 10.0495f, 9.15611f, 10.0494f);
        pathInstancePath.lineTo(9.15039f, 10.0493f);
        pathInstancePath.cubicTo(9.10746f, 10.0493f, 8.94047f, 10.0157f, 8.64407f, 9.75184f);
        pathInstancePath.cubicTo(8.36589f, 9.50417f, 8.07943f, 9.14697f, 7.81151f, 8.74853f);
        pathInstancePath.cubicTo(7.54797f, 8.35659f, 7.32512f, 7.95912f, 7.16703f, 7.65635f);
        pathInstancePath.cubicTo(7.15628f, 7.63578f, 7.14586f, 7.61568f, 7.13577f, 7.5961f);
        pathInstancePath.lineTo(7.27359f, 7.35925f);
        pathInstancePath.cubicTo(7.49045f, 6.98705f, 7.74454f, 6.55331f, 7.90351f, 6.28962f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
