package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class rectangle_4_regular extends c {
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
        pathInstancePath.moveTo(19.6f, 12.9955f);
        pathInstancePath.cubicTo(20.1523f, 12.9955f, 20.6f, 13.4433f, 20.6f, 13.9955f);
        pathInstancePath.lineTo(20.6f, 19.9955f);
        pathInstancePath.cubicTo(20.6f, 20.5478f, 20.1523f, 20.9955f, 19.6f, 20.9955f);
        pathInstancePath.lineTo(13.6f, 20.9955f);
        pathInstancePath.cubicTo(13.0477f, 20.9955f, 12.6f, 20.5478f, 12.6f, 19.9955f);
        pathInstancePath.lineTo(12.6f, 13.9955f);
        pathInstancePath.cubicTo(12.6f, 13.4433f, 13.0477f, 12.9955f, 13.6f, 12.9955f);
        pathInstancePath.lineTo(19.6f, 12.9955f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 12.9955f);
        pathInstancePath.cubicTo(10.5523f, 12.9955f, 11.0f, 13.4433f, 11.0f, 13.9955f);
        pathInstancePath.lineTo(11.0f, 19.9955f);
        pathInstancePath.cubicTo(11.0f, 20.5478f, 10.5523f, 20.9955f, 10.0f, 20.9955f);
        pathInstancePath.lineTo(4.0f, 20.9955f);
        pathInstancePath.cubicTo(3.44772f, 20.9955f, 3.0f, 20.5478f, 3.0f, 19.9955f);
        pathInstancePath.lineTo(3.0f, 13.9955f);
        pathInstancePath.cubicTo(3.0f, 13.4433f, 3.44772f, 12.9955f, 4.0f, 12.9955f);
        pathInstancePath.lineTo(10.0f, 12.9955f);
        pathInstancePath.close();
        pathInstancePath.moveTo(19.4f, 14.1955f);
        pathInstancePath.lineTo(13.8f, 14.1955f);
        pathInstancePath.lineTo(13.8f, 19.7955f);
        pathInstancePath.lineTo(19.4f, 19.7955f);
        pathInstancePath.lineTo(19.4f, 14.1955f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.8f, 14.1955f);
        pathInstancePath.lineTo(4.2f, 14.1955f);
        pathInstancePath.lineTo(4.2f, 19.7955f);
        pathInstancePath.lineTo(9.8f, 19.7955f);
        pathInstancePath.lineTo(9.8f, 14.1955f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.4071f, 2.9529f);
        pathInstancePath.lineTo(20.9426f, 6.48843f);
        pathInstancePath.cubicTo(21.3332f, 6.87895f, 21.3332f, 7.51212f, 20.9426f, 7.90264f);
        pathInstancePath.lineTo(17.4071f, 11.4382f);
        pathInstancePath.cubicTo(17.0166f, 11.8287f, 16.3834f, 11.8287f, 15.9929f, 11.4382f);
        pathInstancePath.lineTo(12.4574f, 7.90264f);
        pathInstancePath.cubicTo(12.0668f, 7.51212f, 12.0668f, 6.87895f, 12.4574f, 6.48843f);
        pathInstancePath.lineTo(15.9929f, 2.9529f);
        pathInstancePath.cubicTo(16.3834f, 2.56237f, 17.0166f, 2.56237f, 17.4071f, 2.9529f);
        pathInstancePath.close();
        pathInstancePath.moveTo(10.0f, 3.39554f);
        pathInstancePath.cubicTo(10.5523f, 3.39554f, 11.0f, 3.84325f, 11.0f, 4.39554f);
        pathInstancePath.lineTo(11.0f, 10.3955f);
        pathInstancePath.cubicTo(11.0f, 10.9478f, 10.5523f, 11.3955f, 10.0f, 11.3955f);
        pathInstancePath.lineTo(4.0f, 11.3955f);
        pathInstancePath.cubicTo(3.44772f, 11.3955f, 3.0f, 10.9478f, 3.0f, 10.3955f);
        pathInstancePath.lineTo(3.0f, 4.39554f);
        pathInstancePath.cubicTo(3.0f, 3.84325f, 3.44772f, 3.39554f, 4.0f, 3.39554f);
        pathInstancePath.lineTo(10.0f, 3.39554f);
        pathInstancePath.close();
        pathInstancePath.moveTo(16.7f, 3.94285f);
        pathInstancePath.lineTo(13.4473f, 7.19554f);
        pathInstancePath.lineTo(16.7f, 10.4482f);
        pathInstancePath.lineTo(19.9527f, 7.19554f);
        pathInstancePath.lineTo(16.7f, 3.94285f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.8f, 4.59554f);
        pathInstancePath.lineTo(4.2f, 4.59554f);
        pathInstancePath.lineTo(4.2f, 10.1955f);
        pathInstancePath.lineTo(9.8f, 10.1955f);
        pathInstancePath.lineTo(9.8f, 4.59554f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
