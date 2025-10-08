package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class sns_ad_icons_outlined_share extends c {
    private final int width = 19;
    private final int height = 19;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 19;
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
                paintInstancePaint3.setColor(-11048043);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.2528f, 2.74854f);
                pathInstancePath.cubicTo(10.4505f, 2.74854f, 10.6402f, 2.82657f, 10.7806f, 2.96568f);
                pathInstancePath.lineTo(16.1591f, 8.29311f);
                pathInstancePath.cubicTo(16.4307f, 8.56218f, 16.4536f, 8.9875f, 16.2262f, 9.28281f);
                pathInstancePath.lineTo(16.1591f, 9.35882f);
                pathInstancePath.lineTo(10.7806f, 14.6862f);
                pathInstancePath.cubicTo(10.4863f, 14.9777f, 10.0115f, 14.9755f, 9.71997f, 14.6812f);
                pathInstancePath.cubicTo(9.58086f, 14.5407f, 9.50282f, 14.3511f, 9.50282f, 14.1534f);
                pathInstancePath.lineTo(9.50282f, 11.6912f);
                pathInstancePath.cubicTo(7.74886f, 11.8322f, 5.18878f, 12.8685f, 3.85695f, 16.1164f);
                pathInstancePath.cubicTo(3.63568f, 16.656f, 3.09288f, 16.6513f, 2.97475f, 15.9519f);
                pathInstancePath.cubicTo(2.03989f, 10.4171f, 5.18878f, 6.66111f, 9.50282f, 5.9813f);
                pathInstancePath.lineTo(9.50282f, 3.49854f);
                pathInstancePath.cubicTo(9.50282f, 3.08432f, 9.83861f, 2.74854f, 10.2528f, 2.74854f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.4023f, 3.85851f);
                pathInstancePath.lineTo(10.4028f, 6.75058f);
                pathInstancePath.lineTo(9.64292f, 6.87033f);
                pathInstancePath.cubicTo(6.02375f, 7.44064f, 3.66079f, 10.26f, 3.71261f, 14.1896f);
                pathInstancePath.lineTo(3.71755f, 14.405f);
                pathInstancePath.cubicTo(4.91291f, 12.4453f, 6.9191f, 11.0675f, 9.21638f, 10.8145f);
                pathInstancePath.lineTo(10.4028f, 10.716f);
                pathInstancePath.lineTo(10.4023f, 13.793f);
                pathInstancePath.lineTo(15.4183f, 8.82576f);
                pathInstancePath.lineTo(10.4023f, 3.85851f);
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
