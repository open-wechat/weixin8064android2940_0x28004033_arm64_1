package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class radio_checked extends c {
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
        paintInstancePaint3.setColor(-16268960);
        paintInstancePaint3.setColor(-16268960);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(1.0f, 12.0f);
        pathInstancePath.cubicTo(1.0f, 5.92487f, 5.92487f, 1.0f, 12.0f, 1.0f);
        pathInstancePath.lineTo(12.0f, 1.0f);
        pathInstancePath.cubicTo(18.0751f, 1.0f, 23.0f, 5.92487f, 23.0f, 12.0f);
        pathInstancePath.lineTo(23.0f, 12.0f);
        pathInstancePath.cubicTo(23.0f, 18.0751f, 18.0751f, 23.0f, 12.0f, 23.0f);
        pathInstancePath.lineTo(12.0f, 23.0f);
        pathInstancePath.cubicTo(5.92487f, 23.0f, 1.0f, 18.0751f, 1.0f, 12.0f);
        pathInstancePath.lineTo(1.0f, 12.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(9.85638f, 16.1306f);
        pathInstancePath2.lineTo(6.22656f, 12.5008f);
        pathInstancePath2.lineTo(7.13402f, 11.5933f);
        pathInstancePath2.lineTo(10.3101f, 14.7694f);
        pathInstancePath2.lineTo(17.5697f, 7.50977f);
        pathInstancePath2.lineTo(18.4772f, 8.41722f);
        pathInstancePath2.lineTo(10.7638f, 16.1306f);
        pathInstancePath2.cubicTo(10.5132f, 16.3812f, 10.107f, 16.3812f, 9.85638f, 16.1306f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
