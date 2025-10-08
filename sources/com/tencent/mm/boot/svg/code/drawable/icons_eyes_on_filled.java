package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_eyes_on_filled extends c {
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
                canvas.save();
                Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint3.setColor(-16777216);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(1.0f, 12.0f);
                pathInstancePath.cubicTo(3.02794f, 7.84763f, 7.19221f, 5.0f, 12.0f, 5.0f);
                pathInstancePath.cubicTo(16.8078f, 5.0f, 20.9721f, 7.84763f, 23.0f, 12.0f);
                pathInstancePath.cubicTo(20.9721f, 16.1524f, 16.8078f, 19.0f, 12.0f, 19.0f);
                pathInstancePath.cubicTo(7.19221f, 19.0f, 3.02794f, 16.1524f, 1.0f, 12.0f);
                pathInstancePath.close();
                pathInstancePath.moveTo(15.5f, 12.0f);
                pathInstancePath.cubicTo(15.5f, 13.933f, 13.933f, 15.5f, 12.0f, 15.5f);
                pathInstancePath.cubicTo(10.067f, 15.5f, 8.5f, 13.933f, 8.5f, 12.0f);
                pathInstancePath.cubicTo(8.5f, 10.067f, 10.067f, 8.5f, 12.0f, 8.5f);
                pathInstancePath.cubicTo(13.933f, 8.5f, 15.5f, 10.067f, 15.5f, 12.0f);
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
