package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radio_on_easymode extends c {
    private final int width = 60;
    private final int height = 60;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 60;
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
            c.instancePaint(paintInstancePaint2, looper).setStrokeWidth(1.0f);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(60.0f, 0.0f);
            pathInstancePath.lineTo(60.0f, 60.0f);
            pathInstancePath.lineTo(0.0f, 60.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-16676542);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(30.0f, 16.0f);
            pathInstancePath2.cubicTo(22.16f, 16.0f, 16.0f, 22.16f, 16.0f, 30.0f);
            pathInstancePath2.cubicTo(16.0f, 37.84f, 22.16f, 44.0f, 30.0f, 44.0f);
            pathInstancePath2.cubicTo(37.84f, 44.0f, 44.0f, 37.84f, 44.0f, 30.0f);
            pathInstancePath2.cubicTo(44.0f, 22.16f, 37.84f, 16.0f, 30.0f, 16.0f);
            pathInstancePath2.lineTo(30.0f, 16.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(30.0f, 6.0f);
            pathInstancePath2.cubicTo(16.8f, 6.0f, 6.0f, 16.8f, 6.0f, 30.0f);
            pathInstancePath2.cubicTo(6.0f, 43.2f, 16.8f, 54.0f, 30.0f, 54.0f);
            pathInstancePath2.cubicTo(43.2f, 54.0f, 54.0f, 43.2f, 54.0f, 30.0f);
            pathInstancePath2.cubicTo(54.0f, 16.8f, 43.2f, 6.0f, 30.0f, 6.0f);
            pathInstancePath2.lineTo(30.0f, 6.0f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(10.0f, 30.0f);
            pathInstancePath2.cubicTo(10.0f, 19.0f, 19.0f, 10.0f, 30.0f, 10.0f);
            pathInstancePath2.cubicTo(41.0f, 10.0f, 50.0f, 19.0f, 50.0f, 30.0f);
            pathInstancePath2.cubicTo(50.0f, 41.0f, 41.0f, 50.0f, 30.0f, 50.0f);
            pathInstancePath2.cubicTo(19.0f, 50.0f, 10.0f, 41.0f, 10.0f, 30.0f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
