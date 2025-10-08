package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class kinda_down_bubble extends c {
    private final int width = 80;
    private final int height = 41;

    @Override // ev4.c
    public int doCommand(int i16, Object... objArr) {
        if (i16 == 0) {
            return 80;
        }
        if (i16 == 1) {
            return 41;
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
        paintInstancePaint3.setColor(-526345);
        Path pathInstancePath = c.instancePath(looper);
        pathInstancePath.moveTo(0.0f, 4.0f);
        pathInstancePath.cubicTo(0.0f, 1.7908609f, 1.7908609f, 0.0f, 4.0f, 0.0f);
        pathInstancePath.lineTo(76.0f, 0.0f);
        pathInstancePath.cubicTo(78.20914f, 0.0f, 80.0f, 1.7908609f, 80.0f, 4.0f);
        pathInstancePath.lineTo(80.0f, 32.0f);
        pathInstancePath.cubicTo(80.0f, 34.20914f, 78.20914f, 36.0f, 76.0f, 36.0f);
        pathInstancePath.lineTo(4.0f, 36.0f);
        pathInstancePath.cubicTo(1.7908609f, 36.0f, 0.0f, 34.20914f, 0.0f, 32.0f);
        pathInstancePath.lineTo(0.0f, 4.0f);
        pathInstancePath.close();
        canvas.drawPath(pathInstancePath, paintInstancePaint3);
        canvas.restore();
        canvas.save();
        Paint paintInstancePaint4 = c.instancePaint(paintInstancePaint, looper);
        paintInstancePaint4.setColor(-526345);
        Path pathInstancePath2 = c.instancePath(looper);
        pathInstancePath2.moveTo(64.0f, 35.0005f);
        pathInstancePath2.cubicTo(64.0f, 35.5529f, 63.5369f, 36.0043f, 63.0364f, 36.238f);
        pathInstancePath2.cubicTo(62.5985f, 36.4425f, 62.1833f, 36.7601f, 61.859f, 37.1152f);
        pathInstancePath2.lineTo(58.7688f, 40.4994f);
        pathInstancePath2.cubicTo(58.1567f, 41.1696f, 57.1811f, 41.1693f, 56.5694f, 40.4994f);
        pathInstancePath2.lineTo(53.4791f, 37.1152f);
        pathInstancePath2.cubicTo(53.1239f, 36.7262f, 52.5576f, 36.3829f, 51.9789f, 36.1835f);
        pathInstancePath2.cubicTo(51.4566f, 36.0035f, 51.0f, 35.5529f, 51.0f, 35.0005f);
        pathInstancePath2.lineTo(51.0f, 35.0005f);
        pathInstancePath2.cubicTo(51.0f, 34.4481f, 51.4478f, 34.0002f, 52.0002f, 34.0002f);
        pathInstancePath2.lineTo(62.9998f, 34.0002f);
        pathInstancePath2.cubicTo(63.5522f, 34.0002f, 64.0f, 34.4481f, 64.0f, 35.0005f);
        pathInstancePath2.lineTo(64.0f, 35.0005f);
        pathInstancePath2.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath2, 2);
        canvas.drawPath(pathInstancePath2, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
