package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class caption_lock_regular extends c {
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
        pathInstancePath.moveTo(2.39844f, 6.9999f);
        pathInstancePath.cubicTo(2.39844f, 5.56396f, 3.5625f, 4.3999f, 4.99844f, 4.3999f);
        pathInstancePath.lineTo(18.9984f, 4.3999f);
        pathInstancePath.cubicTo(20.4344f, 4.3999f, 21.5984f, 5.56396f, 21.5984f, 6.9999f);
        pathInstancePath.lineTo(21.5984f, 13.5462f);
        pathInstancePath.cubicTo(21.2683f, 13.1424f, 20.8607f, 12.8042f, 20.3984f, 12.5545f);
        pathInstancePath.lineTo(20.3984f, 6.9999f);
        pathInstancePath.cubicTo(20.3984f, 6.2267f, 19.7716f, 5.5999f, 18.9984f, 5.5999f);
        pathInstancePath.lineTo(4.99844f, 5.5999f);
        pathInstancePath.cubicTo(4.22524f, 5.5999f, 3.59844f, 6.2267f, 3.59844f, 6.9999f);
        pathInstancePath.lineTo(3.59844f, 16.9999f);
        pathInstancePath.cubicTo(3.59844f, 17.7731f, 4.22524f, 18.3999f, 4.99844f, 18.3999f);
        pathInstancePath.lineTo(13.5f, 18.3999f);
        pathInstancePath.lineTo(13.5f, 19.5999f);
        pathInstancePath.lineTo(4.99844f, 19.5999f);
        pathInstancePath.cubicTo(3.5625f, 19.5999f, 2.39844f, 18.4358f, 2.39844f, 16.9999f);
        pathInstancePath.lineTo(2.39844f, 6.9999f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(11.9984f, 14.3999f);
        pathInstancePath2.lineTo(14.8671f, 14.3999f);
        pathInstancePath2.cubicTo(14.7326f, 14.6909f, 14.6321f, 15.0007f, 14.5705f, 15.3244f);
        pathInstancePath2.cubicTo(14.4526f, 15.4067f, 14.3421f, 15.499f, 14.2402f, 15.5999f);
        pathInstancePath2.lineTo(11.9984f, 15.5999f);
        pathInstancePath2.cubicTo(11.6671f, 15.5999f, 11.3984f, 15.3313f, 11.3984f, 14.9999f);
        pathInstancePath2.cubicTo(11.3984f, 14.6685f, 11.6671f, 14.3999f, 11.9984f, 14.3999f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(6.99844f, 14.3999f);
        pathInstancePath3.cubicTo(6.66707f, 14.3999f, 6.39844f, 14.6685f, 6.39844f, 14.9999f);
        pathInstancePath3.cubicTo(6.39844f, 15.3313f, 6.66707f, 15.5999f, 6.99844f, 15.5999f);
        pathInstancePath3.lineTo(8.99844f, 15.5999f);
        pathInstancePath3.cubicTo(9.32981f, 15.5999f, 9.59844f, 15.3313f, 9.59844f, 14.9999f);
        pathInstancePath3.cubicTo(9.59844f, 14.6685f, 9.32981f, 14.3999f, 8.99844f, 14.3999f);
        pathInstancePath3.lineTo(6.99844f, 14.3999f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint6 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint6.setColor(-16777216);
        Path pathInstancePath4 = c.instancePath(looper);
        pathInstancePath4.moveTo(21.0f, 16.0701f);
        pathInstancePath4.cubicTo(21.0f, 14.6894f, 19.8807f, 13.5701f, 18.5f, 13.5701f);
        pathInstancePath4.cubicTo(17.1193f, 13.5701f, 16.0f, 14.6894f, 16.0f, 16.0701f);
        pathInstancePath4.lineTo(16.0f, 16.3695f);
        pathInstancePath4.cubicTo(15.4477f, 16.3695f, 15.0f, 16.8173f, 15.0f, 17.3695f);
        pathInstancePath4.lineTo(15.0f, 20.996f);
        pathInstancePath4.cubicTo(15.0f, 21.5483f, 15.4477f, 21.996f, 16.0f, 21.996f);
        pathInstancePath4.lineTo(21.0f, 21.996f);
        pathInstancePath4.cubicTo(21.5523f, 21.996f, 22.0f, 21.5483f, 22.0f, 20.996f);
        pathInstancePath4.lineTo(22.0f, 17.3695f);
        pathInstancePath4.cubicTo(22.0f, 16.8173f, 21.5523f, 16.3695f, 21.0f, 16.3695f);
        pathInstancePath4.lineTo(21.0f, 16.0701f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(16.2f, 20.7958f);
        pathInstancePath4.lineTo(16.2f, 17.5688f);
        pathInstancePath4.lineTo(20.8f, 17.5688f);
        pathInstancePath4.lineTo(20.8f, 20.7958f);
        pathInstancePath4.lineTo(16.2f, 20.7958f);
        pathInstancePath4.close();
        pathInstancePath4.moveTo(17.2067f, 15.9372f);
        pathInstancePath4.cubicTo(17.2733f, 15.2816f, 17.8269f, 14.7701f, 18.5f, 14.7701f);
        pathInstancePath4.lineTo(18.6329f, 14.7768f);
        pathInstancePath4.cubicTo(19.2885f, 14.8434f, 19.8f, 15.397f, 19.8f, 16.0701f);
        pathInstancePath4.lineTo(19.8f, 16.3691f);
        pathInstancePath4.lineTo(17.199f, 16.3691f);
        pathInstancePath4.lineTo(17.2f, 16.0701f);
        pathInstancePath4.lineTo(17.2067f, 15.9372f);
        pathInstancePath4.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath4, 2);
        canvas.drawPath(pathInstancePath4, paintInstancePaint6);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
