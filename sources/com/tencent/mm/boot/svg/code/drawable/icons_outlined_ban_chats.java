package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_ban_chats extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(51.0f, 36.0f);
        pathInstancePath.cubicTo(59.285156f, 36.0f, 66.0f, 42.714844f, 66.0f, 51.0f);
        pathInstancePath.cubicTo(66.0f, 59.285156f, 59.285156f, 66.0f, 51.0f, 66.0f);
        pathInstancePath.cubicTo(42.714844f, 66.0f, 36.0f, 59.285156f, 36.0f, 51.0f);
        pathInstancePath.cubicTo(36.0f, 42.714844f, 42.714844f, 36.0f, 51.0f, 36.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(61.5f, 12.0f);
        pathInstancePath.cubicTo(63.984375f, 12.0f, 66.0f, 14.015625f, 66.0f, 16.5f);
        pathInstancePath.lineTo(66.00391f, 40.003906f);
        pathInstancePath.cubicTo(64.97656f, 38.609375f, 63.765625f, 37.36328f, 62.398438f, 36.30078f);
        pathInstancePath.lineTo(62.398438f, 16.5f);
        pathInstancePath.cubicTo(62.398438f, 16.003906f, 61.996094f, 15.601562f, 61.5f, 15.601562f);
        pathInstancePath.lineTo(10.5f, 15.601562f);
        pathInstancePath.cubicTo(10.003906f, 15.601562f, 9.601562f, 16.003906f, 9.601562f, 16.5f);
        pathInstancePath.lineTo(9.601562f, 52.5f);
        pathInstancePath.cubicTo(9.601562f, 52.996094f, 10.003906f, 53.398438f, 10.5f, 53.398438f);
        pathInstancePath.lineTo(24.601562f, 53.398438f);
        pathInstancePath.lineTo(24.601562f, 60.308594f);
        pathInstancePath.lineTo(31.507812f, 53.398438f);
        pathInstancePath.lineTo(32.554688f, 53.402344f);
        pathInstancePath.cubicTo(32.714844f, 54.64453f, 32.996094f, 55.847656f, 33.390625f, 57.003906f);
        pathInstancePath.lineTo(33.0f, 57.0f);
        pathInstancePath.lineTo(26.121094f, 63.878906f);
        pathInstancePath.cubicTo(24.949219f, 65.05078f, 23.050781f, 65.05078f, 21.878906f, 63.878906f);
        pathInstancePath.cubicTo(21.316406f, 63.316406f, 21.0f, 62.554688f, 21.0f, 61.757812f);
        pathInstancePath.lineTo(21.0f, 57.0f);
        pathInstancePath.lineTo(10.5f, 57.0f);
        pathInstancePath.cubicTo(8.015625f, 57.0f, 6.0f, 54.984375f, 6.0f, 52.5f);
        pathInstancePath.lineTo(6.0f, 16.5f);
        pathInstancePath.cubicTo(6.0f, 14.015625f, 8.015625f, 12.0f, 10.5f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(41.765625f, 44.3125f);
        pathInstancePath.cubicTo(40.402344f, 46.191406f, 39.601562f, 48.5f, 39.601562f, 51.0f);
        pathInstancePath.cubicTo(39.601562f, 57.296875f, 44.703125f, 62.398438f, 51.0f, 62.398438f);
        pathInstancePath.cubicTo(53.5f, 62.398438f, 55.808594f, 61.597656f, 57.6875f, 60.234375f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.0f, 39.601562f);
        pathInstancePath.cubicTo(48.5f, 39.601562f, 46.191406f, 40.402344f, 44.3125f, 41.765625f);
        pathInstancePath.lineTo(60.234375f, 57.6875f);
        pathInstancePath.cubicTo(61.597656f, 55.808594f, 62.398438f, 53.5f, 62.398438f, 51.0f);
        pathInstancePath.cubicTo(62.398438f, 44.703125f, 57.296875f, 39.601562f, 51.0f, 39.601562f);
        pathInstancePath.close();
        pathInstancePath.moveTo(51.0f, 39.601562f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
