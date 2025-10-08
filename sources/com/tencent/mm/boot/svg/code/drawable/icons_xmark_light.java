package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_xmark_light extends c {
    private final int width = 20;
    private final int height = 20;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 20;
        }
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
            paintInstancePaint3.setColor(419430400);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(10.0f, 2.0f);
            pathInstancePath.cubicTo(14.418278f, 2.0f, 18.0f, 5.581722f, 18.0f, 10.0f);
            pathInstancePath.cubicTo(18.0f, 14.418278f, 14.418278f, 18.0f, 10.0f, 18.0f);
            pathInstancePath.cubicTo(5.581722f, 18.0f, 2.0f, 14.418278f, 2.0f, 10.0f);
            pathInstancePath.cubicTo(2.0f, 5.581722f, 5.581722f, 2.0f, 10.0f, 2.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-436207616);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(12.5927f, 6.70016f);
            pathInstancePath2.lineTo(13.2998f, 7.40727f);
            pathInstancePath2.lineTo(10.7071f, 9.99999f);
            pathInstancePath2.lineTo(13.2663f, 12.5592f);
            pathInstancePath2.lineTo(12.5592f, 13.2663f);
            pathInstancePath2.lineTo(9.99995f, 10.7071f);
            pathInstancePath2.lineTo(7.40722f, 13.2998f);
            pathInstancePath2.lineTo(6.70011f, 12.5927f);
            pathInstancePath2.lineTo(9.29285f, 9.99999f);
            pathInstancePath2.lineTo(6.66663f, 7.37376f);
            pathInstancePath2.lineTo(7.37373f, 6.66666f);
            pathInstancePath2.lineTo(9.99995f, 9.29288f);
            pathInstancePath2.lineTo(12.5927f, 6.70016f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
