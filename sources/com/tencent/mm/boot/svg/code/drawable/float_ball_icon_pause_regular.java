package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_icon_pause_regular extends c {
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
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(6.0f, 4.0f);
        pathInstancePath.cubicTo(5.44772f, 4.0f, 5.0f, 4.44772f, 5.0f, 5.0f);
        pathInstancePath.lineTo(5.0f, 19.0f);
        pathInstancePath.cubicTo(5.0f, 19.5523f, 5.44772f, 20.0f, 6.0f, 20.0f);
        pathInstancePath.lineTo(8.0f, 20.0f);
        pathInstancePath.cubicTo(8.55228f, 20.0f, 9.0f, 19.5523f, 9.0f, 19.0f);
        pathInstancePath.lineTo(9.0f, 5.0f);
        pathInstancePath.cubicTo(9.0f, 4.44772f, 8.55228f, 4.0f, 8.0f, 4.0f);
        pathInstancePath.lineTo(6.0f, 4.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.0f, 4.0f);
        pathInstancePath.cubicTo(15.4477f, 4.0f, 15.0f, 4.44772f, 15.0f, 5.0f);
        pathInstancePath.lineTo(15.0f, 19.0f);
        pathInstancePath.cubicTo(15.0f, 19.5523f, 15.4477f, 20.0f, 16.0f, 20.0f);
        pathInstancePath.lineTo(18.0f, 20.0f);
        pathInstancePath.cubicTo(18.5523f, 20.0f, 19.0f, 19.5523f, 19.0f, 19.0f);
        pathInstancePath.lineTo(19.0f, 5.0f);
        pathInstancePath.cubicTo(19.0f, 4.44772f, 18.5523f, 4.0f, 18.0f, 4.0f);
        pathInstancePath.lineTo(16.0f, 4.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
