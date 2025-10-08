package com.tencent.mm.boot.svg.code.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Looper;
import com.tencent.mm.svg.WeChatSVGRenderC2Java;
import ev4.c;

/* loaded from: classes12.dex */
public class icons_outlined_wallet extends c {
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
        pathInstancePath.moveTo(63.0f, 12.0f);
        pathInstancePath.cubicTo(64.65685f, 12.0f, 66.0f, 13.343145f, 66.0f, 15.0f);
        pathInstancePath.lineTo(66.0f, 28.8f);
        pathInstancePath.lineTo(65.939766f, 28.798904f);
        pathInstancePath.cubicTo(65.97926f, 28.99311f, 66.0f, 29.194134f, 66.0f, 29.4f);
        pathInstancePath.lineTo(66.0f, 29.4f);
        pathInstancePath.lineTo(66.0f, 30.0f);
        pathInstancePath.lineTo(66.0f, 30.0f);
        pathInstancePath.lineTo(66.0f, 42.0f);
        pathInstancePath.lineTo(66.0f, 42.0f);
        pathInstancePath.lineTo(66.0f, 42.6f);
        pathInstancePath.cubicTo(66.0f, 42.80551f, 65.97933f, 43.0062f, 65.93997f, 43.200092f);
        pathInstancePath.lineTo(66.0f, 43.2f);
        pathInstancePath.lineTo(66.0f, 57.0f);
        pathInstancePath.cubicTo(66.0f, 58.656853f, 64.65685f, 60.0f, 63.0f, 60.0f);
        pathInstancePath.lineTo(9.0f, 60.0f);
        pathInstancePath.cubicTo(7.343146f, 60.0f, 6.0f, 58.656853f, 6.0f, 57.0f);
        pathInstancePath.lineTo(6.0f, 15.0f);
        pathInstancePath.cubicTo(6.0f, 13.343145f, 7.343146f, 12.0f, 9.0f, 12.0f);
        pathInstancePath.lineTo(63.0f, 12.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(62.4f, 15.6f);
        pathInstancePath.lineTo(9.6f, 15.6f);
        pathInstancePath.lineTo(9.6f, 56.4f);
        pathInstancePath.lineTo(62.4f, 56.4f);
        pathInstancePath.lineTo(62.399f, 45.599f);
        pathInstancePath.lineTo(45.0f, 45.6f);
        pathInstancePath.cubicTo(39.78948f, 45.6f, 35.548508f, 41.448864f, 35.403816f, 36.273327f);
        pathInstancePath.lineTo(35.4f, 36.0f);
        pathInstancePath.cubicTo(35.4f, 30.698067f, 39.698067f, 26.4f, 45.0f, 26.4f);
        pathInstancePath.lineTo(45.0f, 26.4f);
        pathInstancePath.lineTo(62.399f, 26.399f);
        pathInstancePath.lineTo(62.4f, 15.6f);
        pathInstancePath.close();
        pathInstancePath.moveTo(62.4f, 30.0f);
        pathInstancePath.lineTo(45.0f, 30.0f);
        pathInstancePath.cubicTo(41.68629f, 30.0f, 39.0f, 32.68629f, 39.0f, 36.0f);
        pathInstancePath.cubicTo(39.0f, 39.31371f, 41.68629f, 42.0f, 45.0f, 42.0f);
        pathInstancePath.lineTo(45.0f, 42.0f);
        pathInstancePath.lineTo(62.4f, 42.0f);
        pathInstancePath.lineTo(62.4f, 30.0f);
        pathInstancePath.close();
        pathInstancePath.moveTo(45.0f, 33.0f);
        pathInstancePath.cubicTo(46.656853f, 33.0f, 48.0f, 34.343147f, 48.0f, 36.0f);
        pathInstancePath.cubicTo(48.0f, 37.656853f, 46.656853f, 39.0f, 45.0f, 39.0f);
        pathInstancePath.cubicTo(43.343147f, 39.0f, 42.0f, 37.656853f, 42.0f, 36.0f);
        pathInstancePath.cubicTo(42.0f, 34.343147f, 43.343147f, 33.0f, 45.0f, 33.0f);
        pathInstancePath.close();
        WeChatSVGRenderC2Java.setFillType(pathInstancePath, 1);
        canvas.drawPath(pathInstancePath, paintInstancePaint4);
        canvas.restore();
        c.done(looper);
        return 0;
    }
}
