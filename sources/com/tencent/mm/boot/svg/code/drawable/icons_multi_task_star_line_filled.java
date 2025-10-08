package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_multi_task_star_line_filled extends c {
    private final int width = 24;
    private final int height = 24;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 24;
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(12.0f, 18.5534f);
        pathInstancePath.lineTo(7.07833f, 21.1409f);
        pathInstancePath.cubicTo(6.31422f, 21.5426f, 5.40742f, 20.8613f, 5.54991f, 20.0304f);
        pathInstancePath.lineTo(6.48986f, 14.5501f);
        pathInstancePath.lineTo(2.50819f, 10.669f);
        pathInstancePath.cubicTo(1.89f, 10.0664f, 2.25779f, 8.99341f, 3.09199f, 8.8722f);
        pathInstancePath.lineTo(8.59453f, 8.07263f);
        pathInstancePath.lineTo(11.0553f, 3.08648f);
        pathInstancePath.cubicTo(11.4374f, 2.31235f, 12.5715f, 2.33057f, 12.9446f, 3.08648f);
        pathInstancePath.lineTo(15.4054f, 8.07263f);
        pathInstancePath.lineTo(20.9079f, 8.8722f);
        pathInstancePath.cubicTo(21.7622f, 8.99633f, 22.0954f, 10.0806f, 21.4917f, 10.669f);
        pathInstancePath.lineTo(17.51f, 14.5501f);
        pathInstancePath.lineTo(18.45f, 20.0304f);
        pathInstancePath.cubicTo(18.5959f, 20.8813f, 17.6677f, 21.5332f, 16.9216f, 21.1409f);
        pathInstancePath.lineTo(12.0f, 18.5534f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
