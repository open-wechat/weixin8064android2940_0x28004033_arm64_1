package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class location_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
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
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16268960);
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(12.166622f, 11.833367f);
                pathInstancePath.lineTo(4.5139213f, 11.833367f);
                pathInstancePath.cubicTo(4.2300906f, 11.833367f, 4.0f, 11.603278f, 4.0f, 11.319449f);
                pathInstancePath.cubicTo(4.0f, 11.117918f, 4.117793f, 10.934987f, 4.3012614f, 10.851594f);
                pathInstancePath.lineTo(19.273418f, 4.0461893f);
                pathInstancePath.cubicTo(19.531809f, 3.928741f, 19.836487f, 4.0429964f, 19.953936f, 4.3013854f);
                pathInstancePath.cubicTo(20.015356f, 4.4365077f, 20.015354f, 4.5915856f, 19.953934f, 4.7267075f);
                pathInstancePath.lineTo(13.148398f, 19.69862f);
                pathInstancePath.cubicTo(13.030948f, 19.957006f, 12.726269f, 20.07126f, 12.467878f, 19.95381f);
                pathInstancePath.cubicTo(12.284413f, 19.870415f, 12.166622f, 19.687485f, 12.166622f, 19.485956f);
                pathInstancePath.lineTo(12.166622f, 11.833367f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
