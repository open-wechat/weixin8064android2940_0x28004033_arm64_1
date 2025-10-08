package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class game_msg_top_tip extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        pathInstancePath.moveTo(10.0001f, 4.0f);
        pathInstancePath.cubicTo(10.0001f, 2.89543f, 10.8955f, 2.0f, 12.0001f, 2.0f);
        pathInstancePath.cubicTo(13.1047f, 2.0f, 14.0001f, 2.89543f, 14.0001f, 4.0f);
        pathInstancePath.cubicTo(14.0001f, 4.11304f, 13.9907f, 4.22388f, 13.9727f, 4.3318f);
        pathInstancePath.cubicTo(16.3174f, 5.14769f, 18.0001f, 7.37734f, 18.0001f, 10.0f);
        pathInstancePath.lineTo(18.0001f, 14.0f);
        pathInstancePath.cubicTo(18.0001f, 15.4693f, 18.5398f, 16.9386f, 19.6192f, 18.4079f);
        pathInstancePath.cubicTo(19.7453f, 18.5796f, 19.8134f, 18.787f, 19.8134f, 19.0f);
        pathInstancePath.cubicTo(19.8134f, 19.5523f, 19.3656f, 20.0f, 18.8133f, 20.0f);
        pathInstancePath.lineTo(13.0001f, 20.0f);
        pathInstancePath.lineTo(12.0001f, 20.0f);
        pathInstancePath.lineTo(5.1868f, 20.0f);
        pathInstancePath.cubicTo(4.97382f, 20.0f, 4.7664f, 19.932f, 4.59476f, 19.8059f);
        pathInstancePath.cubicTo(4.14969f, 19.4789f, 4.05396f, 18.8531f, 4.38093f, 18.408f);
        pathInstancePath.cubicTo(5.46036f, 16.9386f, 6.00009f, 15.4693f, 6.00009f, 14.0f);
        pathInstancePath.lineTo(6.00009f, 10.0f);
        pathInstancePath.cubicTo(6.00009f, 7.37734f, 7.6828f, 5.14769f, 10.0275f, 4.3318f);
        pathInstancePath.cubicTo(10.0095f, 4.22388f, 10.0001f, 4.11304f, 10.0001f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.0001f, 20.0f);
        pathInstancePath.lineTo(13.0001f, 20.2f);
        pathInstancePath.cubicTo(13.0001f, 20.7523f, 12.5524f, 21.2f, 12.0001f, 21.2f);
        pathInstancePath.cubicTo(11.4478f, 21.2f, 11.0001f, 20.7523f, 11.0001f, 20.2f);
        pathInstancePath.lineTo(11.0001f, 20.0f);
        pathInstancePath.lineTo(13.0001f, 20.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(12.0001f, 18.8f);
        pathInstancePath.lineTo(18.4259f, 18.8f);
        pathInstancePath.cubicTo(17.3516f, 17.2356f, 16.8001f, 15.6304f, 16.8001f, 14.0f);
        pathInstancePath.lineTo(16.8001f, 10.0f);
        pathInstancePath.cubicTo(16.8001f, 7.94087f, 15.4915f, 6.13088f, 13.5783f, 5.46516f);
        pathInstancePath.lineTo(12.6224f, 5.13252f);
        pathInstancePath.lineTo(12.7891f, 4.13419f);
        pathInstancePath.cubicTo(12.7964f, 4.0905f, 12.8001f, 4.04575f, 12.8001f, 4.00001f);
        pathInstancePath.cubicTo(12.8001f, 3.55818f, 12.4419f, 3.20001f, 12.0001f, 3.20001f);
        pathInstancePath.cubicTo(11.5583f, 3.20001f, 11.2001f, 3.55818f, 11.2001f, 4.00001f);
        pathInstancePath.cubicTo(11.2001f, 4.04575f, 11.2038f, 4.0905f, 11.2111f, 4.13419f);
        pathInstancePath.lineTo(11.3778f, 5.13252f);
        pathInstancePath.lineTo(10.4219f, 5.46516f);
        pathInstancePath.cubicTo(8.50871f, 6.13088f, 7.20009f, 7.94087f, 7.20009f, 10.0f);
        pathInstancePath.lineTo(7.20009f, 14.0f);
        pathInstancePath.cubicTo(7.20009f, 15.6303f, 6.64859f, 17.2355f, 5.57431f, 18.8f);
        pathInstancePath.lineTo(12.0001f, 18.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
