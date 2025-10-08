package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_record extends c {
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
        pathInstancePath.moveTo(5.59961f, 12.5f);
        pathInstancePath.cubicTo(5.59961f, 16.0346f, 8.46538f, 18.9004f, 12.0f, 18.9004f);
        pathInstancePath.cubicTo(15.5346f, 18.9004f, 18.4004f, 16.0346f, 18.4004f, 12.5f);
        pathInstancePath.lineTo(18.4004f, 11.0f);
        pathInstancePath.lineTo(19.5996f, 11.0f);
        pathInstancePath.lineTo(19.5996f, 12.5f);
        pathInstancePath.cubicTo(19.5996f, 16.4955f, 16.5165f, 19.7674f, 12.5996f, 20.0732f);
        pathInstancePath.lineTo(12.5996f, 23.0f);
        pathInstancePath.lineTo(11.4004f, 23.0f);
        pathInstancePath.lineTo(11.4004f, 20.0732f);
        pathInstancePath.cubicTo(7.48346f, 19.7674f, 4.40039f, 16.4955f, 4.40039f, 12.5f);
        pathInstancePath.lineTo(4.40039f, 11.0f);
        pathInstancePath.lineTo(5.59961f, 11.0f);
        pathInstancePath.lineTo(5.59961f, 12.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(12.0f, 2.0f);
        pathInstancePath2.cubicTo(14.4853f, 2.0f, 16.5f, 4.01472f, 16.5f, 6.5f);
        pathInstancePath2.lineTo(16.5f, 12.5f);
        pathInstancePath2.lineTo(16.4941f, 12.7314f);
        pathInstancePath2.cubicTo(16.3737f, 15.1092f, 14.4077f, 17.0f, 12.0f, 17.0f);
        pathInstancePath2.cubicTo(9.59234f, 17.0f, 7.62632f, 15.1092f, 7.50586f, 12.7314f);
        pathInstancePath2.lineTo(7.5f, 12.5f);
        pathInstancePath2.lineTo(7.5f, 6.5f);
        pathInstancePath2.cubicTo(7.5f, 4.01472f, 9.51472f, 2.0f, 12.0f, 2.0f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.0f, 3.2002f);
        pathInstancePath2.cubicTo(10.1775f, 3.2002f, 8.7002f, 4.67746f, 8.7002f, 6.5f);
        pathInstancePath2.lineTo(8.7002f, 12.5f);
        pathInstancePath2.cubicTo(8.7002f, 14.3225f, 10.1775f, 15.7998f, 12.0f, 15.7998f);
        pathInstancePath2.cubicTo(13.8225f, 15.7998f, 15.2998f, 14.3225f, 15.2998f, 12.5f);
        pathInstancePath2.lineTo(15.2998f, 6.5f);
        pathInstancePath2.cubicTo(15.2998f, 4.67746f, 13.8225f, 3.2002f, 12.0f, 3.2002f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
