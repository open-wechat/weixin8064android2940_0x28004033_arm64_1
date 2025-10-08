package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_view_setting_icon_regular extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.6667f, 18.6667f);
        pathInstancePath.cubicTo(12.6014f, 18.6667f, 14.2153f, 20.0402f, 14.5864f, 21.8652f);
        pathInstancePath.lineTo(29.3334f, 21.8667f);
        pathInstancePath.lineTo(29.3334f, 23.4667f);
        pathInstancePath.lineTo(14.5867f, 23.4668f);
        pathInstancePath.cubicTo(14.216f, 25.2925f, 12.6019f, 26.6667f, 10.6667f, 26.6667f);
        pathInstancePath.cubicTo(8.73163f, 26.6667f, 7.11745f, 25.2925f, 6.74679f, 23.4668f);
        pathInstancePath.lineTo(2.66675f, 23.4667f);
        pathInstancePath.lineTo(2.66675f, 21.8667f);
        pathInstancePath.lineTo(6.74706f, 21.8652f);
        pathInstancePath.cubicTo(7.11824f, 20.0402f, 8.7321f, 18.6667f, 10.6667f, 18.6667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.6667f, 20.2667f);
        pathInstancePath.cubicTo(9.34126f, 20.2667f, 8.26675f, 21.3412f, 8.26675f, 22.6667f);
        pathInstancePath.cubicTo(8.26675f, 23.9922f, 9.34126f, 25.0667f, 10.6667f, 25.0667f);
        pathInstancePath.cubicTo(11.9922f, 25.0667f, 13.0667f, 23.9922f, 13.0667f, 22.6667f);
        pathInstancePath.cubicTo(13.0667f, 21.3412f, 11.9922f, 20.2667f, 10.6667f, 20.2667f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3334f, 5.33334f);
        pathInstancePath.cubicTo(24.007f, 5.33334f, 26.221f, 7.30055f, 26.6071f, 9.86644f);
        pathInstancePath.lineTo(29.3334f, 9.86668f);
        pathInstancePath.lineTo(29.3334f, 11.4667f);
        pathInstancePath.lineTo(26.6073f, 11.4656f);
        pathInstancePath.cubicTo(26.2218f, 14.0321f, 24.0074f, 16.0f, 21.3334f, 16.0f);
        pathInstancePath.cubicTo(18.6594f, 16.0f, 16.445f, 14.0321f, 16.0595f, 11.4656f);
        pathInstancePath.lineTo(2.66675f, 11.4667f);
        pathInstancePath.lineTo(2.66675f, 9.86668f);
        pathInstancePath.lineTo(16.0597f, 9.86644f);
        pathInstancePath.cubicTo(16.4458f, 7.30055f, 18.6599f, 5.33334f, 21.3334f, 5.33334f);
        pathInstancePath.close();
        pathInstancePath.moveTo(21.3334f, 6.93334f);
        pathInstancePath.cubicTo(19.2716f, 6.93334f, 17.6001f, 8.60481f, 17.6001f, 10.6667f);
        pathInstancePath.cubicTo(17.6001f, 12.7285f, 19.2716f, 14.4f, 21.3334f, 14.4f);
        pathInstancePath.cubicTo(23.3953f, 14.4f, 25.0667f, 12.7285f, 25.0667f, 10.6667f);
        pathInstancePath.cubicTo(25.0667f, 8.60481f, 23.3953f, 6.93334f, 21.3334f, 6.93334f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
