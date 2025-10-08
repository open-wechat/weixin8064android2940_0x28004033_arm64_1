package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_gift_effects_off extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16777216);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.172635f, 12.978837f);
            pathInstancePath.lineTo(11.021163f, 13.827365f);
            pathInstancePath.lineTo(3.424264f, 21.424265f);
            pathInstancePath.lineTo(2.575736f, 20.575735f);
            pathInstancePath.lineTo(10.172635f, 12.978837f);
            pathInstancePath.close();
            pathInstancePath.moveTo(11.265788f, 1.5417222f);
            pathInstancePath.cubicTo(11.2554245f, 1.0745648f, 11.751819f, 0.78802764f, 12.143626f, 0.9962085f);
            pathInstancePath.lineTo(12.225761f, 1.0485053f);
            pathInstancePath.lineTo(16.162392f, 4.0015035f);
            pathInstancePath.lineTo(20.761795f, 2.4807968f);
            pathInstancePath.cubicTo(21.229996f, 2.3259351f, 21.674723f, 2.7706614f, 21.519861f, 3.2388616f);
            pathInstancePath.lineTo(19.998447f, 7.837558f);
            pathInstancePath.lineTo(22.952152f, 11.774896f);
            pathInstancePath.cubicTo(23.232609f, 12.1486435f, 22.995913f, 12.670645f, 22.556162f, 12.729556f);
            pathInstancePath.lineTo(22.458935f, 12.734869f);
            pathInstancePath.lineTo(17.591455f, 12.626085f);
            pathInstancePath.lineTo(14.819308f, 16.572449f);
            pathInstancePath.cubicTo(14.551998f, 16.952982f, 13.984641f, 16.892616f, 13.790436f, 16.494226f);
            pathInstancePath.lineTo(13.75677f, 16.410072f);
            pathInstancePath.lineTo(12.264112f, 11.73513f);
            pathInstancePath.lineTo(7.590585f, 10.243887f);
            pathInstancePath.cubicTo(7.1475835f, 10.102428f, 7.035746f, 9.542936f, 7.3579507f, 9.238612f);
            pathInstancePath.lineTo(7.4282093f, 9.181349f);
            pathInstancePath.lineTo(11.373865f, 6.4084954f);
            pathInstancePath.close();
            pathInstancePath.moveTo(12.492508f, 2.7485106f);
            pathInstancePath.lineTo(12.58059f, 6.7033114f);
            pathInstancePath.cubicTo(12.58429f, 6.8700585f, 12.518498f, 7.029194f, 12.401687f, 7.1441846f);
            pathInstancePath.lineTo(12.325625f, 7.2075896f);
            pathInstancePath.lineTo(9.106881f, 9.467439f);
            pathInstancePath.lineTo(12.924265f, 10.687337f);
            pathInstancePath.cubicTo(13.078439f, 10.7365675f, 13.204808f, 10.845447f, 13.276836f, 10.987437f);
            pathInstancePath.lineTo(13.31332f, 11.076392f);
            pathInstancePath.lineTo(14.532511f, 14.893069f);
            pathInstancePath.lineTo(16.793068f, 11.675032f);
            pathInstancePath.cubicTo(16.888939f, 11.538551f, 17.036263f, 11.449397f, 17.198503f, 11.426039f);
            pathInstancePath.lineTo(17.297346f, 11.420067f);
            pathInstancePath.lineTo(21.25144f, 11.507442f);
            pathInstancePath.lineTo(18.8504f, 8.308087f);
            pathInstancePath.cubicTo(18.752144f, 8.177147f, 18.71249f, 8.013034f, 18.737701f, 7.854032f);
            pathInstancePath.lineTo(18.760662f, 7.7595506f);
            pathInstancePath.lineTo(20.005518f, 3.9951398f);
            pathInstancePath.lineTo(16.241108f, 5.239995f);
            pathInstancePath.cubicTo(16.054596f, 5.3016853f, 15.849699f, 5.268165f, 15.69257f, 5.150256f);
            pathInstancePath.lineTo(12.492508f, 2.7485106f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
