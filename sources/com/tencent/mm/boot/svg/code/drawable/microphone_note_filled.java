package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class microphone_note_filled extends c {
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
        pathInstancePath.moveTo(6.34852f, 4.28697f);
        pathInstancePath.cubicTo(6.34852f, 3.56989f, 7.16768f, 3.24496f, 7.61638f, 3.73199f);
        pathInstancePath.lineTo(7.68398f, 3.8157f);
        pathInstancePath.lineTo(8.46652f, 5.06165f);
        pathInstancePath.cubicTo(8.67085f, 5.35008f, 8.933f, 5.63426f, 9.47761f, 5.82966f);
        pathInstancePath.cubicTo(10.0031f, 5.97047f, 10.3883f, 5.9878f, 10.3883f, 5.9878f);
        pathInstancePath.cubicTo(10.3883f, 5.9878f, 10.021f, 6.8816f, 9.46412f, 7.00497f);
        pathInstancePath.cubicTo(8.87569f, 7.13533f, 8.40187f, 6.9624f, 7.93746f, 6.59589f);
        pathInstancePath.lineTo(7.83236f, 6.50614f);
        pathInstancePath.lineTo(7.83236f, 9.72827f);
        pathInstancePath.lineTo(7.83119f, 9.72726f);
        pathInstancePath.cubicTo(7.77329f, 10.8724f, 6.82649f, 11.783f, 5.667f, 11.783f);
        pathInstancePath.cubicTo(4.4702f, 11.783f, 3.5f, 10.8128f, 3.5f, 9.61602f);
        pathInstancePath.cubicTo(3.5f, 8.41923f, 4.4702f, 7.44903f, 5.667f, 7.44903f);
        pathInstancePath.cubicTo(5.90509f, 7.44903f, 6.13422f, 7.48743f, 6.34852f, 7.55837f);
        pathInstancePath.lineTo(6.34852f, 4.28697f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(18.4633f, 5.19949f);
        pathInstancePath2.cubicTo(16.5211f, 4.07817f, 14.0377f, 4.74361f, 12.9164f, 6.68579f);
        pathInstancePath2.cubicTo(12.291f, 7.769f, 12.2208f, 9.02015f, 12.6196f, 10.1117f);
        pathInstancePath2.cubicTo(14.173f, 11.3112f, 15.4376f, 12.0408f, 17.1273f, 12.7171f);
        pathInstancePath2.cubicTo(18.2735f, 12.5175f, 19.3235f, 11.8308f, 19.9496f, 10.7464f);
        pathInstancePath2.cubicTo(21.0709f, 8.80426f, 20.4055f, 6.3208f, 18.4633f, 5.19949f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(12.2563f, 11.4551f);
        pathInstancePath3.cubicTo(13.5529f, 12.4163f, 14.7159f, 13.0931f, 16.1153f, 13.6969f);
        pathInstancePath3.lineTo(11.2694f, 20.3694f);
        pathInstancePath3.cubicTo(10.8072f, 21.0033f, 9.94128f, 21.1865f, 9.26184f, 20.7942f);
        pathInstancePath3.cubicTo(8.56384f, 20.3912f, 8.29642f, 19.517f, 8.64953f, 18.7925f);
        pathInstancePath3.lineTo(12.2563f, 11.4551f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
