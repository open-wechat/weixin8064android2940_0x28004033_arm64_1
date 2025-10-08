package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class voice_input_filled extends c {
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
        pathInstancePath.moveTo(9.15175f, 20.4046f);
        pathInstancePath.lineTo(8.54237f, 21.4602f);
        pathInstancePath.lineTo(5.89784f, 22.2102f);
        pathInstancePath.lineTo(5.22499f, 19.5442f);
        pathInstancePath.lineTo(5.83437f, 18.4886f);
        pathInstancePath.lineTo(9.15175f, 20.4046f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(8.2787f, 7.19267f);
        pathInstancePath2.lineTo(7.17128f, 9.11064f);
        pathInstancePath2.cubicTo(5.58515f, 11.8581f, 6.52639f, 15.3711f, 9.27382f, 16.9573f);
        pathInstancePath2.cubicTo(12.0212f, 18.5434f, 15.5342f, 17.6021f, 17.1205f, 14.8548f);
        pathInstancePath2.lineTo(18.2279f, 12.9368f);
        pathInstancePath2.lineTo(19.7865f, 13.8362f);
        pathInstancePath2.lineTo(18.6791f, 15.7542f);
        pathInstancePath2.cubicTo(16.5959f, 19.3624f, 11.9827f, 20.5988f, 8.37441f, 18.5159f);
        pathInstancePath2.cubicTo(4.76606f, 16.4326f, 3.52854f, 11.8186f, 5.61171f, 8.21025f);
        pathInstancePath2.lineTo(6.71913f, 6.29228f);
        pathInstancePath2.lineTo(8.2787f, 7.19267f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint5 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint5.setColor(-16777216);
        Path pathInstancePath3 = c.instancePath(looper);
        pathInstancePath3.moveTo(12.1957f, 4.53056f);
        pathInstancePath3.cubicTo(13.2125f, 2.76945f, 15.4649f, 2.16613f, 17.226f, 3.1829f);
        pathInstancePath3.cubicTo(18.987f, 4.19972f, 19.5904f, 6.45211f, 18.5736f, 8.21318f);
        pathInstancePath3.lineTo(15.4174f, 13.679f);
        pathInstancePath3.cubicTo(14.4006f, 15.44f, 12.1492f, 16.0433f, 10.3881f, 15.0267f);
        pathInstancePath3.cubicTo(8.62697f, 14.0099f, 8.02364f, 11.7585f, 9.04042f, 9.99736f);
        pathInstancePath3.lineTo(12.1957f, 4.53056f);
        pathInstancePath3.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath3, 1);
        canvas.drawPath(pathInstancePath3, paintInstancePaint5);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
