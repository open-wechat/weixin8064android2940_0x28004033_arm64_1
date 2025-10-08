package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class c2c_remittance_cancle_icon extends c {
    private final int width = 120;
    private final int height = 120;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0 || i16 == 1) {
            return 120;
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
        paintInstancePaint3.setColor(-1);
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint3, looper);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(60.0f, 0.0f);
        pathInstancePath.cubicTo(93.137085f, 0.0f, 120.0f, 26.862915f, 120.0f, 60.0f);
        pathInstancePath.cubicTo(120.0f, 93.137085f, 93.137085f, 120.0f, 60.0f, 120.0f);
        pathInstancePath.cubicTo(26.862915f, 120.0f, 0.0f, 93.137085f, 0.0f, 60.0f);
        pathInstancePath.cubicTo(0.0f, 26.862915f, 26.862915f, 0.0f, 60.0f, 0.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(60.0f, 7.2f);
        pathInstancePath.cubicTo(30.839365f, 7.2f, 7.2f, 30.839365f, 7.2f, 60.0f);
        pathInstancePath.cubicTo(7.2f, 89.16064f, 30.839365f, 112.8f, 60.0f, 112.8f);
        pathInstancePath.cubicTo(89.16064f, 112.8f, 112.8f, 89.16064f, 112.8f, 60.0f);
        pathInstancePath.cubicTo(112.8f, 30.839365f, 89.16064f, 7.2f, 60.0f, 7.2f);
        pathInstancePath.close();
        pathInstancePath.moveTo(46.970562f, 34.800003f);
        pathInstancePath.lineTo(52.061733f, 39.89117f);
        pathInstancePath.lineTo(43.949646f, 47.99859f);
        pathInstancePath.lineTo(72.0f, 48.0f);
        pathInstancePath.cubicTo(81.941124f, 48.0f, 90.0f, 56.058876f, 90.0f, 66.0f);
        pathInstancePath.cubicTo(90.0f, 75.941124f, 81.941124f, 84.0f, 72.0f, 84.0f);
        pathInstancePath.lineTo(60.0f, 84.0f);
        pathInstancePath.lineTo(60.0f, 76.8f);
        pathInstancePath.lineTo(72.0f, 76.8f);
        pathInstancePath.cubicTo(77.964676f, 76.8f, 82.8f, 71.964676f, 82.8f, 66.0f);
        pathInstancePath.cubicTo(82.8f, 60.035324f, 77.964676f, 55.2f, 72.0f, 55.2f);
        pathInstancePath.lineTo(43.610825f, 55.19859f);
        pathInstancePath.lineTo(52.061733f, 63.649956f);
        pathInstancePath.lineTo(46.970562f, 68.74113f);
        pathInstancePath.lineTo(32.12132f, 53.891884f);
        pathInstancePath.cubicTo(30.949747f, 52.72031f, 30.949747f, 50.820816f, 32.12132f, 49.649242f);
        pathInstancePath.lineTo(46.970562f, 34.800003f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
