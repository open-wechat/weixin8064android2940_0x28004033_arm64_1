package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class exdevice_send_success extends c {
    private final int width = 64;
    private final int height = 64;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 64;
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
                c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(32.0f, 0.0f);
                pathInstancePath.cubicTo(49.67311f, 0.0f, 64.0f, 14.326888f, 64.0f, 32.0f);
                pathInstancePath.cubicTo(64.0f, 49.67311f, 49.67311f, 64.0f, 32.0f, 64.0f);
                pathInstancePath.cubicTo(14.326888f, 64.0f, 0.0f, 49.67311f, 0.0f, 32.0f);
                pathInstancePath.cubicTo(0.0f, 14.326888f, 14.326888f, 0.0f, 32.0f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(46.152813f, 20.928f);
                pathInstancePath.lineTo(28.234999f, 38.845814f);
                pathInstancePath.lineTo(19.38412f, 29.994934f);
                pathInstancePath.lineTo(16.0f, 33.379055f);
                pathInstancePath.lineTo(26.956928f, 44.343906f);
                pathInstancePath.cubicTo(26.956797f, 44.344173f, 26.956863f, 44.34424f, 26.956928f, 44.344303f);
                pathInstancePath.lineTo(27.07918f, 44.456097f);
                pathInstancePath.cubicTo(27.793375f, 45.05233f, 28.85748f, 45.015285f, 29.528028f, 44.34464f);
                pathInstancePath.lineTo(29.528028f, 44.34464f);
                pathInstancePath.lineTo(49.552902f, 24.328089f);
                pathInstancePath.lineTo(46.152813f, 20.928f);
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
