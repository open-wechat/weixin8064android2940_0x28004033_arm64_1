package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class live_replay_regular extends c {
    private final int width = 32;
    private final int height = 32;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 32;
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
        paintInstancePaint3.setColor(-436207616);
        paintInstancePaint3.setColor(-436207616);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(8.1332f, 2.6665f);
        pathInstancePath.lineTo(8.1332f, 5.23353f);
        pathInstancePath.cubicTo(10.3381f, 3.61994f, 13.0582f, 2.66663f, 15.9998f, 2.66663f);
        pathInstancePath.cubicTo(23.3636f, 2.66663f, 29.3332f, 8.63617f, 29.3332f, 16.0f);
        pathInstancePath.cubicTo(29.3332f, 23.3638f, 23.3636f, 29.3333f, 15.9998f, 29.3333f);
        pathInstancePath.cubicTo(8.63604f, 29.3333f, 2.6665f, 23.3638f, 2.6665f, 16.0f);
        pathInstancePath.lineTo(4.2665f, 16.0f);
        pathInstancePath.cubicTo(4.2665f, 22.4801f, 9.5197f, 27.7333f, 15.9998f, 27.7333f);
        pathInstancePath.cubicTo(22.48f, 27.7333f, 27.7332f, 22.4801f, 27.7332f, 16.0f);
        pathInstancePath.cubicTo(27.7332f, 9.51983f, 22.48f, 4.26663f, 15.9998f, 4.26663f);
        pathInstancePath.cubicTo(12.8517f, 4.26663f, 9.9945f, 5.50544f, 7.88647f, 7.52383f);
        pathInstancePath.cubicTo(7.65504f, 7.74542f, 7.31372f, 7.80756f, 7.01905f, 7.68173f);
        pathInstancePath.cubicTo(6.72438f, 7.55591f, 6.5332f, 7.26641f, 6.5332f, 6.946f);
        pathInstancePath.lineTo(6.5332f, 2.6665f);
        pathInstancePath.lineTo(8.1332f, 2.6665f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-436207616);
        paintInstancePaint4.setColor(-436207616);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(14.292f, 10.8837f);
        pathInstancePath2.cubicTo(13.8245f, 10.6012f, 13.2421f, 10.5938f, 12.7676f, 10.8643f);
        pathInstancePath2.cubicTo(12.2931f, 11.1348f, 11.9998f, 11.6413f, 11.9998f, 12.1903f);
        pathInstancePath2.lineTo(11.9998f, 19.8094f);
        pathInstancePath2.cubicTo(11.9998f, 20.3583f, 12.2931f, 20.8649f, 12.7676f, 21.1354f);
        pathInstancePath2.cubicTo(13.2421f, 21.4059f, 13.8245f, 21.3985f, 14.292f, 21.116f);
        pathInstancePath2.lineTo(20.5984f, 17.3065f);
        pathInstancePath2.cubicTo(21.0542f, 17.0311f, 21.3332f, 16.5351f, 21.3332f, 15.9998f);
        pathInstancePath2.cubicTo(21.3332f, 15.4646f, 21.0542f, 14.9686f, 20.5984f, 14.6932f);
        pathInstancePath2.lineTo(14.292f, 10.8837f);
        pathInstancePath2.close();
        pathInstancePath2.moveTo(19.8197f, 15.9998f);
        pathInstancePath2.lineTo(13.5134f, 19.8094f);
        pathInstancePath2.lineTo(13.5134f, 12.1903f);
        pathInstancePath2.lineTo(19.8197f, 15.9998f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
