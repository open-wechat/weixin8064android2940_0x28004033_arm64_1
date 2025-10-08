package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icon_outlined_finder_msg_comment extends c {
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
        pathInstancePath.moveTo(19.0f, 4.5f);
        pathInstancePath.cubicTo(20.3807f, 4.5f, 21.5f, 5.61929f, 21.5f, 7.0f);
        pathInstancePath.lineTo(21.5f, 15.5f);
        pathInstancePath.cubicTo(21.5f, 16.8807f, 20.3807f, 18.0f, 19.0f, 18.0f);
        pathInstancePath.lineTo(11.5f, 18.0f);
        pathInstancePath.lineTo(9.20711f, 20.29f);
        pathInstancePath.cubicTo(8.81658f, 20.6805f, 8.18342f, 20.6805f, 7.79289f, 20.29f);
        pathInstancePath.cubicTo(7.60536f, 20.1025f, 7.5f, 19.8552f, 7.5f, 19.59f);
        pathInstancePath.lineTo(7.5f, 18.0f);
        pathInstancePath.lineTo(5.0f, 18.0f);
        pathInstancePath.cubicTo(3.61929f, 18.0f, 2.5f, 16.8807f, 2.5f, 15.5f);
        pathInstancePath.lineTo(2.5f, 7.0f);
        pathInstancePath.cubicTo(2.5f, 5.61929f, 3.61929f, 4.5f, 5.0f, 4.5f);
        pathInstancePath.lineTo(19.0f, 4.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.0f, 5.7f);
        pathInstancePath.lineTo(5.0f, 5.7f);
        pathInstancePath.cubicTo(4.3269f, 5.7f, 3.77328f, 6.21155f, 3.70671f, 6.86708f);
        pathInstancePath.lineTo(3.7f, 7.0f);
        pathInstancePath.lineTo(3.7f, 15.5f);
        pathInstancePath.cubicTo(3.7f, 16.1731f, 4.21155f, 16.7267f, 4.86708f, 16.7933f);
        pathInstancePath.lineTo(5.0f, 16.8f);
        pathInstancePath.lineTo(8.7f, 16.8f);
        pathInstancePath.lineTo(8.699f, 19.1f);
        pathInstancePath.lineTo(11.0034f, 16.8f);
        pathInstancePath.lineTo(19.0f, 16.8f);
        pathInstancePath.cubicTo(19.6731f, 16.8f, 20.2267f, 16.2885f, 20.2933f, 15.6329f);
        pathInstancePath.lineTo(20.3f, 15.5f);
        pathInstancePath.lineTo(20.3f, 7.0f);
        pathInstancePath.cubicTo(20.3f, 6.3269f, 19.7885f, 5.77328f, 19.1329f, 5.70671f);
        pathInstancePath.lineTo(19.0f, 5.7f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
