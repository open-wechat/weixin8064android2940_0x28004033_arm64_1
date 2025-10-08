package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class friendactivity_writeicon_golden extends c {
    private final int width = 38;
    private final int height = 33;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 38;
        }
        if (i16 == 1) {
            return 33;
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
            paintInstancePaint3.setColor(-4547478);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(14.666667f, 23.0f);
            pathInstancePath.lineTo(33.0f, 23.0f);
            pathInstancePath.lineTo(33.0f, 5.0f);
            pathInstancePath.lineTo(5.0f, 5.0f);
            pathInstancePath.lineTo(5.0f, 23.0f);
            pathInstancePath.lineTo(11.0f, 23.0f);
            pathInstancePath.lineTo(11.0f, 26.0f);
            pathInstancePath.lineTo(14.666667f, 23.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(15.222222f, 27.0f);
            pathInstancePath.lineTo(35.000294f, 27.0f);
            pathInstancePath.cubicTo(36.110107f, 27.0f, 37.0f, 26.105911f, 37.0f, 25.002995f);
            pathInstancePath.lineTo(37.0f, 2.9970047f);
            pathInstancePath.cubicTo(37.0f, 1.8949789f, 36.104702f, 1.0f, 35.000294f, 1.0f);
            pathInstancePath.lineTo(2.9997072f, 1.0f);
            pathInstancePath.cubicTo(1.8898926f, 1.0f, 1.0f, 1.8940895f, 1.0f, 2.9970047f);
            pathInstancePath.lineTo(1.0f, 25.002995f);
            pathInstancePath.cubicTo(1.0f, 26.10502f, 1.8952994f, 27.0f, 2.9997072f, 27.0f);
            pathInstancePath.lineTo(8.0f, 27.0f);
            pathInstancePath.lineTo(8.0f, 32.0f);
            pathInstancePath.lineTo(15.222222f, 27.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
