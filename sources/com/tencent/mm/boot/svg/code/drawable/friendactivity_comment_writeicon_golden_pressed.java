package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class friendactivity_comment_writeicon_golden_pressed extends c {
    private final int width = 54;
    private final int height = 48;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 54;
        }
        if (i16 == 1) {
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
            Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
            paintInstancePaint3.setColor(-7503);
            canvas.save();
            Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
            Path pathInstancePath = c.instancePath(looper);
            pathInstancePath.moveTo(21.993774f, 38.0f);
            pathInstancePath.lineTo(51.00044f, 38.0f);
            pathInstancePath.cubicTo(52.66516f, 38.0f, 54.0f, 36.6579f, 54.0f, 35.00234f);
            pathInstancePath.lineTo(54.0f, 2.99766f);
            pathInstancePath.cubicTo(54.0f, 1.3524401f, 52.65705f, 0.0f, 51.00044f, 0.0f);
            pathInstancePath.lineTo(2.9995608f, 0.0f);
            pathInstancePath.cubicTo(1.3348389f, 0.0f, 0.0f, 1.342098f, 0.0f, 2.99766f);
            pathInstancePath.lineTo(0.0f, 35.00234f);
            pathInstancePath.cubicTo(0.0f, 36.64756f, 1.3429492f, 38.0f, 2.9995608f, 38.0f);
            pathInstancePath.lineTo(9.0f, 38.0f);
            pathInstancePath.lineTo(9.0f, 47.950085f);
            pathInstancePath.lineTo(21.993774f, 38.0f);
            pathInstancePath.close();
            pathInstancePath.moveTo(19.0f, 32.0f);
            pathInstancePath.lineTo(48.0f, 32.0f);
            pathInstancePath.lineTo(48.0f, 6.0f);
            pathInstancePath.lineTo(6.0f, 6.0f);
            pathInstancePath.lineTo(6.0f, 32.0f);
            pathInstancePath.lineTo(15.0f, 32.0f);
            pathInstancePath.lineTo(15.0f, 36.0f);
            pathInstancePath.lineTo(19.0f, 32.0f);
            pathInstancePath.lineTo(19.0f, 32.0f);
            pathInstancePath.close();
            WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
            canvas.drawPath(pathInstancePath, paintInstancePaint4);
            canvas.restore();
            c.done(looper);
        }
        return 0;
    }
}
