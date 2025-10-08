package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class copy_regular extends c {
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
        pathInstancePath.moveTo(19.0f, 18.0f);
        pathInstancePath.lineTo(16.0f, 18.0f);
        pathInstancePath.lineTo(16.0f, 21.0f);
        pathInstancePath.cubicTo(16.0f, 21.5523f, 15.5523f, 22.0f, 15.0f, 22.0f);
        pathInstancePath.lineTo(5.0f, 22.0f);
        pathInstancePath.cubicTo(4.44772f, 22.0f, 4.0f, 21.5523f, 4.0f, 21.0f);
        pathInstancePath.lineTo(4.0f, 7.0f);
        pathInstancePath.cubicTo(4.0f, 6.44771f, 4.44771f, 6.0f, 5.0f, 6.0f);
        pathInstancePath.lineTo(8.0f, 6.0f);
        pathInstancePath.lineTo(8.0f, 3.0f);
        pathInstancePath.cubicTo(8.0f, 2.44771f, 8.44772f, 2.0f, 9.0f, 2.0f);
        pathInstancePath.lineTo(19.0f, 2.0f);
        pathInstancePath.cubicTo(19.5523f, 2.0f, 20.0f, 2.44771f, 20.0f, 3.0f);
        pathInstancePath.lineTo(20.0f, 17.0f);
        pathInstancePath.cubicTo(20.0f, 17.5523f, 19.5523f, 18.0f, 19.0f, 18.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(9.2f, 6.0f);
        pathInstancePath.lineTo(15.0f, 6.0f);
        pathInstancePath.cubicTo(15.5523f, 6.0f, 16.0f, 6.44771f, 16.0f, 7.0f);
        pathInstancePath.lineTo(16.0f, 16.8f);
        pathInstancePath.lineTo(18.8f, 16.8f);
        pathInstancePath.lineTo(18.8f, 3.2f);
        pathInstancePath.lineTo(9.2f, 3.2f);
        pathInstancePath.lineTo(9.2f, 6.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(5.2f, 20.8f);
        pathInstancePath.lineTo(14.8f, 20.8f);
        pathInstancePath.lineTo(14.8f, 7.2f);
        pathInstancePath.lineTo(5.2f, 7.2f);
        pathInstancePath.lineTo(5.2f, 20.8f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
