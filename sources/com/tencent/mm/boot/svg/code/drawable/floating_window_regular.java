package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class floating_window_regular extends c {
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
        pathInstancePath.moveTo(5.59993f, 4.2f);
        pathInstancePath.lineTo(13.9999f, 4.2f);
        pathInstancePath.cubicTo(14.3313f, 4.2f, 14.5999f, 4.46863f, 14.5999f, 4.8f);
        pathInstancePath.lineTo(14.5999f, 19.2f);
        pathInstancePath.cubicTo(14.5999f, 19.5314f, 14.3313f, 19.8f, 13.9999f, 19.8f);
        pathInstancePath.lineTo(5.59993f, 19.8f);
        pathInstancePath.cubicTo(5.26856f, 19.8f, 4.99993f, 19.5314f, 4.99993f, 19.2f);
        pathInstancePath.lineTo(4.99993f, 4.8f);
        pathInstancePath.cubicTo(4.99993f, 4.46863f, 5.26856f, 4.2f, 5.59993f, 4.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(3.79993f, 4.8f);
        pathInstancePath.cubicTo(3.79993f, 3.80589f, 4.60581f, 3.0f, 5.59993f, 3.0f);
        pathInstancePath.lineTo(13.9999f, 3.0f);
        pathInstancePath.cubicTo(14.994f, 3.0f, 15.7999f, 3.80589f, 15.7999f, 4.8f);
        pathInstancePath.lineTo(15.7999f, 19.2f);
        pathInstancePath.cubicTo(15.7999f, 20.1941f, 14.994f, 21.0f, 13.9999f, 21.0f);
        pathInstancePath.lineTo(5.59993f, 21.0f);
        pathInstancePath.cubicTo(4.60581f, 21.0f, 3.79993f, 20.1941f, 3.79993f, 19.2f);
        pathInstancePath.lineTo(3.79993f, 4.8f);
        pathInstancePath.close();
        pathInstancePath.moveTo(18.5f, 19.0f);
        pathInstancePath.lineTo(17.5f, 19.0f);
        pathInstancePath.lineTo(17.5f, 17.8f);
        pathInstancePath.lineTo(18.5f, 17.8f);
        pathInstancePath.cubicTo(18.8314f, 17.8f, 19.1f, 17.5314f, 19.1f, 17.2f);
        pathInstancePath.lineTo(19.1f, 6.8f);
        pathInstancePath.cubicTo(19.1f, 6.46863f, 18.8314f, 6.2f, 18.5f, 6.2f);
        pathInstancePath.lineTo(17.5f, 6.2f);
        pathInstancePath.lineTo(17.5f, 5.0f);
        pathInstancePath.lineTo(18.5f, 5.0f);
        pathInstancePath.cubicTo(19.4942f, 5.0f, 20.3f, 5.80589f, 20.3f, 6.8f);
        pathInstancePath.lineTo(20.3f, 17.2f);
        pathInstancePath.cubicTo(20.3f, 18.1941f, 19.4942f, 19.0f, 18.5f, 19.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 2);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
