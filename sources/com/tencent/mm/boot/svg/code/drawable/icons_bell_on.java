package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_bell_on extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        int i17 = 24;
        if (i16 != 0 && i16 != 1) {
            i17 = 0;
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
                paintInstancePaint3.setColor(-15616);
                Path pathInstancePath = c.instancePath(looper);
                pathInstancePath.moveTo(10.9999f, 20.0f);
                pathInstancePath.lineTo(5.1866f, 20.0f);
                pathInstancePath.cubicTo(4.3807f, 20.0f, 3.901f, 19.061f, 4.38073f, 18.408f);
                pathInstancePath.cubicTo(5.46019f, 16.9387f, 5.99989f, 15.4693f, 5.99989f, 14.0f);
                pathInstancePath.lineTo(5.99989f, 10.0f);
                pathInstancePath.cubicTo(5.99989f, 7.37734f, 7.6826f, 5.14769f, 10.0273f, 4.3318f);
                pathInstancePath.cubicTo(10.0093f, 4.22388f, 9.99989f, 4.11304f, 9.99989f, 4.0f);
                pathInstancePath.cubicTo(9.99989f, 2.89543f, 10.8953f, 2.0f, 11.9999f, 2.0f);
                pathInstancePath.cubicTo(13.1045f, 2.0f, 13.9999f, 2.89543f, 13.9999f, 4.0f);
                pathInstancePath.cubicTo(13.9999f, 4.11304f, 13.9905f, 4.22388f, 13.9725f, 4.3318f);
                pathInstancePath.cubicTo(16.3172f, 5.14769f, 17.9999f, 7.37734f, 17.9999f, 10.0f);
                pathInstancePath.lineTo(17.9999f, 14.0f);
                pathInstancePath.cubicTo(17.9999f, 15.4693f, 18.5396f, 16.9386f, 19.619f, 18.4079f);
                pathInstancePath.cubicTo(20.0876f, 19.0457f, 19.619f, 20.0f, 18.8131f, 20.0f);
                pathInstancePath.lineTo(12.9999f, 20.0f);
                pathInstancePath.lineTo(12.9999f, 20.2f);
                pathInstancePath.cubicTo(12.9999f, 20.7523f, 12.5522f, 21.2f, 11.9999f, 21.2f);
                pathInstancePath.cubicTo(11.4476f, 21.2f, 10.9999f, 20.7523f, 10.9999f, 20.2f);
                pathInstancePath.lineTo(10.9999f, 20.0f);
                pathInstancePath.close();
                WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
                canvas.drawPath(pathInstancePath, paintInstancePaint3);
                canvas.restore();
                c.done(looper);
            }
        }
        return i17;
    }
}
