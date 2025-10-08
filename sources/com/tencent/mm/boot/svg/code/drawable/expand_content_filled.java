package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class expand_content_filled extends c {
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
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(10.0f, 5.5f);
        pathInstancePath.lineTo(18.5f, 5.5f);
        pathInstancePath.lineTo(18.5f, 14.0f);
        pathInstancePath.lineTo(20.5f, 14.0f);
        pathInstancePath.lineTo(20.5f, 4.92857f);
        pathInstancePath.cubicTo(20.5f, 4.13959f, 19.8604f, 3.5f, 19.0714f, 3.5f);
        pathInstancePath.lineTo(10.0f, 3.5f);
        pathInstancePath.lineTo(10.0f, 5.5f);
        pathInstancePath.close();
        pathInstancePath.moveTo(14.0f, 18.5f);
        pathInstancePath.lineTo(5.5f, 18.5f);
        pathInstancePath.lineTo(5.5f, 10.0f);
        pathInstancePath.lineTo(3.5f, 10.0f);
        pathInstancePath.lineTo(3.5f, 19.0714f);
        pathInstancePath.cubicTo(3.5f, 19.8604f, 4.1396f, 20.5f, 4.92857f, 20.5f);
        pathInstancePath.lineTo(14.0f, 20.5f);
        pathInstancePath.lineTo(14.0f, 18.5f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
