package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class finder_pull_down_arrow extends c {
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
        canvas.save();
        Paint paintInstancePaint3 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint3.setColor(-16777216);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(19.7428f, 37.6377f);
        pathInstancePath.lineTo(16.5608f, 34.4557f);
        pathInstancePath.lineTo(33.8975f, 17.119f);
        pathInstancePath.cubicTo(35.0679f, 15.9486f, 36.955f, 15.9383f, 38.1358f, 17.119f);
        pathInstancePath.lineTo(55.4725f, 34.4557f);
        pathInstancePath.lineTo(52.2905f, 37.6377f);
        pathInstancePath.lineTo(36.0166f, 21.3638f);
        pathInstancePath.lineTo(19.7428f, 37.6377f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-16777216);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(19.7442f, 55.6377f);
        pathInstancePath2.lineTo(16.5623f, 52.4557f);
        pathInstancePath2.lineTo(33.8989f, 35.119f);
        pathInstancePath2.cubicTo(35.0693f, 33.9486f, 36.9565f, 33.9383f, 38.1373f, 35.119f);
        pathInstancePath2.lineTo(55.4739f, 52.4557f);
        pathInstancePath2.lineTo(52.292f, 55.6377f);
        pathInstancePath2.lineTo(36.0181f, 39.3638f);
        pathInstancePath2.lineTo(19.7442f, 55.6377f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
