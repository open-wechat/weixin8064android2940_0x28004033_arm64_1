package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class gift_effect_on_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                pathInstancePath.moveTo(19.029f, 15.9995f);
                pathInstancePath.lineTo(19.7862f, 18.2133f);
                pathInstancePath.lineTo(22.0f, 18.9705f);
                pathInstancePath.lineTo(19.7862f, 19.7278f);
                pathInstancePath.lineTo(19.029f, 21.9995f);
                pathInstancePath.lineTo(18.2717f, 19.7278f);
                pathInstancePath.lineTo(16.0f, 18.9705f);
                pathInstancePath.lineTo(18.2717f, 18.2133f);
                pathInstancePath.lineTo(19.029f, 15.9995f);
                pathInstancePath.close();
                pathInstancePath.moveTo(9.89283f, 12.6925f);
                pathInstancePath.lineTo(11.3072f, 14.1066f);
                pathInstancePath.lineTo(3.70851f, 21.7066f);
                pathInstancePath.lineTo(2.29417f, 20.2925f);
                pathInstancePath.lineTo(9.89283f, 12.6925f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.1436f, 0.995726f);
                pathInstancePath.lineTo(12.2258f, 1.04802f);
                pathInstancePath.lineTo(16.1624f, 4.00102f);
                pathInstancePath.lineTo(20.7618f, 2.48031f);
                pathInstancePath.cubicTo(21.23f, 2.32545f, 21.6747f, 2.77018f, 21.5199f, 3.23838f);
                pathInstancePath.lineTo(19.9984f, 7.83708f);
                pathInstancePath.lineTo(22.9522f, 11.7744f);
                pathInstancePath.cubicTo(23.2326f, 12.1482f, 22.9959f, 12.6702f, 22.5562f, 12.7291f);
                pathInstancePath.lineTo(22.4589f, 12.7344f);
                pathInstancePath.lineTo(17.5915f, 12.6256f);
                pathInstancePath.lineTo(14.8193f, 16.572f);
                pathInstancePath.cubicTo(14.552f, 16.9525f, 13.9846f, 16.8921f, 13.7904f, 16.4937f);
                pathInstancePath.lineTo(13.7568f, 16.4096f);
                pathInstancePath.lineTo(12.2641f, 11.7346f);
                pathInstancePath.lineTo(7.59059f, 10.2434f);
                pathInstancePath.cubicTo(7.14758f, 10.1019f, 7.03575f, 9.54245f, 7.35795f, 9.23813f);
                pathInstancePath.lineTo(7.42821f, 9.18087f);
                pathInstancePath.lineTo(11.3739f, 6.40801f);
                pathInstancePath.lineTo(11.2658f, 1.54124f);
                pathInstancePath.cubicTo(11.2554f, 1.07408f, 11.7518f, 0.787545f, 12.1436f, 0.995726f);
                pathInstancePath.close();
                pathInstancePath.moveTo(4.03913f, 1.99952f);
                pathInstancePath.lineTo(4.50863f, 3.49089f);
                pathInstancePath.lineTo(6.0f, 4.03864f);
                pathInstancePath.lineTo(4.50863f, 4.50815f);
                pathInstancePath.lineTo(4.03913f, 5.99952f);
                pathInstancePath.lineTo(3.49137f, 4.50815f);
                pathInstancePath.lineTo(2.0f, 4.03864f);
                pathInstancePath.lineTo(3.49137f, 3.49089f);
                pathInstancePath.lineTo(4.03913f, 1.99952f);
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
