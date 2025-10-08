package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class pause_filled extends c {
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
        pathInstancePath.moveTo(5.5f, 5.5f);
        pathInstancePath.cubicTo(5.5f, 4.94772f, 5.94772f, 4.5f, 6.5f, 4.5f);
        pathInstancePath.lineTo(8.5f, 4.5f);
        pathInstancePath.cubicTo(9.05228f, 4.5f, 9.5f, 4.94772f, 9.5f, 5.5f);
        pathInstancePath.lineTo(9.5f, 18.5f);
        pathInstancePath.cubicTo(9.5f, 19.0523f, 9.05228f, 19.5f, 8.5f, 19.5f);
        pathInstancePath.lineTo(6.5f, 19.5f);
        pathInstancePath.cubicTo(5.94772f, 19.5f, 5.5f, 19.0523f, 5.5f, 18.5f);
        pathInstancePath.lineTo(5.5f, 5.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.5f, 5.5f);
        pathInstancePath2.cubicTo(14.5f, 4.94772f, 14.9477f, 4.5f, 15.5f, 4.5f);
        pathInstancePath2.lineTo(17.5f, 4.5f);
        pathInstancePath2.cubicTo(18.0523f, 4.5f, 18.5f, 4.94772f, 18.5f, 5.5f);
        pathInstancePath2.lineTo(18.5f, 18.5f);
        pathInstancePath2.cubicTo(18.5f, 19.0523f, 18.0523f, 19.5f, 17.5f, 19.5f);
        pathInstancePath2.lineTo(15.5f, 19.5f);
        pathInstancePath2.cubicTo(14.9477f, 19.5f, 14.5f, 19.0523f, 14.5f, 18.5f);
        pathInstancePath2.lineTo(14.5f, 5.5f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
