package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_mic_off extends c {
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
        pathInstancePath.moveTo(12.0f, 2.0f);
        pathInstancePath.cubicTo(9.51472f, 2.0f, 7.5f, 4.01472f, 7.5f, 6.5f);
        pathInstancePath.lineTo(7.5f, 12.5f);
        pathInstancePath.cubicTo(7.5f, 14.5705f, 8.89829f, 16.3143f, 10.8021f, 16.8388f);
        pathInstancePath.cubicTo(10.8833f, 13.6564f, 13.3625f, 11.0702f, 16.5f, 10.8199f);
        pathInstancePath.lineTo(16.5f, 6.5f);
        pathInstancePath.cubicTo(16.5f, 4.01472f, 14.4853f, 2.0f, 12.0f, 2.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.7f, 12.5f);
        pathInstancePath.cubicTo(5.7f, 15.6544f, 8.01827f, 18.2673f, 11.044f, 18.7279f);
        pathInstancePath.cubicTo(11.3365f, 19.7379f, 11.8789f, 20.6418f, 12.6f, 21.3681f);
        pathInstancePath.lineTo(12.6f, 23.0f);
        pathInstancePath.lineTo(11.4f, 23.0f);
        pathInstancePath.lineTo(11.4f, 19.9763f);
        pathInstancePath.cubicTo(7.5384f, 19.6707f, 4.5f, 16.4402f, 4.5f, 12.5f);
        pathInstancePath.lineTo(4.5f, 11.0f);
        pathInstancePath.lineTo(5.7f, 11.0f);
        pathInstancePath.lineTo(5.7f, 12.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(22.0f, 17.0f);
        pathInstancePath.cubicTo(22.0f, 14.2386f, 19.7614f, 12.0f, 17.0f, 12.0f);
        pathInstancePath.cubicTo(14.2386f, 12.0f, 12.0f, 14.2386f, 12.0f, 17.0f);
        pathInstancePath.cubicTo(12.0f, 19.7614f, 14.2386f, 22.0f, 17.0f, 22.0f);
        pathInstancePath.cubicTo(19.7614f, 22.0f, 22.0f, 19.7614f, 22.0f, 17.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(13.2f, 17.0f);
        pathInstancePath.cubicTo(13.2f, 16.1672f, 13.4679f, 15.397f, 13.9222f, 14.7708f);
        pathInstancePath.lineTo(19.2292f, 20.0778f);
        pathInstancePath.cubicTo(18.603f, 20.5321f, 17.8328f, 20.8f, 17.0f, 20.8f);
        pathInstancePath.cubicTo(14.9013f, 20.8f, 13.2f, 19.0987f, 13.2f, 17.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(17.0f, 13.2f);
        pathInstancePath.cubicTo(16.1672f, 13.2f, 15.397f, 13.4679f, 14.7708f, 13.9222f);
        pathInstancePath.lineTo(20.0778f, 19.2292f);
        pathInstancePath.cubicTo(20.5321f, 18.603f, 20.8f, 17.8328f, 20.8f, 17.0f);
        pathInstancePath.cubicTo(20.8f, 14.9013f, 19.0987f, 13.2f, 17.0f, 13.2f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
