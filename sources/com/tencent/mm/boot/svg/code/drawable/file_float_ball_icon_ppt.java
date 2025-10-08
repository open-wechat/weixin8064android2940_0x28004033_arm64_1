package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class file_float_ball_icon_ppt extends c {
    private final int width = 48;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 48;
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
            canvas.save();
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-892609);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(0.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 0.0f);
            pathInstancePath.lineTo(48.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 48.0f);
            pathInstancePath.lineTo(0.0f, 0.0f);
            pathInstancePath.close();
            canvas.drawPath(pathInstancePath, paintInstancePaint3);
            canvas.restore();
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint4.setColor(-1);
            Path pathInstancePath2 = c.instancePath(looper);
            pathInstancePath2.moveTo(19.751953f, 16.089844f);
            pathInstancePath2.lineTo(26.326172f, 16.089844f);
            pathInstancePath2.cubicTo(29.689453f, 16.089844f, 32.021484f, 18.375f, 32.021484f, 21.75f);
            pathInstancePath2.cubicTo(32.021484f, 25.125f, 29.61914f, 27.410156f, 26.197266f, 27.410156f);
            pathInstancePath2.lineTo(22.77539f, 27.410156f);
            pathInstancePath2.lineTo(22.77539f, 33.0f);
            pathInstancePath2.lineTo(19.751953f, 33.0f);
            pathInstancePath2.lineTo(19.751953f, 16.089844f);
            pathInstancePath2.close();
            pathInstancePath2.moveTo(22.77539f, 18.5625f);
            pathInstancePath2.lineTo(22.77539f, 24.972656f);
            pathInstancePath2.lineTo(25.517578f, 24.972656f);
            pathInstancePath2.cubicTo(27.685547f, 24.972656f, 28.951172f, 23.800781f, 28.951172f, 21.75f);
            pathInstancePath2.cubicTo(28.951172f, 19.722656f, 27.697266f, 18.5625f, 25.529297f, 18.5625f);
            pathInstancePath2.lineTo(22.77539f, 18.5625f);
            pathInstancePath2.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 1);
            canvas.drawPath(pathInstancePath2, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
