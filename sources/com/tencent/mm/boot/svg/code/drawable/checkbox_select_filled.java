package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class checkbox_select_filled extends c {
    private final int width = 26;
    private final int height = 26;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 26;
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
        pathInstancePath.moveTo(1.0f, 13.0f);
        pathInstancePath.cubicTo(1.0f, 6.3725824f, 6.3725824f, 1.0f, 13.0f, 1.0f);
        pathInstancePath.lineTo(13.0f, 1.0f);
        pathInstancePath.cubicTo(19.627419f, 1.0f, 25.0f, 6.3725824f, 25.0f, 13.0f);
        pathInstancePath.lineTo(25.0f, 13.0f);
        pathInstancePath.cubicTo(25.0f, 19.627419f, 19.627419f, 25.0f, 13.0f, 25.0f);
        pathInstancePath.lineTo(13.0f, 25.0f);
        pathInstancePath.cubicTo(6.3725824f, 25.0f, 1.0f, 19.627419f, 1.0f, 13.0f);
        pathInstancePath.lineTo(1.0f, 13.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-1);
        paintInstancePaint4.setColor(-1);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(10.7712f, 17.2902f);
        pathInstancePath2.lineTo(7.0f, 13.5189f);
        pathInstancePath2.lineTo(7.94281f, 12.5761f);
        pathInstancePath2.lineTo(11.2426f, 15.876f);
        pathInstancePath2.lineTo(18.7851f, 8.3335f);
        pathInstancePath2.lineTo(19.7279f, 9.27631f);
        pathInstancePath2.lineTo(11.714f, 17.2902f);
        pathInstancePath2.cubicTo(11.4537f, 17.5505f, 11.0316f, 17.5505f, 10.7712f, 17.2902f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
