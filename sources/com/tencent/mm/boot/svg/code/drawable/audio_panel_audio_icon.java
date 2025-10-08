package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class audio_panel_audio_icon extends c {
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
        paintInstancePaint3.setColor(-12345871);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 0.0f);
        pathInstancePath.lineTo(48.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 48.0f);
        pathInstancePath.lineTo(0.0f, 0.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(26.8334f, 13.334f);
        pathInstancePath2.cubicTo(25.7288f, 13.334f, 24.8334f, 14.2294f, 24.8334f, 15.334f);
        pathInstancePath2.cubicTo(24.8334f, 16.4386f, 25.7288f, 17.334f, 26.8334f, 17.334f);
        pathInstancePath2.cubicTo(27.9379f, 17.334f, 28.8334f, 16.4386f, 28.8334f, 15.334f);
        pathInstancePath2.cubicTo(28.8334f, 14.2294f, 27.9379f, 13.334f, 26.8334f, 13.334f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(12.3334f, 20.6673f);
        pathInstancePath2.cubicTo(12.3334f, 19.7468f, 13.0796f, 19.0007f, 14.0f, 19.0007f);
        pathInstancePath2.cubicTo(14.9205f, 19.0007f, 15.6667f, 19.7468f, 15.6667f, 20.6673f);
        pathInstancePath2.lineTo(15.6667f, 25.6673f);
        pathInstancePath2.cubicTo(15.6667f, 26.5878f, 14.9205f, 27.334f, 14.0f, 27.334f);
        pathInstancePath2.cubicTo(13.0796f, 27.334f, 12.3334f, 26.5878f, 12.3334f, 25.6673f);
        pathInstancePath2.lineTo(12.3334f, 20.6673f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(25.3335f, 20.6673f);
        pathInstancePath2.cubicTo(25.3335f, 19.7468f, 26.0796f, 19.0007f, 27.0001f, 19.0007f);
        pathInstancePath2.cubicTo(27.9206f, 19.0007f, 28.6668f, 19.7468f, 28.6668f, 20.6673f);
        pathInstancePath2.lineTo(28.6668f, 29.0006f);
        pathInstancePath2.cubicTo(28.6668f, 29.9211f, 27.9206f, 30.6673f, 27.0001f, 30.6673f);
        pathInstancePath2.cubicTo(26.0796f, 30.6673f, 25.3335f, 29.9211f, 25.3335f, 29.0007f);
        pathInstancePath2.lineTo(25.3335f, 20.6673f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(31.8335f, 22.334f);
        pathInstancePath2.cubicTo(31.8335f, 21.4135f, 32.5797f, 20.6673f, 33.5002f, 20.6673f);
        pathInstancePath2.cubicTo(34.4206f, 20.6673f, 35.1668f, 21.4135f, 35.1668f, 22.334f);
        pathInstancePath2.lineTo(35.1668f, 25.6673f);
        pathInstancePath2.cubicTo(35.1668f, 26.5878f, 34.4206f, 27.334f, 33.5002f, 27.334f);
        pathInstancePath2.cubicTo(32.5797f, 27.334f, 31.8335f, 26.5878f, 31.8335f, 25.6673f);
        pathInstancePath2.lineTo(31.8335f, 22.334f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(20.5001f, 20.6673f);
        pathInstancePath2.cubicTo(19.5796f, 20.6673f, 18.8334f, 21.4135f, 18.8334f, 22.334f);
        pathInstancePath2.lineTo(18.8334f, 34.0007f);
        pathInstancePath2.cubicTo(18.8334f, 34.9211f, 19.5796f, 35.6673f, 20.5001f, 35.6673f);
        pathInstancePath2.cubicTo(21.4206f, 35.6673f, 22.1667f, 34.9211f, 22.1667f, 34.0007f);
        pathInstancePath2.lineTo(22.1667f, 22.334f);
        pathInstancePath2.cubicTo(22.1667f, 21.4135f, 21.4206f, 20.6673f, 20.5001f, 20.6673f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
