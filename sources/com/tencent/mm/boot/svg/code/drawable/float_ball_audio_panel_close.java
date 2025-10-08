package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class float_ball_audio_panel_close extends c {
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
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(7.10916f, 4.63429f);
        pathInstancePath.lineTo(11.6457f, 9.17159f);
        pathInstancePath.cubicTo(11.8409f, 9.36687f, 12.1575f, 9.3669f, 12.3528f, 9.17165f);
        pathInstancePath.lineTo(16.8908f, 4.63429f);
        pathInstancePath.cubicTo(17.4115f, 4.11359f, 18.1106f, 3.96849f, 18.4523f, 4.3102f);
        pathInstancePath.lineTo(19.6898f, 5.54764f);
        pathInstancePath.cubicTo(20.0315f, 5.88934f, 19.8864f, 6.58846f, 19.3657f, 7.10916f);
        pathInstancePath.lineTo(14.8278f, 11.6456f);
        pathInstancePath.cubicTo(14.6325f, 11.8409f, 14.6325f, 12.1575f, 14.8278f, 12.3528f);
        pathInstancePath.lineTo(19.3657f, 16.8908f);
        pathInstancePath.cubicTo(19.8864f, 17.4115f, 20.0315f, 18.1106f, 19.6898f, 18.4523f);
        pathInstancePath.lineTo(18.4523f, 19.6898f);
        pathInstancePath.cubicTo(18.1106f, 20.0315f, 17.4115f, 19.8864f, 16.8908f, 19.3657f);
        pathInstancePath.lineTo(12.3528f, 14.8278f);
        pathInstancePath.cubicTo(12.1575f, 14.6325f, 11.8409f, 14.6325f, 11.6456f, 14.8278f);
        pathInstancePath.lineTo(7.10916f, 19.3657f);
        pathInstancePath.cubicTo(6.58846f, 19.8864f, 5.88934f, 20.0315f, 5.54764f, 19.6898f);
        pathInstancePath.lineTo(4.3102f, 18.4523f);
        pathInstancePath.cubicTo(3.96849f, 18.1106f, 4.11359f, 17.4115f, 4.63429f, 16.8908f);
        pathInstancePath.lineTo(9.17165f, 12.3528f);
        pathInstancePath.cubicTo(9.3669f, 12.1575f, 9.36687f, 11.8409f, 9.17159f, 11.6457f);
        pathInstancePath.lineTo(4.63429f, 7.10916f);
        pathInstancePath.cubicTo(4.11359f, 6.58846f, 3.96849f, 5.88934f, 4.3102f, 5.54764f);
        pathInstancePath.lineTo(5.54764f, 4.3102f);
        pathInstancePath.cubicTo(5.88934f, 3.96849f, 6.58846f, 4.11359f, 7.10916f, 4.63429f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
