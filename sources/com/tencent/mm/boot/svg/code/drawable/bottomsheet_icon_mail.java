package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class bottomsheet_icon_mail extends c {
    private final int width = 96;
    private final int height = 96;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 96;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-8617851);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(87.0f, 26.0f);
        pathInstancePath.lineTo(81.0f, 32.0f);
        pathInstancePath.cubicTo(80.87885f, 32.277943f, 80.9f, 32.483356f, 81.0f, 33.0f);
        pathInstancePath.lineTo(81.0f, 65.0f);
        pathInstancePath.cubicTo(80.9f, 67.14137f, 79.08695f, 68.94447f, 77.0f, 69.0f);
        pathInstancePath.lineTo(20.0f, 69.0f);
        pathInstancePath.cubicTo(17.91305f, 68.94447f, 16.1f, 67.14137f, 16.0f, 65.0f);
        pathInstancePath.lineTo(16.0f, 33.0f);
        pathInstancePath.cubicTo(16.1f, 32.483356f, 16.12115f, 32.277943f, 16.0f, 32.0f);
        pathInstancePath.lineTo(10.0f, 26.0f);
        pathInstancePath.cubicTo(8.75645f, 27.917215f, 8.0f, 30.216175f, 8.0f, 33.0f);
        pathInstancePath.lineTo(8.0f, 65.0f);
        pathInstancePath.cubicTo(8.0f, 71.59026f, 13.4396f, 77.0f, 20.0f, 77.0f);
        pathInstancePath.lineTo(77.0f, 77.0f);
        pathInstancePath.cubicTo(83.5604f, 77.0f, 89.0f, 71.59026f, 89.0f, 65.0f);
        pathInstancePath.lineTo(89.0f, 33.0f);
        pathInstancePath.cubicTo(89.0f, 30.216175f, 88.24355f, 27.917215f, 87.0f, 26.0f);
        pathInstancePath.moveTo(17.0f, 22.0f);
        pathInstancePath.lineTo(24.0f, 29.0f);
        pathInstancePath.lineTo(24.0f, 29.0f);
        pathInstancePath.lineTo(49.0f, 53.0f);
        pathInstancePath.lineTo(73.0f, 29.0f);
        pathInstancePath.lineTo(73.0f, 29.0f);
        pathInstancePath.lineTo(80.0f, 22.0f);
        pathInstancePath.cubicTo(80.48633f, 21.519585f, 80.48227f, 21.517807f, 80.0f, 22.0f);
        pathInstancePath.lineTo(81.0f, 21.0f);
        pathInstancePath.lineTo(77.0f, 21.0f);
        pathInstancePath.cubicTo(77.00033f, 21.002222f, 76.96873f, 21.0f, 77.0f, 21.0f);
        pathInstancePath.lineTo(20.0f, 21.0f);
        pathInstancePath.cubicTo(20.031721f, 21.0f, 20.000126f, 21.002222f, 20.0f, 21.0f);
        pathInstancePath.lineTo(16.0f, 21.0f);
        pathInstancePath.lineTo(17.0f, 22.0f);
        pathInstancePath.cubicTo(16.517733f, 21.517807f, 16.514122f, 21.519585f, 17.0f, 22.0f);
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
