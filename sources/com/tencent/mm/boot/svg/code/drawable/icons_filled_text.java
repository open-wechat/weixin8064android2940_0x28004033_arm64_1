package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_text extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
        c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 9.0f);
        pathInstancePath.lineTo(60.0f, 9.0f);
        pathInstancePath.cubicTo(61.656853f, 9.0f, 63.0f, 10.343145f, 63.0f, 12.0f);
        pathInstancePath.lineTo(63.0f, 60.0f);
        pathInstancePath.cubicTo(63.0f, 61.656853f, 61.656853f, 63.0f, 60.0f, 63.0f);
        pathInstancePath.lineTo(12.0f, 63.0f);
        pathInstancePath.cubicTo(10.343145f, 63.0f, 9.0f, 61.656853f, 9.0f, 60.0f);
        pathInstancePath.lineTo(9.0f, 12.0f);
        pathInstancePath.cubicTo(9.0f, 10.343145f, 10.343145f, 9.0f, 12.0f, 9.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(39.0f, 27.0f);
        pathInstancePath.lineTo(49.5f, 27.0f);
        pathInstancePath.lineTo(49.5f, 21.0f);
        pathInstancePath.lineTo(22.5f, 21.0f);
        pathInstancePath.lineTo(22.5f, 27.0f);
        pathInstancePath.lineTo(33.0f, 27.0f);
        pathInstancePath.lineTo(33.0f, 51.0f);
        pathInstancePath.lineTo(39.0f, 51.0f);
        pathInstancePath.lineTo(39.0f, 27.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
