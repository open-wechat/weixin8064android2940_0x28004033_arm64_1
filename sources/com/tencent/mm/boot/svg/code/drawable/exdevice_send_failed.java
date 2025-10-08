package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class exdevice_send_failed extends c {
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
                paintInstancePaint3.setColor(-372399);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(32.0f, 0.0f);
                pathInstancePath.cubicTo(49.67311f, 0.0f, 64.0f, 14.326888f, 64.0f, 32.0f);
                pathInstancePath.cubicTo(64.0f, 49.67311f, 49.67311f, 64.0f, 32.0f, 64.0f);
                pathInstancePath.cubicTo(14.326888f, 64.0f, 0.0f, 49.67311f, 0.0f, 32.0f);
                pathInstancePath.cubicTo(0.0f, 14.326888f, 14.326888f, 0.0f, 32.0f, 0.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(31.985626f, 42.684376f);
                pathInstancePath.cubicTo(30.388752f, 42.684376f, 29.12f, 43.909374f, 29.12f, 45.50625f);
                pathInstancePath.cubicTo(29.12f, 47.103127f, 30.388752f, 48.328125f, 31.985626f, 48.328125f);
                pathInstancePath.cubicTo(33.62625f, 48.328125f, 34.873127f, 47.103127f, 34.873127f, 45.50625f);
                pathInstancePath.cubicTo(34.873127f, 43.909374f, 33.62625f, 42.684376f, 31.985626f, 42.684376f);
                pathInstancePath.close();
                pathInstancePath.moveTo(34.435627f, 13.234375f);
                pathInstancePath.lineTo(29.5575f, 13.234375f);
                pathInstancePath.lineTo(29.907501f, 37.54375f);
                pathInstancePath.lineTo(34.085625f, 37.54375f);
                pathInstancePath.lineTo(34.435627f, 13.234375f);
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
