package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class chat_comment_channel_close extends c {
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
                paintInstancePaint3.setColor(-2130706433);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(8.00004f, 14.6668f);
                pathInstancePath.cubicTo(4.31814f, 14.6668f, 1.33337f, 11.6821f, 1.33337f, 8.00016f);
                pathInstancePath.cubicTo(1.33337f, 4.31826f, 4.31814f, 1.3335f, 8.00004f, 1.3335f);
                pathInstancePath.cubicTo(11.6819f, 1.3335f, 14.6667f, 4.31826f, 14.6667f, 8.00016f);
                pathInstancePath.cubicTo(14.6667f, 11.6821f, 11.6819f, 14.6668f, 8.00004f, 14.6668f);
                pathInstancePath.close();
                pathInstancePath.moveTo(10.0035f, 5.28956f);
                pathInstancePath.lineTo(10.7106f, 5.99666f);
                pathInstancePath.lineTo(8.70715f, 8.00016f);
                pathInstancePath.lineTo(10.7106f, 10.0036f);
                pathInstancePath.lineTo(10.0035f, 10.7107f);
                pathInstancePath.lineTo(8.00004f, 8.70727f);
                pathInstancePath.lineTo(5.9966f, 10.7107f);
                pathInstancePath.lineTo(5.2895f, 10.0036f);
                pathInstancePath.lineTo(7.29293f, 8.00016f);
                pathInstancePath.lineTo(5.28944f, 5.99666f);
                pathInstancePath.lineTo(5.99654f, 5.28956f);
                pathInstancePath.lineTo(8.00004f, 7.29306f);
                pathInstancePath.lineTo(10.0035f, 5.28956f);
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
