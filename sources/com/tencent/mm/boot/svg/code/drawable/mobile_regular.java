package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class mobile_regular extends c {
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
                pathInstancePath.moveTo(12.0f, 20.0f);
                pathInstancePath.cubicTo(12.5523f, 20.0f, 13.0f, 19.5523f, 13.0f, 19.0f);
                pathInstancePath.cubicTo(13.0f, 18.4477f, 12.5523f, 18.0f, 12.0f, 18.0f);
                pathInstancePath.cubicTo(11.4477f, 18.0f, 11.0f, 18.4477f, 11.0f, 19.0f);
                pathInstancePath.cubicTo(11.0f, 19.5523f, 11.4477f, 20.0f, 12.0f, 20.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                canvas.save();
                Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
                paintInstancePaint4.setColor(-16777216);
                Path pathInstancePath2 = c.instancePath(looper);
                pathInstancePath2.moveTo(5.0f, 3.0f);
                pathInstancePath2.cubicTo(5.0f, 2.44772f, 5.44772f, 2.0f, 6.0f, 2.0f);
                pathInstancePath2.lineTo(18.0f, 2.0f);
                pathInstancePath2.cubicTo(18.5523f, 2.0f, 19.0f, 2.44772f, 19.0f, 3.0f);
                pathInstancePath2.lineTo(19.0f, 21.0f);
                pathInstancePath2.cubicTo(19.0f, 21.5523f, 18.5523f, 22.0f, 18.0f, 22.0f);
                pathInstancePath2.lineTo(6.0f, 22.0f);
                pathInstancePath2.cubicTo(5.44772f, 22.0f, 5.0f, 21.5523f, 5.0f, 21.0f);
                pathInstancePath2.lineTo(5.0f, 3.0f);
                pathInstancePath2.close();
                pathInstancePath2.moveTo(6.2f, 20.8f);
                pathInstancePath2.lineTo(6.2f, 3.2f);
                pathInstancePath2.lineTo(17.8f, 3.2f);
                pathInstancePath2.lineTo(17.8f, 20.8f);
                pathInstancePath2.lineTo(6.2f, 20.8f);
                pathInstancePath2.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
                canvas.drawPath(pathInstancePath2, paintInstancePaint4);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
