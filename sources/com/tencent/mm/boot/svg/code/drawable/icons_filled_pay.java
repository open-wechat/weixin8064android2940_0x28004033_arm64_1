package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_filled_pay extends c {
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
        pathInstancePath.moveTo(12.0f, 45.0f);
        pathInstancePath.lineTo(12.0f, 54.0f);
        pathInstancePath.lineTo(24.0f, 54.0f);
        pathInstancePath.lineTo(24.0f, 60.0f);
        pathInstancePath.lineTo(9.0f, 60.0f);
        pathInstancePath.cubicTo(7.343146f, 60.0f, 6.0f, 58.656853f, 6.0f, 57.0f);
        pathInstancePath.lineTo(6.0f, 57.0f);
        pathInstancePath.lineTo(6.0f, 45.0f);
        pathInstancePath.lineTo(12.0f, 45.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(66.0f, 45.0f);
        pathInstancePath.lineTo(66.0f, 57.0f);
        pathInstancePath.cubicTo(66.0f, 58.656853f, 64.65685f, 60.0f, 63.0f, 60.0f);
        pathInstancePath.lineTo(48.0f, 60.0f);
        pathInstancePath.lineTo(48.0f, 54.0f);
        pathInstancePath.lineTo(60.0f, 54.0f);
        pathInstancePath.lineTo(60.0f, 45.0f);
        pathInstancePath.lineTo(66.0f, 45.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(48.72792f, 24.514719f);
        pathInstancePath.lineTo(52.970562f, 28.757359f);
        pathInstancePath.lineTo(33.87868f, 47.849243f);
        pathInstancePath.cubicTo(33.363186f, 48.364735f, 32.706768f, 48.65341f, 32.03344f, 48.71527f);
        pathInstancePath.lineTo(31.84948f, 48.726517f);
        pathInstancePath.lineTo(31.84948f, 48.726517f);
        pathInstancePath.lineTo(31.66524f, 48.726517f);
        pathInstancePath.cubicTo(30.928463f, 48.70402f, 30.198395f, 48.4116f, 29.63604f, 47.849243f);
        pathInstancePath.lineTo(19.029438f, 37.24264f);
        pathInstancePath.lineTo(23.272078f, 33.0f);
        pathInstancePath.lineTo(31.757f, 41.485f);
        pathInstancePath.lineTo(48.72792f, 24.514719f);
        pathInstancePath.close();
        pathInstancePath.moveTo(24.0f, 12.0f);
        pathInstancePath.lineTo(24.0f, 18.0f);
        pathInstancePath.lineTo(12.0f, 18.0f);
        pathInstancePath.lineTo(12.0f, 27.0f);
        pathInstancePath.lineTo(6.0f, 27.0f);
        pathInstancePath.lineTo(6.0f, 15.0f);
        pathInstancePath.cubicTo(6.0f, 13.343145f, 7.343146f, 12.0f, 9.0f, 12.0f);
        pathInstancePath.lineTo(24.0f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(63.0f, 12.0f);
        pathInstancePath.cubicTo(64.65685f, 12.0f, 66.0f, 13.343145f, 66.0f, 15.0f);
        pathInstancePath.lineTo(66.0f, 15.0f);
        pathInstancePath.lineTo(66.0f, 27.0f);
        pathInstancePath.lineTo(60.0f, 27.0f);
        pathInstancePath.lineTo(60.0f, 18.0f);
        pathInstancePath.lineTo(48.0f, 18.0f);
        pathInstancePath.lineTo(48.0f, 12.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
