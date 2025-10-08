package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class red_packet_regular extends c {
    private final int width = 16;
    private final int height = 16;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 16;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
            if (i16 == 2) {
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
                paintInstancePaint3.setColor(-436207616);
                paintInstancePaint3.setColor(-436207616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.3333f, 1.66602f);
                pathInstancePath.cubicTo(12.7015f, 1.66602f, 13.0f, 1.96449f, 13.0f, 2.33268f);
                pathInstancePath.lineTo(13.0f, 13.666f);
                pathInstancePath.cubicTo(13.0f, 14.0342f, 12.7015f, 14.3327f, 12.3333f, 14.3327f);
                pathInstancePath.lineTo(3.66667f, 14.3327f);
                pathInstancePath.cubicTo(3.29848f, 14.3327f, 3.0f, 14.0342f, 3.0f, 13.666f);
                pathInstancePath.lineTo(3.0f, 2.33268f);
                pathInstancePath.cubicTo(3.0f, 1.96449f, 3.29848f, 1.66602f, 3.66667f, 1.66602f);
                pathInstancePath.lineTo(12.3333f, 1.66602f);
                pathInstancePath.close();
                pathInstancePath.moveTo(12.2f, 2.46602f);
                pathInstancePath.lineTo(3.8f, 2.46602f);
                pathInstancePath.lineTo(3.79962f, 4.72992f);
                pathInstancePath.cubicTo(4.44746f, 5.50289f, 5.4432f, 6.08563f, 6.61543f, 6.34629f);
                pathInstancePath.cubicTo(6.58771f, 6.45806f, 6.57143f, 6.57429f, 6.57143f, 6.6947f);
                pathInstancePath.cubicTo(6.57143f, 6.74245f, 6.574f, 6.78964f, 6.57857f, 6.83624f);
                pathInstancePath.cubicTo(5.55634f, 6.67619f, 4.61334f, 6.34686f, 3.80011f, 5.88768f);
                pathInstancePath.lineTo(3.8f, 13.5327f);
                pathInstancePath.lineTo(12.2f, 13.5327f);
                pathInstancePath.lineTo(12.2006f, 5.8873f);
                pathInstancePath.cubicTo(11.3872f, 6.34668f, 10.4439f, 6.67615f, 9.42143f, 6.83624f);
                pathInstancePath.cubicTo(9.426f, 6.78964f, 9.42857f, 6.74245f, 9.42857f, 6.6947f);
                pathInstancePath.cubicTo(9.42857f, 6.57429f, 9.41229f, 6.45806f, 9.38457f, 6.34629f);
                pathInstancePath.cubicTo(10.5571f, 6.08556f, 11.5531f, 5.50255f, 12.2009f, 4.72925f);
                pathInstancePath.lineTo(12.2f, 2.46602f);
                pathInstancePath.close();
                pathInstancePath.moveTo(8.0f, 5.62433f);
                pathInstancePath.cubicTo(8.5753f, 5.62433f, 9.04167f, 6.0907f, 9.04167f, 6.666f);
                pathInstancePath.cubicTo(9.04167f, 7.2413f, 8.5753f, 7.70767f, 8.0f, 7.70767f);
                pathInstancePath.cubicTo(7.4247f, 7.70767f, 6.95833f, 7.2413f, 6.95833f, 6.666f);
                pathInstancePath.cubicTo(6.95833f, 6.0907f, 7.4247f, 5.62433f, 8.0f, 5.62433f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
