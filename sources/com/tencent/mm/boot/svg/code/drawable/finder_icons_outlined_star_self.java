package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_icons_outlined_star_self extends c {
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-436207616);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(22.0f, 20.8f);
                pathInstancePath.lineTo(22.0f, 22.0f);
                pathInstancePath.lineTo(15.5f, 22.0f);
                pathInstancePath.lineTo(15.5f, 20.8f);
                pathInstancePath.lineTo(22.0f, 20.8f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.442566f, 3.1977727f);
                pathInstancePath.cubicTo(12.639778f, 3.2951028f, 12.799406f, 3.4547305f, 12.896736f, 3.651943f);
                pathInstancePath.lineTo(15.232819f, 8.385364f);
                pathInstancePath.lineTo(20.456459f, 9.144403f);
                pathInstancePath.cubicTo(21.003004f, 9.223821f, 21.381685f, 9.731263f, 21.302267f, 10.277808f);
                pathInstancePath.cubicTo(21.270643f, 10.495445f, 21.168156f, 10.696588f, 21.010672f, 10.850097f);
                pathInstancePath.lineTo(17.881338f, 13.899285f);
                pathInstancePath.lineTo(16.16334f, 13.899285f);
                pathInstancePath.lineTo(19.883f, 10.273f);
                pathInstancePath.lineTo(14.435941f, 9.482173f);
                pathInstancePath.lineTo(12.0f, 4.547f);
                pathInstancePath.lineTo(9.564059f, 9.482173f);
                pathInstancePath.lineTo(4.116f, 10.273f);
                pathInstancePath.lineTo(8.058566f, 14.115607f);
                pathInstancePath.lineTo(7.127f, 19.541f);
                pathInstancePath.lineTo(12.0f, 16.979227f);
                pathInstancePath.lineTo(13.999339f, 18.030285f);
                pathInstancePath.lineTo(13.999339f, 19.385286f);
                pathInstancePath.lineTo(12.0f, 18.334957f);
                pathInstancePath.lineTo(7.3278346f, 20.79126f);
                pathInstancePath.cubicTo(6.8389897f, 21.048262f, 6.2343626f, 20.860315f, 5.9773617f, 20.37147f);
                pathInstancePath.cubicTo(5.875023f, 20.17681f, 5.839708f, 19.953842f, 5.876885f, 19.737083f);
                pathInstancePath.lineTo(6.7691894f, 14.534551f);
                pathInstancePath.lineTo(2.9893277f, 10.850097f);
                pathInstancePath.cubicTo(2.5938442f, 10.464595f, 2.5857518f, 9.831482f, 2.9712532f, 9.435999f);
                pathInstancePath.cubicTo(3.1247616f, 9.278515f, 3.3259041f, 9.176027f, 3.5435412f, 9.144403f);
                pathInstancePath.lineTo(8.767181f, 8.385364f);
                pathInstancePath.lineTo(11.103264f, 3.651943f);
                pathInstancePath.cubicTo(11.347686f, 3.1566894f, 11.947312f, 2.9533503f, 12.442566f, 3.1977727f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.0f, 18.1f);
                pathInstancePath.lineTo(22.0f, 19.3f);
                pathInstancePath.lineTo(15.5f, 19.3f);
                pathInstancePath.lineTo(15.5f, 18.1f);
                pathInstancePath.lineTo(22.0f, 18.1f);
                pathInstancePath.close();
                pathInstancePath.moveTo(22.0f, 15.4f);
                pathInstancePath.lineTo(22.0f, 16.6f);
                pathInstancePath.lineTo(15.5f, 16.6f);
                pathInstancePath.lineTo(15.5f, 15.4f);
                pathInstancePath.lineTo(22.0f, 15.4f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
