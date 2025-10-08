package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class confirm_dialog_successful_icon extends c {
    private final int width = 120;
    private final int height = 80;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 120;
        }
        if (i16 == 1) {
            return 80;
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-12206054);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(46.16f, 67.69f);
            pathInstancePath.cubicTo(68.72f, 45.13f, 91.28f, 22.57f, 113.84f, 0.01f);
            pathInstancePath.cubicTo(115.9f, 2.05f, 117.95f, 4.1f, 119.99f, 6.16f);
            pathInstancePath.cubicTo(95.39f, 30.78f, 70.77f, 55.38f, 46.16f, 79.99f);
            pathInstancePath.cubicTo(30.77f, 64.62f, 15.38f, 49.24f, 0.01f, 33.85f);
            pathInstancePath.cubicTo(2.05f, 31.79f, 4.1f, 29.74f, 6.16f, 27.71f);
            pathInstancePath.cubicTo(19.5f, 41.02f, 32.81f, 54.37f, 46.16f, 67.69f);
            pathInstancePath.lineTo(46.16f, 67.69f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
