package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_live_icons_outlined_cast_screen extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
        pathInstancePath.moveTo(6.0f, 36.0f);
        pathInstancePath.lineTo(12.0f, 36.0f);
        pathInstancePath.lineTo(12.0f, 33.0f);
        pathInstancePath.lineTo(7.75f, 33.0f);
        pathInstancePath.cubicTo(7.33579f, 33.0f, 7.0f, 32.6642f, 7.0f, 32.25f);
        pathInstancePath.lineTo(7.0f, 9.75f);
        pathInstancePath.cubicTo(7.0f, 9.33579f, 7.33579f, 9.0f, 7.75f, 9.0f);
        pathInstancePath.lineTo(40.75f, 9.0f);
        pathInstancePath.cubicTo(41.1642f, 9.0f, 41.5f, 9.33579f, 41.5f, 9.75f);
        pathInstancePath.lineTo(41.5f, 32.25f);
        pathInstancePath.cubicTo(41.5f, 32.6642f, 41.1642f, 33.0f, 40.75f, 33.0f);
        pathInstancePath.lineTo(36.0f, 33.0f);
        pathInstancePath.lineTo(36.0f, 36.0f);
        pathInstancePath.lineTo(42.0f, 36.0f);
        pathInstancePath.cubicTo(43.1046f, 36.0f, 44.0f, 35.1046f, 44.0f, 34.0f);
        pathInstancePath.lineTo(44.0f, 8.0f);
        pathInstancePath.cubicTo(44.0f, 6.89543f, 43.1046f, 6.0f, 42.0f, 6.0f);
        pathInstancePath.lineTo(6.0f, 6.0f);
        pathInstancePath.cubicTo(4.89543f, 6.0f, 4.0f, 6.89543f, 4.0f, 8.0f);
        pathInstancePath.lineTo(4.0f, 34.0f);
        pathInstancePath.cubicTo(4.0f, 35.1046f, 4.89543f, 36.0f, 6.0f, 36.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(25.239f, 28.1488f);
        pathInstancePath.cubicTo(24.5627f, 27.3034f, 23.4453f, 27.2934f, 22.761f, 28.1488f);
        pathInstancePath.lineTo(13.239f, 40.0512f);
        pathInstancePath.cubicTo(12.5627f, 40.8966f, 12.8976f, 41.6f, 14.0049f, 41.6f);
        pathInstancePath.lineTo(33.9951f, 41.6f);
        pathInstancePath.cubicTo(35.0885f, 41.6f, 35.4453f, 40.9066f, 34.761f, 40.0512f);
        pathInstancePath.lineTo(25.239f, 28.1488f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
