package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_video_cover_icon extends c {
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(0.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 0.0f);
                pathInstancePath.lineTo(24.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 24.0f);
                pathInstancePath.lineTo(0.0f, 0.0f);
                pathInstancePath.close();
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(17.538166f, 8.3f);
                pathInstancePath2.cubicTo(17.990835f, 8.3f, 18.375f, 8.675888f, 18.375f, 9.13957f);
                pathInstancePath2.lineTo(18.375f, 19.96043f);
                pathInstancePath2.cubicTo(18.375f, 20.4259f, 18.000338f, 20.8f, 17.538166f, 20.8f);
                pathInstancePath2.lineTo(2.336834f, 20.8f);
                pathInstancePath2.cubicTo(1.8841641f, 20.8f, 1.5f, 20.424112f, 1.5f, 19.96043f);
                pathInstancePath2.lineTo(1.5f, 9.13957f);
                pathInstancePath2.cubicTo(1.5f, 8.6741f, 1.8746632f, 8.3f, 2.336834f, 8.3f);
                pathInstancePath2.lineTo(17.538166f, 8.3f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(21.1875f, 4.5f);
                pathInstancePath2.cubicTo(21.739784f, 4.5f, 22.1875f, 4.9477153f, 22.1875f, 5.5f);
                pathInstancePath2.lineTo(22.1875f, 16.25f);
                pathInstancePath2.cubicTo(22.1875f, 16.802284f, 21.739784f, 17.25f, 21.1875f, 17.25f);
                pathInstancePath2.lineTo(19.6875f, 17.25f);
                pathInstancePath2.lineTo(19.6875f, 8.5f);
                pathInstancePath2.cubicTo(19.6875f, 7.6715727f, 19.015926f, 7.0f, 18.1875f, 7.0f);
                pathInstancePath2.lineTo(4.6875f, 7.0f);
                pathInstancePath2.lineTo(4.6875f, 5.5f);
                pathInstancePath2.cubicTo(4.6875f, 4.9477153f, 5.1352153f, 4.5f, 5.6875f, 4.5f);
                pathInstancePath2.lineTo(21.1875f, 4.5f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(17.109375f, 9.471875f);
                pathInstancePath2.lineTo(2.765625f, 9.471875f);
                pathInstancePath2.lineTo(2.765f, 15.995f);
                pathInstancePath2.lineTo(6.730613f, 13.025983f);
                pathInstancePath2.cubicTo(7.120893f, 12.733738f, 7.747653f, 12.747911f, 8.123856f, 13.053971f);
                pathInstancePath2.lineTo(11.900841f, 16.12674f);
                pathInstancePath2.lineTo(13.82643f, 14.610545f);
                pathInstancePath2.cubicTo(14.216424f, 14.303467f, 14.836923f, 14.309705f, 15.21552f, 14.624284f);
                pathInstancePath2.lineTo(17.109f, 16.219f);
                pathInstancePath2.lineTo(17.109375f, 9.471875f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
