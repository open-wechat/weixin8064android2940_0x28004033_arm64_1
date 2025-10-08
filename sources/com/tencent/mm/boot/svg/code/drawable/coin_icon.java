package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class coin_icon extends c {
    private final int width = 72;
    private final int height = 72;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 72;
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
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(55.878906f, 19.71875f);
            pathInstancePath.cubicTo(52.84375f, 16.683594f, 48.882812f, 14.984375f, 44.53125f, 14.535156f);
            pathInstancePath.cubicTo(43.98047f, 15.878906f, 43.128906f, 17.394531f, 41.84375f, 19.171875f);
            pathInstancePath.cubicTo(38.19922f, 24.207031f, 32.617188f, 26.589844f, 32.617188f, 26.589844f);
            pathInstancePath.cubicTo(32.617188f, 26.589844f, 38.46875f, 20.359375f, 39.160156f, 14.398438f);
            pathInstancePath.cubicTo(39.507812f, 11.433594f, 38.898438f, 7.738281f, 37.578125f, 6.402344f);
            pathInstancePath.cubicTo(36.79297f, 5.601562f, 35.445312f, 6.070312f, 35.33203f, 7.183594f);
            pathInstancePath.cubicTo(35.15625f, 9.015625f, 34.476562f, 11.519531f, 32.691406f, 13.894531f);
            pathInstancePath.cubicTo(31.265625f, 15.800781f, 28.234375f, 17.996094f, 27.152344f, 18.75f);
            pathInstancePath.cubicTo(24.542969f, 20.28125f, 22.023438f, 22.203125f, 19.710938f, 24.515625f);
            pathInstancePath.cubicTo(8.402344f, 35.82422f, 6.253906f, 52.01953f, 14.917969f, 60.683594f);
            pathInstancePath.cubicTo(23.578125f, 69.34375f, 39.773438f, 67.19922f, 51.08203f, 55.88672f);
            pathInstancePath.cubicTo(62.39453f, 44.57422f, 64.54297f, 28.382812f, 55.878906f, 19.71875f);
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
