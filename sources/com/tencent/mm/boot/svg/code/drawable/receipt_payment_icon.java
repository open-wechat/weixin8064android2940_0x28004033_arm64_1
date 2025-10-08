package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class receipt_payment_icon extends c {
    private final int width = 88;
    private final int height = 88;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 88;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-1);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(20.0f, 53.0f);
        pathInstancePath.lineTo(20.0f, 62.0f);
        pathInstancePath.lineTo(32.0f, 62.0f);
        pathInstancePath.lineTo(32.0f, 68.0f);
        pathInstancePath.lineTo(17.0f, 68.0f);
        pathInstancePath.cubicTo(15.343145f, 68.0f, 14.0f, 66.65685f, 14.0f, 65.0f);
        pathInstancePath.lineTo(14.0f, 65.0f);
        pathInstancePath.lineTo(14.0f, 53.0f);
        pathInstancePath.lineTo(20.0f, 53.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(74.0f, 53.0f);
        pathInstancePath.lineTo(74.0f, 65.0f);
        pathInstancePath.cubicTo(74.0f, 66.65685f, 72.65685f, 68.0f, 71.0f, 68.0f);
        pathInstancePath.lineTo(56.0f, 68.0f);
        pathInstancePath.lineTo(56.0f, 62.0f);
        pathInstancePath.lineTo(68.0f, 62.0f);
        pathInstancePath.lineTo(68.0f, 53.0f);
        pathInstancePath.lineTo(74.0f, 53.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(56.72792f, 32.514717f);
        pathInstancePath.lineTo(60.970562f, 36.75736f);
        pathInstancePath.lineTo(41.87868f, 55.849243f);
        pathInstancePath.cubicTo(41.363186f, 56.364735f, 40.706768f, 56.65341f, 40.03344f, 56.71527f);
        pathInstancePath.lineTo(39.84948f, 56.726517f);
        pathInstancePath.lineTo(39.84948f, 56.726517f);
        pathInstancePath.lineTo(39.665237f, 56.726517f);
        pathInstancePath.cubicTo(38.928463f, 56.70402f, 38.198395f, 56.4116f, 37.63604f, 55.849243f);
        pathInstancePath.lineTo(27.029438f, 45.24264f);
        pathInstancePath.lineTo(31.272078f, 41.0f);
        pathInstancePath.lineTo(39.757f, 49.485f);
        pathInstancePath.lineTo(56.72792f, 32.514717f);
        pathInstancePath.close();
        pathInstancePath.moveTo(32.0f, 20.0f);
        pathInstancePath.lineTo(32.0f, 26.0f);
        pathInstancePath.lineTo(20.0f, 26.0f);
        pathInstancePath.lineTo(20.0f, 35.0f);
        pathInstancePath.lineTo(14.0f, 35.0f);
        pathInstancePath.lineTo(14.0f, 23.0f);
        pathInstancePath.cubicTo(14.0f, 21.343145f, 15.343145f, 20.0f, 17.0f, 20.0f);
        pathInstancePath.lineTo(32.0f, 20.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(71.0f, 20.0f);
        pathInstancePath.cubicTo(72.65685f, 20.0f, 74.0f, 21.343145f, 74.0f, 23.0f);
        pathInstancePath.lineTo(74.0f, 23.0f);
        pathInstancePath.lineTo(74.0f, 35.0f);
        pathInstancePath.lineTo(68.0f, 35.0f);
        pathInstancePath.lineTo(68.0f, 26.0f);
        pathInstancePath.lineTo(56.0f, 26.0f);
        pathInstancePath.lineTo(56.0f, 20.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
